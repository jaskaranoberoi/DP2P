import pandas as pd
import matplotlib.pyplot as plt

# Replace with your CSV file name
csv_file = 'Unequal_Equal20Percent_5peers50seeds.csv'

# Load the CSV file
df = pd.read_csv(csv_file)

# Get the last column's name
last_column = df.columns[-1]

# Take every 10th value from the last column
sampled_data = df[last_column].iloc[::10]

# Plot the line chart
plt.figure(figsize=(10, 5))
plt.plot(sampled_data.index, sampled_data.values, linestyle='-')
plt.title('Highest20 Based Seed Allocation (H20BSA)')
plt.xlabel('Average Time for each case')
plt.ylabel("Average Time")
plt.ylim(1000, 1600)
plt.grid(True)
plt.tight_layout()
plt.savefig("H20BSA.png", dpi=300, bbox_inches='tight')
plt.show()
