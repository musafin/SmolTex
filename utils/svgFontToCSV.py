import re

glyphs = []

fontName = "cmunci"
fontName = "STIXTwoMath-Regular"

with open('../src/ressources/fonts/letterSize/'+fontName+'.svg', 'r', encoding='utf-8') as f:
    contenu = f.read()

# On cherche tous les <glyph ... d="..." ... />
matches = re.findall(r'<glyph[^>]*unicode="([^"]+)"[^>]*horiz-adv-x="([^"]+)"[^>]*d="([^"]+)"', contenu)

for glyph_name, glyph_size , path_data in matches:
    path_data = ' '.join(path_data.split())
    glyphs.append((glyph_name, glyph_size, path_data))

# Affiche ce qu'on a récupéré
with open("../src/ressources/fonts/fontPath/"+fontName+".csv", "w") as f:
    for name, glyph, path in glyphs:
        f.write(f"<{name}>|{glyph}|{path}\n")

