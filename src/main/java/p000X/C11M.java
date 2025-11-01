package p000X;

import android.text.TextUtils;

/* renamed from: X.11M, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C11M {
    public static void A01(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
    }

    public static void A02(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void A00(CharSequence charSequence) {
        if (!(!TextUtils.isEmpty(charSequence))) {
            throw new IllegalArgumentException();
        }
    }
}
