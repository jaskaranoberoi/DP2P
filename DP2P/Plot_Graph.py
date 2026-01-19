import pandas as pd
import numpy as np
import os
import matplotlib.pyplot as plt


csv_files = ["Unequal_HighestFromLowest_5peers50seeds.csv", "Unequal_Equal20Percent_5peers50seeds.csv", "Unequal-Equal_5peers50seeds.csv", "Unequal_Equal20Percent_5peers50seeds.csv", "Fixed_Distribution_5peers50seeds.csv", "Unequal_Highest_Lowest_10Percent_5peers50seeds.csv", "Unequal_Highest_Lowest_20Percent_5peers50seeds.csv","Equal_Distribution_5peers50seeds.CSV", "Unequal_Highest_Lowest_5peers50seeds.csv", ]

total_sums = {}  
total_averages = {}

data_arrays = {}
sums = {}  
averages = {}

for file in csv_files:
    file_name = os.path.splitext(os.path.basename(file))[0]
    df = pd.read_csv(file, header=None)
    
    data_arrays[f"{file_name}-AvgA"] = np.array(df.iloc[:, 5])
    data_arrays[f"{file_name}-AvgB"] = np.array(df.iloc[:, 6])
    data_arrays[f"{file_name}-AvgC"] = np.array(df.iloc[:, 7])
    data_arrays[f"{file_name}-AvgD"] = np.array(df.iloc[:, 8])
    data_arrays[f"{file_name}-AvgE"] = np.array(df.iloc[:, 9])
    data_arrays[f"{file_name}-TotalAvgTime"] = np.array(df.iloc[:, 10])

    total_sums[file_name] = np.sum(df.iloc[:, 10])
    total_averages[file_name] = np.mean(df.iloc[:, 10])

    sums[file_name] = [
        np.sum(df.iloc[:, 5]), 
        np.sum(df.iloc[:, 6]),
        np.sum(df.iloc[:, 7]),
        np.sum(df.iloc[:, 8]),
        np.sum(df.iloc[:, 9])
    ]
    
    averages[file_name] = [
        np.mean(df.iloc[:, 5]),
        np.mean(df.iloc[:, 6]),
        np.mean(df.iloc[:, 7]),
        np.mean(df.iloc[:, 8]),
        np.mean(df.iloc[:, 9])
    ]


skip = 200

plt.figure(figsize=(15, 6))

for key, values in data_arrays.items():
    if "TotalAvgTime" in key:
        x_values = np.arange(len(values))
        y_values = values

        plt.plot(x_values[::skip], y_values[::skip], linestyle='-', label=key)

plt.yticks(np.arange(1100, 1700, 50))

plt.xlabel("Percentage Compelted")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison")
plt.legend()
plt.grid(True)

plt.savefig("G1.png", dpi=300, bbox_inches='tight')
plt.show()



categories = ["AvgA", "AvgB", "AvgC", "AvgD", "AvgE"]
model_names = list(averages.keys())

x = np.arange(len(categories))
width = 0.1

plt.figure(figsize=(15, 6))

for i, model in enumerate(model_names):
    plt.bar(x + i * width, [averages[model][j] for j in range(len(categories))], width=width, label=f"Avg - {model}")

plt.xlabel("Categories (AvgA to AvgE)")
plt.ylabel("Average Values")
plt.title("Comparison of Averages for AvgA, AvgB, AvgC, AvgD, and AvgE")
plt.legend()
plt.xticks(x + (len(model_names) / 2) * width, categories)

plt.ylim(min(min(avg) for avg in averages.values()) * 0.9, 
         max(max(avg) for avg in averages.values()) * 1.1)

plt.grid(True)

plt.savefig("G2.png", dpi=300, bbox_inches='tight')
plt.show()


models = list(total_sums.keys())

plt.figure(figsize=(15, 6))
x = np.arange(len(models))
width = 0.4

plt.bar(x + width/2, list(total_averages.values()), width=width, alpha=0.6, label="Avg of TotalAvgTime")

