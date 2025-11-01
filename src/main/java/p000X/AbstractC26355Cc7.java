package p000X;

import android.content.Context;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Cc7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26355Cc7 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SpannableString A00(Context context, BOE boe, String str, List list, boolean z) {
        String strA0t;
        String strA0t2;
        String strA02;
        C23863BOq c23863BOqA0w;
        int i;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C273418w c273418wA09 = AbstractC22354AkF.A09();
        Object objA05 = C273318u.A05(context, 66204);
        C271918d c271918dA00 = C271918d.A00(65553);
        BOD bodA0w = boe.A0w();
        if (bodA0w == null || (strA0t = bodA0w.A0t(1734516868)) == null || (strA0t2 = boe.A0t(1503728696)) == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BOD bodA0w2 = boe.A0w();
        if (bodA0w2 == null || (c23863BOqA0w = bodA0w2.A0w()) == null) {
            strA02 = "";
        } else {
            if (z) {
                arrayListA0t.add(c41681s6A0L.A0P(2132021030));
                i = 2132021033;
            } else {
                arrayListA0t.add(c41681s6A0L.A0P(2132021032));
                i = 2132021019;
            }
            arrayListA0t.add(c41681s6A0L.A0P(i));
            List listA00 = C22559Ane.A00(list, 1);
            if (!listA00.contains("public_profile") && !listA00.contains("gaming_profile")) {
                listA00 = AbstractC12100Xa.A0e(listA00, C24750yX.A07("public_profile"));
            }
            for (Object obj : listA00) {
                C4GG c4ggA0h = AbstractC93754aD.A0h(c23863BOqA0w, C23520BBl.class, -2135556312, 120614978);
                C24750yX.A0C(c4ggA0h);
                while (true) {
                    if (c4ggA0h.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                        if (C24750yX.areEqual(ht4A0V.A0t(106079), obj)) {
                            String strA0r = ht4A0V.A0r();
                            if (strA0r != null) {
                                arrayListA0t.add(strA0r);
                            }
                        }
                    }
                }
            }
            if (!arrayListA0t.isEmpty()) {
                strA02 = ((C53762aQ) c271918dA00.get()).A02(arrayListA0t);
            }
        }
        String strA0Q = c41681s6A0L.A0Q(2132021036, boe.A0l(), strA02, strA0t, C25506Bxi.A09(boe, str));
        SpannableString spannableString = new SpannableString(strA0Q);
        int iA08 = AbstractC18130li.A08(strA0Q, strA0t, 0, false);
        spannableString.setSpan(new C23035Avo(context, c273418wA09, objA05, strA0t2, 2), iA08, strA0t.length() + iA08, 33);
        return spannableString;
    }
}
