package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.Apd */
/* loaded from: classes6.dex */
public final class C22677Apd {
    public static final C22641Ap3 A00(C30374EKg c30374EKg, String str, int i, boolean z) {
        C22678Ape c22678Ape;
        String strA0m;
        C22679Apf c22679ApfA0w;
        String strA0m2;
        List listA0Z;
        String strA0t;
        String strA0n;
        String strA0n2;
        String strA0n3;
        if (c30374EKg == null || (c22678Ape = (C22678Ape) c30374EKg.A0L(-1890252483, C22678Ape.class, 1960284883)) == null || (strA0m = c22678Ape.A0m()) == null || (c22679ApfA0w = c22678Ape.A0w()) == null || (strA0m2 = c22679ApfA0w.A0m()) == null) {
            return null;
        }
        C22679Apf c22679ApfA0w2 = c22678Ape.A0w();
        String strA0l = c22679ApfA0w2 != null ? c22679ApfA0w2.A0l() : null;
        String str2 = "";
        if (strA0l == null) {
            strA0l = "";
        }
        HT4 ht4 = (HT4) c22678Ape.A0R(C22680Apg.class, 12235258);
        Uri uriA00 = (ht4 == null || (strA0n3 = ht4.A0n()) == null) ? null : AbstractC22676Apc.A00(strA0n3);
        HT4 ht4A0J = C18N.A0J(c22678Ape, B7L.class, 2074606664, -1222675315);
        Uri uriA002 = (ht4A0J == null || (strA0n2 = ht4A0J.A0n()) == null) ? null : AbstractC22676Apc.A00(strA0n2);
        HT4 ht4A0J2 = C18N.A0J(c22678Ape, B7K.class, -1421463617, 78953371);
        Uri uriA003 = (ht4A0J2 == null || (strA0n = ht4A0J2.A0n()) == null) ? null : AbstractC22676Apc.A00(strA0n);
        C22679Apf c22679ApfA0w3 = c22678Ape.A0w();
        if (c22679ApfA0w3 == null || (listA0Z = c22679ApfA0w3.A0Z(-2031017509)) == null) {
            listA0Z = C17700kr.A00;
        }
        C22679Apf c22679ApfA0w4 = c22678Ape.A0w();
        if (c22679ApfA0w4 != null && (strA0t = c22679ApfA0w4.A0t(1746464963)) != null) {
            str2 = strA0t;
        }
        if (uriA00 == null) {
            if (uriA003 == null) {
                return null;
            }
            uriA00 = uriA003;
        }
        C46118Lqn c46118Lqn = new C46118Lqn(strA0m2, strA0l, str2, listA0Z);
        JKm jKm = new JKm();
        jKm.A00 = null;
        return new C22641Ap3(uriA00, uriA003, uriA002, jKm, c46118Lqn, strA0m, str, i, z);
    }
}
