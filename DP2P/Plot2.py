import pandas as pd
import matplotlib.pyplot as plt

# Replace with your actual file path
csv_file = r"C:\Users\karan\OneDrive\Desktop\Simulations\10seedsperpeer\Highest_Lowest10Percent\Unequal_Highest_Lowest_10Percent_5peers50seeds.csv"

# Read the CSV file
df = pd.read_csv(csv_file, header=None)

# Extract the last column (last value of each row)
last_values = df.iloc[:, -1]

# Convert to numeric in case the values are strings (optional but safe)
last_values = pd.to_numeric(last_values, errors='coerce').dropna()

# Downsample by taking every nth value
downsample_factor = 25  # Change this to adjust the downsampling rate
downsampled_values = last_values[::downsample_factor]

# Plot the downsampled line graph
plt.figure(figsize=(10, 8))
plt.plot(downsampled_values.reset_index(drop=True))
plt.title("Unequal Highest Lowest 10 Percent")
plt.xlabel('Average_Percentage_Left')
plt.ylabel('Average Time Taken (seconds)')
plt.grid(True)
plt.savefig("Unequal_Highest_Lowest_10Percent_5peers50seeds.png", dpi=300, bbox_inches='tight')
plt.show()
