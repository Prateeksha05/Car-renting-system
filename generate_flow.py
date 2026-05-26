import matplotlib.pyplot as plt
import matplotlib.patches as mpatches

# PPT-friendly: 16:9 landscape
fig, ax = plt.subplots(figsize=(16, 5))
ax.set_xlim(0, 16)
ax.set_ylim(0, 5)
ax.axis('off')
fig.patch.set_facecolor('white')

# Title
ax.text(8, 4.6, 'Car Rental System — User Workflow', ha='center', va='center',
        fontsize=15, fontweight='bold', color='#2C3E50')

# Steps: (line1, line2, color)
steps = [
    ('START',      '',                    '#2ECC71'),
    ('Register',   'Login',               '#AED6F1'),
    ('Browse',     'Cars',                '#AED6F1'),
    ('Select Car', '& Enter Days',        '#AED6F1'),
    ('Booking',    'Confirmed',           '#A9DFBF'),
    ('Bill',       'Generated',           '#FAD7A0'),
    ('View',       'History',             '#AED6F1'),
    ('Logout',     '',                    '#F1948A'),
    ('END',        '',                    '#E74C3C'),
]

n = len(steps)
box_w = 1.3
box_h = 1.1
gap = (16 - n * box_w) / (n + 1)   # equal spacing
y_box = 1.8                          # vertical center of boxes

for i, (l1, l2, color) in enumerate(steps):
    x = gap + i * (box_w + gap)

    # Box
    rect = mpatches.FancyBboxPatch((x, y_box), box_w, box_h,
                                   boxstyle="round,pad=0.08",
                                   facecolor=color, edgecolor='#444',
                                   linewidth=1.4)
    ax.add_patch(rect)

    # Step number (except START/END)
    if i not in (0, n-1):
        ax.text(x + box_w/2, y_box + box_h + 0.18, str(i),
                ha='center', va='center', fontsize=8,
                color='#7F8C8D', fontweight='bold')

    # Labels inside box
    if l2:
        ax.text(x + box_w/2, y_box + box_h*0.65, l1,
                ha='center', va='center', fontsize=9,
                fontweight='bold', color='#2C3E50')
        ax.text(x + box_w/2, y_box + box_h*0.28, l2,
                ha='center', va='center', fontsize=8, color='#555')
    else:
        ax.text(x + box_w/2, y_box + box_h/2, l1,
                ha='center', va='center', fontsize=10,
                fontweight='bold', color='white')

    # Arrow to next box
    if i < n - 1:
        x_next = gap + (i+1) * (box_w + gap)
        ax.annotate('', xy=(x_next, y_box + box_h/2),
                    xytext=(x + box_w, y_box + box_h/2),
                    arrowprops=dict(arrowstyle='->', color='#444', lw=2.0))

plt.tight_layout(pad=0.5)
out = r'c:\Users\prat0\OneDrive\Desktop\SummerInternshipProject\CarRentalSystem(web)\user_flow_diagram.png'
plt.savefig(out, dpi=180, bbox_inches='tight', facecolor='white')
print(f'Saved to: {out}')
plt.close()
