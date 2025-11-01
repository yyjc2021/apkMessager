package com.facebook.spectrum.image;

import android.graphics.Bitmap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.JJ5;

/* loaded from: classes7.dex */
public final class ImagePixelSpecification extends Enum {
    public static final /* synthetic */ ImagePixelSpecification[] $VALUES;
    public static final ImagePixelSpecification ABGR;
    public static final ImagePixelSpecification ARGB;
    public static final ImagePixelSpecification A_GRAY;
    public static final ImagePixelSpecification BGR;
    public static final ImagePixelSpecification BGRA;
    public static final ImagePixelSpecification GRAY;
    public static final ImagePixelSpecification GRAY_A;
    public static final ImagePixelSpecification RGB;
    public static final ImagePixelSpecification RGBA;
    public final AlphaInfo alphaInfo;
    public final int bytesPerPixel;
    public final ColorModel colorModel;
    public final ComponentsOrder componentsOrder;

    public enum AlphaInfo {
        NONE(0),
        FIRST(1),
        LAST(2),
        SKIP_FIRST(3),
        SKIP_LAST(4),
        PREMULTIPLIED_FIRST(5),
        PREMULTIPLIED_LAST(6);

        public final int value;

        AlphaInfo(int i) {
            this.value = i;
        }

        public static AlphaInfo from(int i) {
            for (AlphaInfo alphaInfo : values()) {
                if (alphaInfo.value == i) {
                    return alphaInfo;
                }
            }
            throw AnonymousClass001.A0L("Unsupported PixelAlphaInfo");
        }
    }

    public enum ColorModel {
        RGB("rgb", 3, true),
        GRAY("gray", 1, true),
        CMYK("cmyk", 4, false),
        YCBCR("ycbcr", 3, false),
        YCBCRK("ycbcrk", 4, false);

        public final String identifier;
        public final int numberOfColorComponents;
        public final boolean supportsExtraAlphaChannel;

        ColorModel(String str, int i, boolean z) {
            this.identifier = str;
            this.numberOfColorComponents = i;
            this.supportsExtraAlphaChannel = z;
        }

        public static ColorModel from(String str, int i, boolean z) {
            for (ColorModel colorModel : values()) {
                if (colorModel.identifier.equals(str) && colorModel.numberOfColorComponents == i && colorModel.supportsExtraAlphaChannel == z) {
                    return colorModel;
                }
            }
            throw AnonymousClass001.A0L("Unsupported PixelColorModel");
        }
    }

    public enum ComponentsOrder {
        NATURAL(0),
        REVERSED(1);

        public final int value;

        ComponentsOrder(int i) {
            this.value = i;
        }

        public static ComponentsOrder from(int i) {
            for (ComponentsOrder componentsOrder : values()) {
                if (componentsOrder.value == i) {
                    return componentsOrder;
                }
            }
            throw AnonymousClass001.A0L("Unsupported PixelComponentsOrder");
        }
    }

    static {
        ColorModel colorModel = ColorModel.RGB;
        AlphaInfo alphaInfo = AlphaInfo.NONE;
        ComponentsOrder componentsOrder = ComponentsOrder.NATURAL;
        ImagePixelSpecification imagePixelSpecification = new ImagePixelSpecification("RGB", 0, colorModel, 3, alphaInfo, componentsOrder);
        RGB = imagePixelSpecification;
        AlphaInfo alphaInfo2 = AlphaInfo.LAST;
        ImagePixelSpecification imagePixelSpecification2 = new ImagePixelSpecification("RGBA", 1, colorModel, 4, alphaInfo2, componentsOrder);
        RGBA = imagePixelSpecification2;
        ColorModel colorModel2 = ColorModel.GRAY;
        ImagePixelSpecification imagePixelSpecification3 = new ImagePixelSpecification("GRAY", 2, colorModel2, 1, alphaInfo, componentsOrder);
        GRAY = imagePixelSpecification3;
        ImagePixelSpecification imagePixelSpecification4 = new ImagePixelSpecification("GRAY_A", 3, colorModel2, 1, alphaInfo2, componentsOrder);
        GRAY_A = imagePixelSpecification4;
        AlphaInfo alphaInfo3 = AlphaInfo.FIRST;
        ImagePixelSpecification imagePixelSpecification5 = new ImagePixelSpecification("A_GRAY", 4, colorModel2, 1, alphaInfo3, componentsOrder);
        A_GRAY = imagePixelSpecification5;
        ImagePixelSpecification imagePixelSpecification6 = new ImagePixelSpecification("ARGB", 5, colorModel, 4, alphaInfo3, componentsOrder);
        ARGB = imagePixelSpecification6;
        ComponentsOrder componentsOrder2 = ComponentsOrder.REVERSED;
        ImagePixelSpecification imagePixelSpecification7 = new ImagePixelSpecification("BGR", 6, colorModel, 3, alphaInfo, componentsOrder2);
        BGR = imagePixelSpecification7;
        ImagePixelSpecification imagePixelSpecification8 = new ImagePixelSpecification("BGRA", 7, colorModel, 4, alphaInfo3, componentsOrder2);
        BGRA = imagePixelSpecification8;
        ImagePixelSpecification imagePixelSpecification9 = new ImagePixelSpecification("ABGR", 8, colorModel, 4, alphaInfo2, componentsOrder2);
        ABGR = imagePixelSpecification9;
        $VALUES = new ImagePixelSpecification[]{imagePixelSpecification, imagePixelSpecification2, imagePixelSpecification3, imagePixelSpecification4, imagePixelSpecification5, imagePixelSpecification6, imagePixelSpecification7, imagePixelSpecification8, imagePixelSpecification9};
    }

    public ImagePixelSpecification(String str, int i, ColorModel colorModel, int i2, AlphaInfo alphaInfo, ComponentsOrder componentsOrder) {
        super(str, i);
        this.colorModel = colorModel;
        this.bytesPerPixel = i2;
        this.alphaInfo = alphaInfo;
        this.componentsOrder = componentsOrder;
    }

    public static ImagePixelSpecification from(Bitmap.Config config) {
        int i = JJ5.A00[config.ordinal()];
        if (i == 1) {
            return GRAY;
        }
        if (i == 2) {
            return RGBA;
        }
        throw AnonymousClass002.A05(config, "Unsupported Bitmap.Config: ", AnonymousClass001.A0k());
    }

    public static ImagePixelSpecification valueOf(String str) {
        return (ImagePixelSpecification) Enum.valueOf(ImagePixelSpecification.class, str);
    }

    public static ImagePixelSpecification[] values() {
        return (ImagePixelSpecification[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagePixelSpecification{colorModel=");
        sbA0k.append(this.colorModel);
        sbA0k.append(", bytesPerPixel=");
        sbA0k.append(this.bytesPerPixel);
        sbA0k.append(", alphaInfo=");
        sbA0k.append(this.alphaInfo);
        sbA0k.append(", componentsOrder=");
        sbA0k.append(this.componentsOrder);
        return AnonymousClass001.A0g(sbA0k, '}');
    }

    public static ImagePixelSpecification from(ColorModel colorModel, int i, AlphaInfo alphaInfo, ComponentsOrder componentsOrder) {
        for (ImagePixelSpecification imagePixelSpecification : values()) {
            if (imagePixelSpecification.colorModel == colorModel && imagePixelSpecification.bytesPerPixel == i && imagePixelSpecification.alphaInfo == alphaInfo && imagePixelSpecification.componentsOrder == componentsOrder) {
                return imagePixelSpecification;
            }
        }
        throw AnonymousClass001.A0L("Unsupported ImagePixelSpecification");
    }
}
