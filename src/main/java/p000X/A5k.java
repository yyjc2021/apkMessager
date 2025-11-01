package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class A5k {
    public static final C26u A00(C41681s6 c41681s6) {
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A1B(2);
        c26uA00.A0G();
        c26uA00.A0T();
        c26uA00.A0J();
        c26uA00.A10(14.0f);
        return c26uA00;
    }

    public static final C2H1 A01(C29X c29x, C29T c29t, MigColorScheme migColorScheme, String str, String str2) {
        C29T c29t2 = c29t;
        if (c29t == null) {
            c29t2 = C29T.A0C;
        }
        return new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x, null, EnumC49722Gy.A04, C29V.A09, null, c29t2, migColorScheme, null, str, null, str2, 1.0f, Float.MAX_VALUE, 3, true, false, true, false, false, false, false);
    }

    public static final C2H1 A02(C29X c29x, MigColorScheme migColorScheme, String str) {
        C29T c29t = C29T.A04;
        return new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x, null, EnumC49722Gy.A04, C29V.A0B, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    public static final List A03(String str) {
        List listA03 = C09O.A03(C09O.A0A(C21805Aag.A00, new C03L("entity_id=(\\d+)").A05(str)));
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA03);
        Iterator it = listA03.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(C18N.A0a(AnonymousClass001.A0h(it)));
        }
        return arrayListA1R;
    }

    public static final List A04(String str, String str2) {
        ArrayList arrayListA1S;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            if (str2 == null || AbstractC18130li.A0Q(str2)) {
                List listA0w = C18O.A0w(str, ", ", 0);
                arrayListA1S = AnonymousClass177.A1S(listA0w);
                Iterator it = listA0w.iterator();
                while (it.hasNext()) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(AbstractC93744aC.A0r(AnonymousClass001.A0h(it)));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    arrayListA1S.add(uriA04);
                }
            } else {
                List listA0w2 = C18O.A0w(str, ", ", 0);
                List listA0w3 = C18O.A0w(str2, ", ", 0);
                if (listA0w2.size() == listA0w3.size()) {
                    C271818c c271818cA00 = C271818c.A00(284);
                    Iterator it2 = listA0w2.iterator();
                    Iterator it3 = listA0w3.iterator();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(Math.min(AnonymousClass177.A1Q(listA0w2, 10), AnonymousClass177.A1Q(listA0w3, 10)));
                    while (it2.hasNext() && it3.hasNext()) {
                        arrayListA0u.add(((C0C9) c271818cA00.get()).A04(null, AbstractC93744aC.A0r((String) it2.next()), AbstractC93744aC.A0r(AnonymousClass001.A0h(it3)), false));
                    }
                    List listA0j = AbstractC12100Xa.A0j(arrayListA0u);
                    arrayListA1S = AnonymousClass177.A1S(listA0j);
                    Iterator it4 = listA0j.iterator();
                    while (it4.hasNext()) {
                        Uri uriA042 = null;
                        try {
                            uriA042 = C0C4.A04(AnonymousClass001.A0h(it4));
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        arrayListA1S.add(uriA042);
                    }
                }
            }
            return AbstractC12100Xa.A0j(arrayListA1S);
        }
        return null;
    }
}
