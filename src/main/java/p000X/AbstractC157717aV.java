package p000X;

import android.os.Bundle;
import android.text.Spanned;

/* renamed from: X.7aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157717aV {
    public static final String A03 = Integer.toString(0, 36);
    public static final String A00 = Integer.toString(1, 36);
    public static final String A01 = Integer.toString(2, 36);
    public static final String A04 = Integer.toString(3, 36);
    public static final String A02 = Integer.toString(4, 36);

    public static Bundle A00(Bundle bundle, Spanned spanned, Object obj, int i) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(A03, spanned.getSpanStart(obj));
        bundleA0G.putInt(A00, spanned.getSpanEnd(obj));
        bundleA0G.putInt(A01, spanned.getSpanFlags(obj));
        bundleA0G.putInt(A04, i);
        if (bundle != null) {
            bundleA0G.putBundle(A02, bundle);
        }
        return bundleA0G;
    }
}
