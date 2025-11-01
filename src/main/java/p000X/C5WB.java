package p000X;

import android.text.SpannedString;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5WB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5WB {
    @NeverInline
    public static final SpannedString A00(CharSequence charSequence) {
        Object c0ak;
        try {
            c0ak = SpannedString.valueOf(charSequence);
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0H("SafeSpannableString", "Failed to create SpannedString", thA00);
        }
        if (c0ak instanceof C0AK) {
            c0ak = null;
        }
        return (SpannedString) c0ak;
    }
}
