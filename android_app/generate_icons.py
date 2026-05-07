import os
from PIL import Image, ImageDraw

def make_round(img):
    mask = Image.new('L', img.size, 0)
    draw = ImageDraw.Draw(mask)
    draw.ellipse((0, 0) + img.size, fill=255)
    
    result = img.copy()
    result.putalpha(mask)
    return result

def main():
    src_path = '/Users/chandankumar/Izooto_Automation/daily diamond /android_app/app/src/main/res/mipmap-hdpi/image.png'
    res_dir = '/Users/chandankumar/Izooto_Automation/daily diamond /android_app/app/src/main/res'
    
    # Load source image
    with Image.open(src_path) as img:
        img = img.convert('RGBA')
        
        # Legacy sizes
        sizes = {
            'mdpi': 48,
            'hdpi': 72,
            'xhdpi': 96,
            'xxhdpi': 144,
            'xxxhdpi': 192
        }
        
        # Adaptive foreground sizes (108dp)
        fg_sizes = {
            'mdpi': 108,
            'hdpi': 162,
            'xhdpi': 216,
            'xxhdpi': 324,
            'xxxhdpi': 432
        }

        for density, size in sizes.items():
            dir_path = os.path.join(res_dir, f'mipmap-{density}')
            os.makedirs(dir_path, exist_ok=True)
            
            # Normal icon
            resized = img.resize((size, size), Image.Resampling.LANCZOS)
            resized.save(os.path.join(dir_path, 'ic_launcher.png'), 'PNG')
            
            # Round icon
            round_img = make_round(resized)
            round_img.save(os.path.join(dir_path, 'ic_launcher_round.png'), 'PNG')
            
        for density, size in fg_sizes.items():
            dir_path = os.path.join(res_dir, f'mipmap-{density}')
            os.makedirs(dir_path, exist_ok=True)
            
            # Foreground for adaptive icon
            # We scale the image to the foreground size so that the icon fits well
            # But the 108dp icon has a safe zone of 72dp. So the diamond (which spans most of the original image)
            # should fit in the 72dp safe zone.
            # We will create a transparent canvas of 'size' and paste a resized image of size * (72/108) = size * 2/3
            # into the center. Or we can just use the image directly and it will be cropped. Let's use it directly and let it crop since the background is solid dark blue anyway.
            # Actually, to avoid the diamond being too large and cropped, let's put the original image inside the safe zone, and fill the rest with the corner color.
            # Corner color of the original image:
            corner_color = img.getpixel((0,0))
            
            fg_img = Image.new('RGBA', (size, size), corner_color)
            
            # Resize original image to fit safe zone (size * 72 / 108 = size * 2/3)
            safe_size = int(size * 0.8) # a bit larger than 2/3 to make it look good
            safe_resized = img.resize((safe_size, safe_size), Image.Resampling.LANCZOS)
            
            offset = ((size - safe_size) // 2, (size - safe_size) // 2)
            fg_img.paste(safe_resized, offset)
            
            fg_img.save(os.path.join(dir_path, 'ic_launcher_foreground.png'), 'PNG')
            
        print("Icons generated successfully!")

if __name__ == '__main__':
    main()
