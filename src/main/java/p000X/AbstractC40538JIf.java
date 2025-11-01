package p000X;

import android.graphics.Bitmap;

/* renamed from: X.JIf */
/* loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC40538JIf {
    public static final /* synthetic */ int[] A00;

    static {
        int[] iArr = new int[Bitmap.Config.values().length];
        A00 = iArr;
        try {
            AbstractC36437HSs.A1T(Bitmap.Config.RGB_565, iArr);
        } catch (NoSuchFieldError unused) {
        }
        try {
            AbstractC36437HSs.A1U(Bitmap.Config.ALPHA_8, iArr);
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Bitmap.Config.ARGB_4444.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Bitmap.Config.ARGB_8888.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
