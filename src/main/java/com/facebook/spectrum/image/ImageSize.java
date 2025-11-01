package com.facebook.spectrum.image;

import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ImageSize {
    public static final int MAX_IMAGE_SIDE_DIMENSION = 65536;
    public final int height;
    public final int width;

    /* JADX WARN: Removed duplicated region for block: B:26:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImageSize(int i, int i2) {
        boolean z;
        if (i >= 0) {
            z = i <= 65536;
        }
        String strA0V = AbstractC10760Rg.A0V("width=", i);
        if (!z) {
            throw AnonymousClass001.A0L(strA0V);
        }
        boolean z2 = i2 >= 0 && i2 <= 65536;
        String strA0V2 = AbstractC10760Rg.A0V("height=", i2);
        if (!z2) {
            throw AnonymousClass001.A0L(strA0V2);
        }
        this.width = i;
        this.height = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ImageSize imageSize = (ImageSize) obj;
                if (this.width != imageSize.width || this.height != imageSize.height) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("ImageSize{width=", ", height=", '}', this.width, this.height);
    }
}
