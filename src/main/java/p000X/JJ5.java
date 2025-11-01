package p000X;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public abstract /* synthetic */ class JJ5 {
    public static final /* synthetic */ int[] A00;

    static {
        int[] iArr = new int[Bitmap.Config.values().length];
        A00 = iArr;
        try {
            AbstractC36437HSs.A1T(Bitmap.Config.ALPHA_8, iArr);
        } catch (NoSuchFieldError unused) {
        }
        try {
            AbstractC36437HSs.A1U(Bitmap.Config.ARGB_8888, iArr);
        } catch (NoSuchFieldError unused2) {
        }
    }
}
