/*
Model faults in a FEA kinda way. Have multiple cells, and then apply the compressive/tensive forces. Each one has its own
cell division (region val of major cell -> seed for minor cells) which is internally "rotated" and stretched to develop the correct fault lines.
ss


 */