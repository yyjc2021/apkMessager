package p000X;

import java.net.URI;

/* renamed from: X.7Tq */
/* loaded from: classes4.dex */
public abstract class AbstractC156047Tq {
    public static final String A00(URI uri) {
        String strA03 = C24750yX.A03(uri);
        String strA0M = AbstractC10760Rg.A0M("facebook.com", '/');
        int iA08 = AbstractC18130li.A08(strA03, strA0M, 0, false);
        return iA08 >= 0 ? AbstractC93734aB.A18(strA03, iA08 + strA0M.length()) : "";
    }
}
