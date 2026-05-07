import cv2
import os

img = cv2.imread('/Users/chandankumar/.gemini/antigravity/brain/7eb22164-f2ff-416b-bfbf-596587411a78/media__1777710564144.png')
out_dir = '/Users/chandankumar/Izooto_Automation/daily diamond /android_app/app/src/main/assets/ranks'
os.makedirs(out_dir, exist_ok=True)

size = 150
half = size // 2

centers = [
    (127, 205), # Bronze
    (335, 205), # Silver
    (127, 385), # Gold
    (335, 385), # Platinum
    (127, 885), # Diamond
    (335, 885)  # Heroic
]

names = ['bronze.png', 'silver.png', 'gold.png', 'platinum.png', 'diamond.png', 'heroic.png']

for i, (cx, cy) in enumerate(centers):
    x1 = cx - half
    y1 = cy - half
    x2 = cx + half
    y2 = cy + half
    cropped = img[y1:y2, x1:x2]
    cv2.imwrite(os.path.join(out_dir, names[i]), cropped)
    print(f"Saved {names[i]}")
