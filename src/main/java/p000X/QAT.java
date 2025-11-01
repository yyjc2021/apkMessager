package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class QAT {
    public static final C50978Ohy A00(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        if (str.equals("")) {
            return null;
        }
        try {
            List listA0N = AbstractC18130li.A0N(str, new String[]{"|"}, 0);
            String strA0w = C24750yX.areEqual(listA0N.get(0), StrictModeDI.empty) ? null : C18N.A0w(listA0N, 0);
            String strA0w2 = C24750yX.areEqual(listA0N.get(1), StrictModeDI.empty) ? null : C18N.A0w(listA0N, 1);
            if (C24750yX.areEqual(listA0N.get(2), StrictModeDI.empty)) {
                num = null;
            } else {
                String strA0w3 = C18N.A0w(listA0N, 2);
                if (!strA0w3.equals("VIDEO")) {
                    throw AnonymousClass001.A0L(strA0w3);
                }
                num = C0RG.A00;
            }
            return new C50978Ohy(strA0w, num, strA0w2);
        } catch (Exception e) {
            C18960nH.A0H("FOAFeedItem", "Error parsing FOAFeedItem", e);
            return null;
        }
    }
}
