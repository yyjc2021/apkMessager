package p000X;

import android.text.Layout;

/* loaded from: classes8.dex */
public abstract /* synthetic */ class JIZ {
    public static final /* synthetic */ int[] A00;

    static {
        int[] iArr = new int[Layout.Alignment.values().length];
        try {
            AbstractC36437HSs.A1T(Layout.Alignment.ALIGN_CENTER, iArr);
        } catch (NoSuchFieldError unused) {
        }
        try {
            AbstractC36437HSs.A1U(Layout.Alignment.ALIGN_OPPOSITE, iArr);
        } catch (NoSuchFieldError unused2) {
        }
        A00 = iArr;
    }
}
