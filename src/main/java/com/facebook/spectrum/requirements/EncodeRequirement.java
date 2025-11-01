package com.facebook.spectrum.requirements;

import com.facebook.spectrum.image.EncodedImageFormat;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class EncodeRequirement {
    public final EncodedImageFormat format;
    public final Mode mode;
    public final int quality;

    public enum Mode {
        LOSSLESS(0),
        LOSSY(1),
        ANY(2);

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
            throw AnonymousClass001.A0L("Unsupported EncodeRequirement.Mode");
        }
    }

    public EncodeRequirement(EncodedImageFormat encodedImageFormat) {
        this(encodedImageFormat, Mode.ANY);
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof EncodeRequirement) {
                    EncodeRequirement encodeRequirement = (EncodeRequirement) obj;
                    if (!this.format.equals(encodeRequirement.format) || this.quality != encodeRequirement.quality || this.mode != encodeRequirement.mode) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EncodeRequirement{format=");
        sbA0k.append(this.format.identifier);
        sbA0k.append(", quality=");
        sbA0k.append(this.quality);
        sbA0k.append(", mode=");
        sbA0k.append(this.mode);
        return AnonymousClass001.A0f(sbA0k);
    }

    public EncodeRequirement(EncodedImageFormat encodedImageFormat, int i, Mode mode) {
        this.format = encodedImageFormat;
        this.quality = i;
        this.mode = mode;
    }

    public EncodeRequirement(EncodedImageFormat encodedImageFormat, Mode mode) {
        this(encodedImageFormat, 0, mode);
    }

    public EncodeRequirement(EncodedImageFormat encodedImageFormat, int i) {
        this(encodedImageFormat, i, Mode.ANY);
    }
}
