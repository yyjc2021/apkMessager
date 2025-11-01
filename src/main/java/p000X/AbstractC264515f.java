package p000X;

import android.os.Trace;
import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.15f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC264515f {
    public static void A01(String str, String str2, String str3) {
        String strA0k = AbstractC10760Rg.A0k(str, str2, str3);
        if (strA0k.length() > 127 && str2 != null) {
            strA0k = AbstractC10760Rg.A0k(str, AnonymousClass001.A0d(str2, (StringTreeSet.OFFSET_BASE_ENCODING - str.length()) - str3.length()), str3);
        }
        Trace.beginSection(strA0k);
    }

    public static void A00() {
        Trace.endSection();
    }
}
