package p000X;

import android.util.Pair;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.HfK */
/* loaded from: classes8.dex */
public abstract class AbstractC36910HfK {
    @NeverInline
    public static int A00(InterfaceC44379Kvh interfaceC44379Kvh, List list) {
        for (int i = 0; i < list.size(); i++) {
            HTZ htz = (HTZ) list.get(i);
            if (htz.getId() != null && interfaceC44379Kvh.DEn(htz)) {
                return i;
            }
        }
        return -1;
    }

    public static Pair A01(HTZ htz, InterfaceC44379Kvh interfaceC44379Kvh) {
        Object objA0v;
        int iA00;
        int[] iArrB6T = AbstractC36539HXs.A00().B6T(htz.A05);
        int length = iArrB6T.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                objA0v = Collections.EMPTY_LIST;
                iA00 = -1;
                break;
            }
            int i2 = iArrB6T[i];
            List listAeZ = htz.AeZ(i2);
            iA00 = A00(interfaceC44379Kvh, listAeZ);
            if (iA00 >= 0) {
                objA0v = AnonymousClass001.A0v(listAeZ);
                htz.A06.put(i2, objA0v);
                break;
            }
            i++;
        }
        return C18O.A09(objA0v, iA00);
    }

    public static ArrayList A02(HTZ htz, List list) {
        ArrayList arrayListA0r = C18O.A0r(list);
        for (int i = 0; i < list.size(); i++) {
            L02 l02 = (L02) list.get(i);
            if (l02 != null) {
                if ((l02 instanceof HTZ) && ((HTZ) l02).A05 == 13346) {
                    List listAwH = ((HTZ) l02).AwH(32);
                    for (int i2 = 0; i2 < listAwH.size(); i2++) {
                        HTZ htz2 = (HTZ) listAwH.get(i2);
                        arrayListA0r.add(AbstractC36696Hbj.A00(htz.A01, new C36909HfJ(htz.A02, htz2), htz2));
                    }
                } else {
                    HTZ htz3 = (HTZ) l02;
                    arrayListA0r.add(AbstractC36696Hbj.A00(htz.A01, new C36909HfJ(htz.A02, htz3), htz3));
                }
            }
        }
        return arrayListA0r;
    }

    @NeverInline
    public static void A03(HYP hyp, String str, List list) {
        hyp.A0E(new C36911HfL(new C36941Hfr(str)), new C39378Inz(str, list, 1));
    }

    @NeverInline
    public static void A04(HYP hyp, String str, List list) {
        hyp.A0E(new C36911HfL(new C36941Hfr(str)), new C39378Inz(str, list, 0));
    }

    @NeverInline
    public static void A05(HYP hyp, String str, List list) {
        C36941Hfr c36941Hfr = new C36941Hfr(str);
        Pair pairA0e = AbstractC36435HSq.A0e(new C36911HfL(c36941Hfr), new C36913HfN(c36941Hfr, list));
        hyp.A0E((InterfaceC44379Kvh) pairA0e.first, (AbstractC36908HfI) pairA0e.second);
    }
}