plt.xlabel("Models")
plt.ylabel("TotalAvgTime Values")
plt.title("Sum and Average of TotalAvgTime for Each Model")
plt.xticks(x, models, rotation=45)
plt.legend()
plt.grid(True)
plt.savefig("G3.png", dpi=300, bbox_inches='tight')

plt.show()

selected_models = ["Unequal-Equal_5peers50seeds", "Fixed_Distribution_5peers50seeds", "Equal_Distribution_5peers50seeds", "Unequal_Highest_Lowest_5peers50seeds"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models:
    key = f"{model.split('.')[0]}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-',label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison for Selected Models")
plt.legend()
plt.grid(True)

plt.savefig("G4.png", dpi=300, bbox_inches='tight')
plt.show()

selected_sums = {k: total_sums[k] for k in selected_models}
selected_averages = {k: total_averages[k] for k in selected_models}

width = 0.4

plt.figure(figsize=(15, 6))
x = np.arange(len(selected_models))

plt.bar(x + width/2, list(selected_averages.values()), width=width, alpha=0.6, label="Avg of TotalAvgTime")

plt.xlabel("Models")
plt.ylabel("TotalAvgTime Values")
plt.title("Sum and Average of TotalAvgTime for Selected Models")
plt.xticks(x, selected_models, rotation=45)
plt.legend()
plt.grid(True)

plt.savefig("G5.png", dpi=300, bbox_inches='tight')
plt.show()


selected_models_6 = ["Equal_Distribution_5peers50seeds", "Unequal_Highest_Lowest_5peers50seeds"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_6:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-', label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: EqualPeers vs. Unequal_Highest_Lowest")
plt.legend()
plt.grid(True)

plt.savefig("G6.png", dpi=300, bbox_inches='tight')

plt.show()


selected_models_7 = ["Unequal-Equal", "Unequal-HighestfromLowest-Equallydividing"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_7:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-',label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: Unequal-Equal vs. Unequal-HighestfromLowest-Equallydividing")
plt.legend()
plt.grid(True)

plt.savefig("G7.png", dpi=300, bbox_inches='tight')

plt.show()

selected_models_8 = ["EqualPeers", "Unequal-HighestfromLowest-Equallydividing"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_8:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-',label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: EqualPeers vs. Unequal-HighestfromLowest-Equallydividing")
plt.legend()
plt.grid(True)

plt.savefig("G8.png", dpi=300, bbox_inches='tight')
plt.show()

selected_models_9 = ["Unequal-Equal_5peers50seeds", "Unequal_Highest_Lowest_5peers50seeds"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_9:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-', label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: Unequal_Highest_Lowest vs. Unequal_Equal")
plt.legend()
plt.grid(True)

plt.savefig("G9.png", dpi=300, bbox_inches='tight')
plt.show()

selected_models_9 = ["Unequal_HighestFromLowest_5peers50seeds", "Unequal_Highest_Lowest_5peers50seeds"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_9:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-', label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: Unequal_HighestFromLowest vs. Unequal_HighestFromLowest")
plt.legend()
plt.grid(True)

plt.savefig("G10.png", dpi=300, bbox_inches='tight')

plt.show()

selected_models_9 = ["Fixed_Distribution_5peers50seeds", "Unequal-Equal_5peers50seeds"]

plt.figure(figsize=(15, 6))
skip = 200

for model in selected_models_9:
    key = f"{model}-TotalAvgTime"
    if key in data_arrays:
        x_values = np.arange(len(data_arrays[key]))
        y_values = data_arrays[key]
        
        plt.plot(x_values[::skip], y_values[::skip], linestyle='-', label=model)

plt.xlabel("Percentage Completed")
plt.ylabel("Total Average Time")
plt.title("Total Average Time Comparison: FixedPeers vs. Unequal-Equal")
plt.legend()
plt.grid(True)

plt.savefig("G11.png", dpi=300, bbox_inches='tight')
plt.show()
