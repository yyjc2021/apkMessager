package p000X;

import android.util.SparseArray;
import android.view.autofill.AutofillValue;
import com.fbpay.w3c.CardDetails;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class N4R {
    public static final void A00(NG9 ng9, BTP btp, Map map) {
        C48213Mw2 c48213Mw2 = ng9.A07;
        if (c48213Mw2.A0D.A00 != C0RG.A01) {
            LJ5 lj5 = ng9.A08;
            C99424kh c99424kh = ng9.A0D;
            C24750yX.A0G(c99424kh, 0);
            SparseArray<AutofillValue> sparseArrayA00 = NNt.A00(lj5, c99424kh, map);
            if (!map.isEmpty()) {
                String strA0j = C18O.A0j(", ", map.keySet(), null);
                C48213Mw2 c48213Mw22 = ng9.A07;
                MHW mhwA00 = NQJ.A00(c48213Mw22, ng9.A0D);
                Map mapA0x = C18O.A0x("autofill_tags", strA0j);
                EnumC99524kr enumC99524krA00 = NNm.A00(c48213Mw22, C0RG.A00);
                NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524krA00 != null ? enumC99524krA00.value : null, mapA0x, false), mhwA00, ng9, null, "AUTOFILL_APPLY_INIT");
            }
            C24750yX.A0G(btp, 1);
            Integer num = C0RG.A0j;
            Integer num2 = C0RG.A05;
            Integer num3 = C0RG.A00;
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num2, num3, num3);
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            NMT.A02(ng9, c99544ktA00, btp);
            NG9.A01(ng9, c99544ktA00);
            LVK lvk = ng9.A0M;
            if (lvk == null) {
                Integer num4 = C0RG.A0N;
                N4W.A01(ng9, btp, num4, num4);
                return;
            }
            c48213Mw2.A02.A08 = map;
            M1G m1g = ((LVJ) lvk).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.autofill(sparseArrayA00);
            N4W.A00(ng9, btp);
        }
    }

    public static final void A01(NG9 ng9, CardDetails cardDetails) {
        A00(ng9, ng9.A07.A0A.A01, C05A.A05(C100314mH.A04(NHH.A01(ng9, C0RG.A01)), NQ7.A04(cardDetails)));
    }
}
