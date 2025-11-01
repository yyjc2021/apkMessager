package p000X;

import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.MbH */
/* loaded from: classes9.dex */
public abstract class AbstractC47037MbH {
    public static final void A00(NG9 ng9, C99544kt c99544kt, BTP btp) {
        boolean zA1Z = AbstractC22357AkI.A1Z(btp);
        Integer num = (Integer) btp.A00;
        boolean zA1W = C18O.A1W(num, C0RG.A00);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C03R c03rA17 = C18N.A17("Contact", C100314mH.A06((List) c48213Mw2.A0K.A01));
        List listA00 = C48213Mw2.A00(c48213Mw2);
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(listA00, 0);
        Iterator it = listA00.iterator();
        while (it.hasNext()) {
            CardDetails cardDetails = ((W3CCardDetail) it.next()).A00;
            String str = cardDetails.A0B;
            if (str != null) {
                AbstractC22356AkH.A1V(str, AbstractC48419N4h.A00(cardDetails), arrayListA0v);
            }
        }
        Map mapA0y = AbstractC93754aD.A0y("Payment", C05A.A08(arrayListA0v), c03rA17);
        C99424kh c99424kh = ng9.A0D;
        c99544kt.A01 = NQJ.A00(c48213Mw2, c99424kh);
        C46100LqB c46100LqB = c48213Mw2.A02;
        c99544kt.A04 = zA1W ? c46100LqB.A07 : c46100LqB.A06;
        Set setA0A = NQJ.A0A(c48213Mw2, btp);
        c99544kt.A07 = setA0A != null ? AbstractC12100Xa.A0m(setA0A) : C17700kr.A00;
        c99544kt.A0A = mapA0y;
        Set setA0B = NQJ.A0B(c48213Mw2, num);
        c99544kt.A09 = setA0B != null ? AbstractC12100Xa.A0m(setA0B) : C17700kr.A00;
        C24750yX.A0G(c99424kh, zA1Z ? 1 : 0);
        MHW mhw = MHW.A02;
        if (!AbstractC44814L6t.A1V(NQJ.A05(c48213Mw2), NMz.A03)) {
            mhw = null;
        }
        MHW mhw2 = MHW.A03;
        if (!AbstractC44814L6t.A1V(NQJ.A05(c48213Mw2), AbstractC44811L6q.A1V(c99424kh) ? NMz.A05 : NMz.A0B)) {
            mhw2 = null;
        }
        List listA1I = AbstractC16250gj.A1I(mhw, mhw2, AbstractC44814L6t.A1V(NQJ.A05(c48213Mw2), NMz.A0G) ? MHW.A05 : null);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1I);
        Iterator it2 = listA1I.iterator();
        while (it2.hasNext()) {
            arrayListA1R.add(((MHW) it2.next()).value);
        }
        c99544kt.A08 = arrayListA1R;
    }
}
