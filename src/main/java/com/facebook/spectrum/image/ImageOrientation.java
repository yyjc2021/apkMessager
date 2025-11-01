package com.facebook.spectrum.image;

import p000X.AnonymousClass001;

/* loaded from: classes8.dex */
public enum ImageOrientation {
    UP(1),
    UP_MIRRORED(2),
    BOTTOM(3),
    BOTTOM_MIRRORED(4),
    LEFT_MIRRORED(5),
    RIGHT(6),
    RIGHT_MIRRORED(7),
    LEFT(8);

    public final short value;

    ImageOrientation(short s) {
        this.value = s;
    }

    public static ImageOrientation from(short s) {
        for (ImageOrientation imageOrientation : values()) {
            if (imageOrientation.value == s) {
                return imageOrientation;
            }
        }
        throw AnonymousClass001.A0L("Unsupported ImageOrientation");
    }
}
