import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

# Updated list with 9 CSV files (added the new two at the end)
csv_files = [
    'Unequal_Equal20Percent_5peers50seeds.csv',
    'Unequal_Highest_Lowest_5peers50seeds.csv',
    'Unequal_Highest_Lowest_10Percent_5peers50seeds.csv',
    'Unequal_Highest_Lowest_20Percent_5peers50seeds.csv',
    'Unequal_HighestFromLowest_5peers50seeds.csv',
    'Unequal_HighestFromLowest_5peers50seeds.csv',
    'Unequal-Equal_5peers50seeds.csv',
    'Equal_Distribution_5peers50seeds.csv',    # New CSV 1
    'Fixed_Distribution_5peers50seeds.csv'     # New CSV 2
]

# Updated labels list with 9 protocol names
labels = [
    'H20BSA',
    'HLBSA',
    'HL10BSA',
    'HL20BSA',
    'HBSAL-Probab',
    'HBSAL',
    'HBSA',
    'ED',   # Label for new CSV 1
    'FD'    # Label for new CSV 2
]

# Columns 6 to 10 correspond to indices 5 to 9 (0-based indexing)
column_indices = range(5, 10)
column_labels = [f'Col {i+1}' for i in column_indices]

# Collect averages for each protocol and column
averages_matrix = []

for file in csv_files:
    df = pd.read_csv(file)
    df_cols = df.iloc[:, column_indices]
    df_cols = df_cols.apply(pd.to_numeric, errors='coerce')  # convert all to numeric
    averages_matrix.append(df_cols.mean().tolist())

averages_matrix = np.array(averages_matrix)  # shape (9 protocols, 5 columns)

x = np.arange(len(labels))  # label locations (9 protocols)
width = 0.15  # width of each bar

plt.figure(figsize=(14, 7))

for i in range(len(column_indices)):
    plt.bar(x + i * width, averages_matrix[:, i], width, label=column_labels[i])

plt.xlabel('Protocols')
plt.ylabel('Average Time')
plt.title('Average Values of Columns 6-10 Across Protocols')
plt.xticks(x + width * 2, labels, rotation=45)
plt.ylim(1000, 1600)
plt.grid(axis='y', linestyle='--', alpha=0.6)
plt.legend(title='Columns')

plt.tight_layout()
plt.savefig('Combined_Columns6to10_Comparison.png', dpi=300, bbox_inches='tight')
plt.show()
