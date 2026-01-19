import pandas as pd
import matplotlib.pyplot as plt

def plot_from_csv(file_path):
    df = pd.read_csv(file_path)
    
    x_values = df.iloc[:, 0]
    y_values = df.iloc[:, 1]

    plt.figure(figsize=(10, 8))
    plt.plot(x_values, y_values, linestyle='-', color='b', label='Line Plot')
    plt.xlabel('Number of Seeds')
    plt.ylabel('Avg Time (s)')
    plt.title('Average Time vs Number of Seeds (For Unequal_Distribution_Highest_Lowest20Percent)')
    plt.legend()
    plt.grid()
    plt.savefig('average_time_vs_Seeds_numbers_Highest_Lowest20Percent.png', dpi=300, bbox_inches='tight')
    plt.show()

plot_from_csv('output_seeds_number_Highest_Lowest20Percent.csv')
