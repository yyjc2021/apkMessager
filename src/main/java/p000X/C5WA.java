package p000X;

import android.text.SpannedString;

/* renamed from: X.5WA, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5WA {
    public static final boolean A00(CharSequence charSequence) {
        SpannedString spannedStringA00;
        C5WC[] c5wcArr;
        C24750yX.A0G(charSequence, 0);
        if (charSequence.length() == 0 || (spannedStringA00 = C5WB.A00(charSequence)) == null || (c5wcArr = (C5WC[]) spannedStringA00.getSpans(0, spannedStringA00.length(), C5WC.class)) == null) {
            return false;
        }
        for (C5WC c5wc : c5wcArr) {
            if (c5wc.A00.A00()) {
                return true;
            }
        }
        return false;
    }
}
