import pandas as pd
import matplotlib.pyplot as plt

def plot_from_csv(file_path):
    df = pd.read_csv(file_path)
    
    x_values = df.iloc[:, 0]
    y_values = df.iloc[:, 1]
    
    plt.plot(x_values, y_values, linestyle='-', color='b', label='Line Plot')
    plt.xlabel('X Values')
    plt.ylabel('Y Values')
    plt.title('Line Plot from CSV Data')
    plt.legend()
    plt.grid()
    plt.show()

file_path = 'data.csv'
plot_from_csv('output_max_size.csv')