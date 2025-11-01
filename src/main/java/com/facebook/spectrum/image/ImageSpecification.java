package com.facebook.spectrum.image;

import p000X.AbstractC165597oP;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;

/* loaded from: classes10.dex */
public class ImageSpecification {
    public final ImageChromaSamplingMode chromaSamplingMode;
    public final ImageFormat format;
    public final ImageMetadata metadata;
    public final ImageOrientation orientation;
    public final ImagePixelSpecification pixelSpecification;
    public final ImageSize size;

    public ImageSpecification(ImageSize imageSize, ImageFormat imageFormat, ImagePixelSpecification imagePixelSpecification) {
        this(imageSize, imageFormat, imagePixelSpecification, ImageOrientation.UP, null, new ImageMetadata());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ImageSpecification imageSpecification = (ImageSpecification) obj;
            if (!this.size.equals(imageSpecification.size) || !this.format.equals(imageSpecification.format) || this.pixelSpecification != imageSpecification.pixelSpecification || this.orientation != imageSpecification.orientation || this.chromaSamplingMode != imageSpecification.chromaSamplingMode) {
                return false;
            }
            ImageMetadata imageMetadata = this.metadata;
            ImageMetadata imageMetadata2 = imageSpecification.metadata;
            if (imageMetadata != null) {
                return imageMetadata.equals(imageMetadata2);
            }
            if (imageMetadata2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass002.A03(this.orientation, AnonymousClass002.A03(this.pixelSpecification, AnonymousClass002.A03(this.format, C18N.A06(this.size)))) + AnonymousClass001.A03(this.chromaSamplingMode)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImageSpecification{size=");
        sbA0k.append(this.size);
        sbA0k.append(", format=");
        sbA0k.append(this.format);
        sbA0k.append(", pixelSpecification=");
        sbA0k.append(this.pixelSpecification);
        sbA0k.append(AbstractC165597oP.A00(29));
        sbA0k.append(this.orientation);
        sbA0k.append(", chromaSamplingMode=");
        sbA0k.append(this.chromaSamplingMode);
        sbA0k.append(AbstractC36434HSp.A00(4));
        sbA0k.append(this.metadata);
        return AnonymousClass001.A0f(sbA0k);
    }

    public ImageSpecification(ImageSize imageSize, ImageFormat imageFormat, ImagePixelSpecification imagePixelSpecification, ImageOrientation imageOrientation, ImageChromaSamplingMode imageChromaSamplingMode, ImageMetadata imageMetadata) {
        if (imageSize != null) {
            this.size = imageSize;
            if (imageFormat != null) {
                this.format = imageFormat;
                if (imagePixelSpecification != null) {
                    this.pixelSpecification = imagePixelSpecification;
                    if (imageOrientation != null) {
                        this.orientation = imageOrientation;
                        this.chromaSamplingMode = imageChromaSamplingMode;
                        this.metadata = imageMetadata;
                        return;
                    }
                    throw new NullPointerException();
                }
                throw new NullPointerException();
            }
            throw new NullPointerException();
        }
        throw new NullPointerException();
    }
}
