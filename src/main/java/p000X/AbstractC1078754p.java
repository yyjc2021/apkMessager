package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;

/* renamed from: X.54p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1078754p {
    public static final boolean A00(C78303kQ c78303kQ, int i, int i2) {
        int i3;
        int i4;
        int i5 = (int) (i * 1.3333334f);
        if (c78303kQ == null) {
            if (i5 < 2048.0f) {
                return false;
            }
            i3 = (int) (i2 * 1.3333334f);
            i4 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        } else {
            if (i5 < c78303kQ.A03) {
                return false;
            }
            i3 = (int) (i2 * 1.3333334f);
            i4 = c78303kQ.A02;
        }
        return i3 >= i4;
    }

    public static final boolean A01(C78303kQ c78303kQ, C2CF c2cf) {
        int i;
        int i2;
        if (c2cf == null) {
            return false;
        }
        C2CF.A03(c2cf);
        int i3 = c2cf.A02;
        if (i3 == 90 || i3 == 270) {
            C2CF.A03(c2cf);
            i = c2cf.A01;
            C2CF.A03(c2cf);
            i2 = c2cf.A05;
        } else {
            C2CF.A03(c2cf);
            i = c2cf.A05;
            C2CF.A03(c2cf);
            i2 = c2cf.A01;
        }
        return A00(c78303kQ, i, i2);
    }
}
