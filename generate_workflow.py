import matplotlib.pyplot as plt
import matplotlib.patches as mpatches

fig, ax = plt.subplots(figsize=(8, 11))
ax.set_xlim(0, 8)
ax.set_ylim(0, 11)
ax.axis('off')
fig.patch.set_facecolor('white')

# Colors
colors = ['#AED6F1', '#A9DFBF', '#FAD7A0', '#D7BDE2', '#F1948A']
labels = ['Browser (JSP/HTML)', 'Servlet Layer', 'Service Layer', 'DAO Layer', 'MySQL Database']

# Title
ax.text(4, 10.5, 'Car Rental System\nWorkflow', ha='center', va='center',
        fontsize=14, fontweight='bold', color='#2C3E50')

# Box positions (x, y, width, height)
boxes = [
    (2.5, 8.8, 3, 1.0),   # Browser
    (2.5, 7.2, 3, 1.0),   # Servlet
    (2.5, 5.6, 3, 1.0),   # Service
    (2.5, 4.0, 3, 1.0),   # DAO
    (2.5, 2.4, 3, 1.0),   # DB
]

details = [
    'Login  |  Register  |  Cars  |  Book  |  History',
    'LoginServlet  |  BookingServlet\nCarListServlet  |  HistoryServlet',
    'UserService\nRentalService',
    'UserDAO  |  CarDAO  |  RentalDAO',
    'users  |  cars  |  rentals',
]

for i, ((x, y, w, h), color, label, detail) in enumerate(zip(boxes, colors, labels, details)):
    rect = mpatches.FancyBboxPatch((x, y), w, h,
                                   boxstyle="round,pad=0.1",
                                   facecolor=color, edgecolor='#555',
                                   linewidth=1.5)
    ax.add_patch(rect)
    ax.text(x + w/2, y + h - 0.25, label, ha='center', va='center',
            fontsize=9, fontweight='bold', color='#2C3E50')
    ax.text(x + w/2, y + 0.3, detail, ha='center', va='center',
            fontsize=7.5, color='#34495E', multialignment='center')

# Arrows between boxes
for i in range(len(boxes) - 1):
    x1 = boxes[i][0] + boxes[i][2] / 2
    y1 = boxes[i][1]
    x2 = boxes[i+1][0] + boxes[i+1][2] / 2
    y2 = boxes[i+1][1] + boxes[i+1][3]
    ax.annotate('', xy=(x2, y2), xytext=(x1, y1),
                arrowprops=dict(arrowstyle='->', color='#555', lw=2.0))

# Step labels on arrows
step_labels = ['HTTP Request', 'calls', 'calls', 'JDBC Query']
for i, lbl in enumerate(step_labels):
    x1 = boxes[i][0] + boxes[i][2] / 2
    y1 = boxes[i][1]
    x2 = boxes[i+1][0] + boxes[i+1][2] / 2
    y2 = boxes[i+1][1] + boxes[i+1][3]
    ax.text((x1+x2)/2 + 0.15, (y1+y2)/2, lbl,
            fontsize=7.5, color='#7F8C8D', va='center')

plt.tight_layout()
out = r'c:\Users\prat0\OneDrive\Desktop\SummerInternshipProject\CarRentalSystem(web)\workflow_diagram.png'
plt.savefig(out, dpi=180, bbox_inches='tight', facecolor='white')
print(f'Saved to: {out}')
plt.close()
