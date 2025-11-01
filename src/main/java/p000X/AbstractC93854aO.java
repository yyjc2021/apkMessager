package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC93854aO {
    @NeverInline
    public static final String A00(Uri uri) {
        String strA03 = C24750yX.A03(uri);
        return strA03.length() > 30 ? AbstractC10760Rg.A0Z(C24750yX.A05(strA03, 0, 30), "...") : strA03;
    }

    public static final void A01(C2CD c2cd) {
        C0CO.A01(Boolean.valueOf(c2cd.A0E.mValue <= EnumC49242Fa.ENCODED_MEMORY_CACHE.mValue));
    }
}
