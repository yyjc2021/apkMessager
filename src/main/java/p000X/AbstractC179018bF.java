package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8bF */
/* loaded from: classes5.dex */
public abstract class AbstractC179018bF {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C178368a2 c178368a2, C181488gO c181488gO) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(c178368a2, 2);
        C24750yX.A0G(fbUserSession, 3);
        Message message = c181488gO.A03;
        if (message != null && message.A0o != null && AbstractC182408iA.A07(message) && c181488gO.A0d) {
            C272118f.A01(67762);
            if (C18N.A1X(C1CO.A08(), 36324380963460626L)) {
                return false;
            }
        }
        C179028bG c179028bG = (C179028bG) C1C7.A02(null, fbUserSession, 67001);
        boolean z = c178368a2.A03;
        if (message == null || !AbstractC182408iA.A05(message)) {
            C178688ae c178688ae = (C178688ae) c179028bG.A01.get();
            C179038bH c179038bH = (C179038bH) C273418w.A0D(c178688ae.A01);
            FbUserSession fbUserSession2 = c178688ae.A00;
            C24750yX.A0B(message);
            if (!c179038bH.A01(fbUserSession2, message).isEmpty() || c181488gO.A0Z || !c181488gO.A0d || !c181488gO.A0e || C4IA.A03(message)) {
                C179438c3 c179438c3 = (C179438c3) C273418w.A0D(c179028bG.A0B);
                FbUserSession fbUserSession3 = c179028bG.A00;
                if (!c179438c3.A00(fbUserSession3, c181488gO, z) && !((C179278bm) C273418w.A0D(c179028bG.A0A)).D8m(fbUserSession3, c181488gO) && !((C179288bn) C273418w.A0D(c179028bG.A09)).D8m(fbUserSession3, c181488gO) && !((C179308bp) C273418w.A0D(c179028bG.A03)).D8m(fbUserSession3, c181488gO) && !((C179328br) C273418w.A0D(c179028bG.A0D)).D8m(fbUserSession3, c181488gO) && !((C179318bq) C273418w.A0D(c179028bG.A0C)).D8m(fbUserSession3, c181488gO)) {
                    C273418w.A0G(c179028bG.A06);
                    if (!((C179358bu) C273418w.A0D(c179028bG.A05)).D8m(fbUserSession3, c181488gO) && !((C179368bv) C273418w.A0D(c179028bG.A04)).D8m(fbUserSession3, c181488gO)) {
                        C273418w.A0G(c179028bG.A07);
                        if (!C118395hd.A01(message)) {
                            return false;
                        }
                    }
                }
            }
        } else {
            boolean zA02 = c181488gO.A02();
            if (!((C8V0) C273418w.A0D(c179028bG.A02)).D8m(c179028bG.A00, c181488gO) || zA02) {
                return false;
            }
        }
        return !((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null);
    }
}
