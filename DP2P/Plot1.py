import os
import matplotlib.pyplot as plt
import numpy as np

# ✅ Set your root simulations path here
root_path = r"C:\Users\karan\OneDrive\Desktop\Simulations"

# ✅ Get main folders (like 4seedsperpeer, 6seedsperpeer etc.)
main_folders = sorted([f for f in os.listdir(root_path) if os.path.isdir(os.path.join(root_path, f))])

# ✅ Get common subfolders (like Highest_Lowest)
first_main_path = os.path.join(root_path, main_folders[0])
subfolders = sorted([f for f in os.listdir(first_main_path) if os.path.isdir(os.path.join(first_main_path, f))])

# ✅ For downsampling
def downsample(data, step=2500):
    return data[::step]

# ✅ Collect data
subfolder_data = {sub: [] for sub in subfolders}

for sub in subfolders:
    for main in main_folders:
        sub_path = os.path.join(root_path, main, sub)
        csv_files = sorted([f for f in os.listdir(sub_path) if f.endswith('.csv')])
        values = []
        for csv in csv_files:
            file_path = os.path.join(sub_path, csv)
            with open(file_path, 'r') as f:
                for line in f:
                    parts = line.strip().split(',')
                    try:
                        values.append(float(parts[-1]))  # Last value from each line
                    except:
                        continue
        # Downsample the collected values
        downsampled = downsample(values, step=50)
        subfolder_data[sub].append(downsampled)

# ✅ Plot for each subfolder
linestyles = ['-', '--', '-.', ':', '-', '--']
colors = plt.cm.tab10.colors

for sub in subfolders:
    plt.figure(figsize=(12, 6))
    for idx, data in enumerate(subfolder_data[sub]):
        plt.plot(data,
                 label=main_folders[idx],
                 linestyle=linestyles[idx % len(linestyles)],
                 color=colors[idx % len(colors)],
                 alpha=0.9)

    plt.title(f'Graph for Subfolder: {sub.replace("_", " ")}')
    plt.xlabel('Data Point Index (Downsampled)')
    plt.ylabel('Last Column Value')
    plt.legend()
    plt.tight_layout()
    plt.grid(True)
    plt.show()
