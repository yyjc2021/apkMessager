package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bog */
/* loaded from: classes6.dex */
public final class C24989Bog extends C1H4 {
    public final Pj8 A00;
    public final FbUserSession A01;
    public final ThreadSummary A02;
    public final String A03;
    public final FSY A04;

    public C24989Bog(Pj8 pj8, FbUserSession fbUserSession, FSY fsy, ThreadSummary threadSummary, String str) {
        C18O.A1N(fbUserSession, 1, pj8);
        this.A01 = fbUserSession;
        this.A04 = fsy;
        this.A02 = threadSummary;
        this.A03 = str;
        this.A00 = pj8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ?? A0t;
        C24750yX.A0G(c479229a, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A02;
        C24750yX.A0G(fbUserSession, 0);
        C272118f.A01(82554);
        String strA0k = C18O.A0k(C1CO.A08(), 36883233519895975L);
        if (!DAF.A03(threadSummary) || AbstractC93744aC.A0r(strA0k).length() == 0 || strA0k.equals("\"\"")) {
            A0t = C17700kr.A00;
        } else {
            List list = (List) C5I4.A03.A00(strA0k, new C2WP(HHB.A00));
            A0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object obj = DAF.A00.get(((C23915BQs) it.next()).A00);
                if (obj != null) {
                    A0t.add(obj);
                }
            }
        }
        if (A0t.isEmpty()) {
            FSY fsy = this.A04;
            for (String str : fsy.A00.A00.B1f()) {
                arrayListA0t.add(fsy.A00.A00.Acm(c479229a.A06, str));
            }
        } else {
            Iterator it2 = A0t.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                FSY fsy2 = this.A04;
                if (AbstractC061004r.A0I(strA0h, fsy2.A00.A00.B1f())) {
                    arrayListA0t.add(fsy2.A00.A00.Acm(c479229a.A06, strA0h));
                }
            }
        }
        if (arrayListA0t.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        C41681s6 c41681s6 = c479229a.A06;
        int size = arrayListA0t.size();
        boolean z = ((AbstractC22356AkH.A01(c41681s6, Double.doubleToRawLongBits(60.0d)) * size) + 32) + ((size - 1) * 20) > ((HTD) C272118f.A01(67301)).A07();
        C29Y c29y = C29X.A02;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0);
        if (!z) {
            C29X c29xA0d = AbstractC165607oQ.A0d(null, c61672qwA0q);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(70.0d);
            Integer num = C0RG.A0C;
            C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(c29xA0d, num, 0, jDoubleToRawLongBits), C0RG.A0H, 0, 9221401712017801264L), num, C29961E3c.A00(this, 35));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                AbstractC22357AkI.A1J(c2h4A0V, it3);
            }
            return C2H5.A0o(c41681s6, c2h4A0V, c29xA0Y, enumC49622Gn);
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, c61672qwA0q);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(70.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(c29xA0d2, num2, 0, jDoubleToRawLongBits2), C0RG.A0H, 0, 9221401712017801264L), num2, C29961E3c.A00(this, 34));
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(9221401712017801236L), AbstractC22352AkD.A0f(9221401712017801232L), AbstractC22352AkD.A0f(9221401712017801232L));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        Iterator it4 = arrayListA0t.iterator();
        while (it4.hasNext()) {
            c120905mt.A00((C1GB) it4.next());
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0Y2, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
