package p000X;

import android.graphics.PorterDuff;

/* renamed from: X.7W1, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class C7W1 {
    public static final /* synthetic */ int[] A00;

    static {
        int[] iArr = new int[PorterDuff.Mode.values().length];
        A00 = iArr;
        try {
            iArr[PorterDuff.Mode.DST_IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PorterDuff.Mode.DST_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PorterDuff.Mode.CLEAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
