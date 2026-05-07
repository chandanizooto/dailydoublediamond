import cv2
import numpy as np
import os

img_path = '/Users/chandankumar/.gemini/antigravity/brain/7eb22164-f2ff-416b-bfbf-596587411a78/media__1777710564144.png'
out_dir = '/Users/chandankumar/Izooto_Automation/daily diamond /android_app/app/src/main/assets/ranks'
os.makedirs(out_dir, exist_ok=True)

img = cv2.imread(img_path)
gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
blurred = cv2.GaussianBlur(gray, (5, 5), 0)

# The cards have a glowing blue border. We can detect edges or threshold for brightness.
# Or just use the blue channel since it's glowing blue.
b, g, r = cv2.split(img)
_, mask = cv2.threshold(b, 100, 255, cv2.THRESH_BINARY)

contours, _ = cv2.findContours(mask, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)

cards = []
for cnt in contours:
    x, y, w, h = cv2.boundingRect(cnt)
    # The cards in 462x1024 would be around 180x180 to 200x200
    if 100 < w < 220 and 100 < h < 220:
        # Avoid the AD banner which might be wider or different shape
        cards.append((x, y, w, h))

# Sort cards top-to-bottom, then left-to-right
# To do this robustly, round y to nearest row (e.g. nearest 50 pixels)
if cards:
    cards.sort(key=lambda c: (round(c[1] / 50) * 50, c[0]))
    
    for i, (x, y, w, h) in enumerate(cards):
        cropped = img[y:y+h, x:x+w]
        cv2.imwrite(os.path.join(out_dir, f'rank_{i+1}.png'), cropped)
        print(f"Saved rank_{i+1}.png: {w}x{h} at {x},{y}")
else:
    print("No cards found with those dimensions.")
