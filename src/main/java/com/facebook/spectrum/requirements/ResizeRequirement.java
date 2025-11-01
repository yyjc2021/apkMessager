package com.facebook.spectrum.requirements;

import com.facebook.spectrum.image.ImageSize;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ResizeRequirement {
    public Mode mode;
    public ImageSize targetSize;

    public enum Mode {
        EXACT(0),
        EXACT_OR_SMALLER(1),
        EXACT_OR_LARGER(2);

        public final int value;

        Mode(int i) {
            this.value = i;
        }

        public static Mode from(int i) {
            for (Mode mode : values()) {
                if (mode.value == i) {
                    return mode;
                }
            }
            throw AnonymousClass001.A0L("Unsupported Mode");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ResizeRequirement resizeRequirement = (ResizeRequirement) obj;
            if (this.mode != resizeRequirement.mode) {
                return false;
            }
            ImageSize imageSize = this.targetSize;
            ImageSize imageSize2 = resizeRequirement.targetSize;
            if (imageSize != null) {
                return imageSize.equals(imageSize2);
            }
            if (imageSize2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResizeRequirement{mode=");
        sbA0k.append(this.mode);
        sbA0k.append(", targetSize=");
        sbA0k.append(this.targetSize);
        return AnonymousClass001.A0f(sbA0k);
    }
}
