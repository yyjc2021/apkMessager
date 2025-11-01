package p000X;

import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import java.util.Iterator;

/* renamed from: X.Mu3 */
/* loaded from: classes9.dex */
public final class C48118Mu3 {
    public MX4 A00;
    public MX4 A01;
    public String A02;
    public String A03;

    public static final MX4 A00(C48118Mu3 c48118Mu3) {
        MX4 mx4;
        Throwable th;
        MX4 mx42 = c48118Mu3.A00;
        if ((mx42 != null && (th = mx42.A01) != null) || ((mx4 = c48118Mu3.A01) != null && (th = mx4.A01) != null)) {
            return N6Z.A01(th);
        }
        Object obj = null;
        if (mx42 == null || mx4 == null) {
            return null;
        }
        Object obj2 = mx42.A00;
        C24750yX.A0F(obj2);
        Iterator it = ((Iterable) obj2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(((W3CCardDetail) next).A00.A0B, c48118Mu3.A02)) {
                obj = next;
                break;
            }
        }
        W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
        if (w3CCardDetail == null) {
            return N6Z.A01(AnonymousClass001.A0T(AbstractC10760Rg.A0k("Card id ", c48118Mu3.A02, " is not found.")));
        }
        MX4 mx43 = c48118Mu3.A01;
        C24750yX.A0F(mx43);
        Object obj3 = mx43.A00;
        C24750yX.A0F(obj3);
        String str = (String) obj3;
        String str2 = c48118Mu3.A03;
        C18P.A1I(str, str2);
        NE6 ne6 = new NE6();
        CardDetails cardDetails = w3CCardDetail.A00;
        ne6.A00 = cardDetails.A00;
        ne6.A0C = str2;
        ne6.A05 = cardDetails.A05;
        ne6.A04 = cardDetails.A04;
        ne6.A0A = str;
        ne6.A07 = cardDetails.A07;
        ne6.A09 = cardDetails.A09;
        ne6.A0B = cardDetails.A0B;
        CardDetails cardDetails2 = new CardDetails(ne6);
        boolean z = w3CCardDetail.A06;
        String str3 = w3CCardDetail.A02;
        C2N6.A07(str3, "latestBoundDevice");
        return N6Z.A00(new W3CCardDetail(cardDetails2, null, str3, w3CCardDetail.A03, w3CCardDetail.A04, null, z));
    }
}
