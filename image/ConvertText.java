package ru.netology.graphics.image;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.net.URL;

public class ConvertText implements TextGraphicsConverter{
    int maxWidth;
    int maxHeight;
    double maxRatio;
    String resultImg = "";
    @Override
    public String convert(String url) throws IOException, BadImageSizeException {
        BufferedImage img = ImageIO.read(new URL(url));
        double imgWidth = img.getWidth();
        double imgHeight = img.getHeight();
        int newWidth ;
        int newHeight ;
        if (this.maxRatio > 0) {
            double ratio =  imgHeight/imgWidth;
            if (ratio > maxRatio) {
                throw new BadImageSizeException(ratio, maxRatio);
            }
            double k = Math.max(imgHeight/maxHeight, imgWidth/maxWidth);
            if (k > 1) {
                newWidth = (int) Math.floor(imgWidth/k);
                newHeight = (int) Math.floor(imgHeight/k);
            } else {
                newWidth = (int) imgWidth;
                newHeight = (int) imgHeight;
            }
            Image scaledImage = img.getScaledInstance(newWidth, newHeight, BufferedImage.SCALE_SMOOTH);
            // Теперь сделаем её чёрно-белой. Для этого поступим так:
            // Создадим новую пустую картинку нужных размеров, заранее указав последним
            // параметром чёрно-белую цветовую палитру:
            BufferedImage bwImg = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_BYTE_GRAY);
            // Попросим у этой картинки инструмент для рисования на ней:
            Graphics2D graphics = bwImg.createGraphics();
            // А этому инструменту скажем, чтобы он скопировал содержимое из нашей суженной картинки:
            graphics.drawImage(scaledImage, 0, 0, null);

            WritableRaster bwRaster = bwImg.getRaster();
            for (int w = 0; w <= newWidth; w++) {
                for (int h = 0; h <= newWidth; h++) {
                    int color = bwRaster.getPixel(w, h, new int[3])[0];
                    char c = TextColorSchema.convert(color);
                    resultImg = resultImg + c + c;
                }
                resultImg = resultImg + "/n";
            }

            System.out.println("or");
        }
        return resultImg;
    }

    @Override
    public void setMaxWidth(int width) {
        this.maxWidth = width;
    }

    @Override
    public void setMaxHeight(int height) {
        this.maxHeight = height;
    }

    @Override
    public void setMaxRatio(double maxRatio) {
        this.maxRatio = maxRatio;
    }

    @Override
    public void setTextColorSchema(TextColorSchema schema) {

    }
}
