import pandas as pd
import matplotlib.pyplot as plt

csv_files = [
    'Unequal_Equal20Percent_5peers50seeds.csv',
    'Unequal_Highest_Lowest_5peers50seeds.csv',
    'Unequal_Highest_Lowest_10Percent_5peers50seeds.csv',
    'Unequal_Highest_Lowest_20Percent_5peers50seeds.csv',
    'Unequal_HighestFromLowest_5peers50seeds.csv',
    'Unequal_HighestFromLowest_5peers50seeds.csv',
    'Unequal-Equal_5peers50seeds.csv',
    'Equal_Distribution_5peers50seeds.csv',
    'Fixed_Distribution_5peers50seeds.csv'
]

labels = [
    'H20BSA',
    'HLBSA',
    'HL10BSA',
    'HL20BSA',
    'HBSAL-Probab',
    'HBSAL',
    'HBSA',
    'ED',
    'FD'
]

averages = []

for file in csv_files:
    df = pd.read_csv(file)
    last_column = df.columns[-1]
    df[last_column] = pd.to_numeric(df[last_column], errors='coerce')  # Convert to numeric, ignore errors
    avg = df[last_column].dropna().mean()
    averages.append(avg)

plt.figure(figsize=(12, 6))
bars = plt.bar(labels, averages, color='skyblue')
plt.title('Average Time Comparison Across Protocols (Last Column)')
plt.ylabel('Average Time')
plt.ylim(1000, 1600)
plt.grid(axis='y', linestyle='--', alpha=0.7)

# Add value labels on top of each bar
for bar, avg in zip(bars, averages):
    yval = bar.get_height()
    plt.text(bar.get_x() + bar.get_width()/2, yval + 10, f'{avg:.2f}', ha='center', va='bottom')

plt.tight_layout()
plt.savefig('Average_Time_Last_Column_BarChart.png', dpi=300, bbox_inches='tight')
plt.show()
