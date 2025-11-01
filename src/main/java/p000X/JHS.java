package p000X;

import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JHS {
    public static final SpannableString A00(CharSequence charSequence, List list) {
        C40344JAn c40344JAn;
        String str;
        C24750yX.A0I(charSequence, list);
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(charSequence);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC40254J6r abstractC40254J6r = (AbstractC40254J6r) it.next();
            if ((abstractC40254J6r instanceof C155057Ma) && (str = (c40344JAn = ((C155057Ma) abstractC40254J6r).A00).A07) != null) {
                int iA03 = C18P.A03(c40344JAn.A04);
                Integer num = c40344JAn.A03;
                float fIntValue = iA03 / (num != null ? num.intValue() : 1);
                String string = charSequence.toString();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int iA08 = AbstractC18130li.A08(string, str, 0, false);
                while (iA08 >= 0) {
                    Integer numValueOf = Integer.valueOf(iA08);
                    int length = str.length() + iA08;
                    AbstractC22356AkH.A1V(numValueOf, Integer.valueOf(length), arrayListA0t);
                    iA08 = AbstractC18130li.A08(string, str, length, false);
                }
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it2);
                    int iA04 = AbstractC22357AkI.A04(c03rA12);
                    int iA042 = AbstractC22356AkH.A04(c03rA12);
                    C37186Hk4 c37186Hk4 = new C37186Hk4();
                    c37186Hk4.A00 = fIntValue;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringA0d.setSpan(c37186Hk4, iA04, iA042, 33);
                }
            }
        }
        return spannableStringA0d;
    }
}
