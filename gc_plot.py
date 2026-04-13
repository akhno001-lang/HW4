import csv
import matplotlib.pyplot as plt

window_index = []
intron_gc = []
exon_gc = []

with open("gc_data.csv", "r") as file:
    reader = csv.DictReader(file)

    for row in reader:
        window_index.append(int(row["Window_Index"]))
        intron_gc.append(float(row["intron_GC_percentage"]))
        exon_gc.append(float(row["exon_GC_percentage"]))

plt.plot(window_index, intron_gc, label="Intron GC %")
plt.plot(window_index, exon_gc, label="Exon GC %")

plt.title("GC Content Across TP53 Gene")
plt.xlabel("Window Index")
plt.ylabel("GC Percentage")
plt.legend()

plt.savefig("gc_plot.png")
plt.show()

