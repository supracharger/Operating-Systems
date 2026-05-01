import sys
from markdown_convert import convert



if len(sys.argv) != 3:
    print('Usage <in path> <out path>')
    exit()

inpath, outpath = [str(a) for a in sys.argv[1:]]

# Convert file to PDF with optional CSS
convert(inpath, 'style.css', outpath)

'''
# Read your markdown file
with open(inpath, "r", encoding="utf-8") as f:
    md_content = f.read()

# Create PDF object and add the content as a section
pdf = MarkdownPdf()
pdf.add_section(Section(md_content))

# Save the PDF
pdf.save(outpath)
'''