package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.D9e */
/* loaded from: classes6.dex */
public final class C27840D9e {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public BTP A04;
    public AiBotImmersivePreviewFetchService A05;
    public String A06;
    public String A07;
    public List A08;
    public Map A09;
    public Set A0A;

    public static final BTP A00(C27840D9e c27840D9e, boolean z) {
        List list;
        C273418w.A0G(c27840D9e.A01);
        FbUserSession fbUserSession = c27840D9e.A00;
        if (!C18N.A1X(C1CO.A05(fbUserSession), 72340211486429731L)) {
            return c27840D9e.A04;
        }
        if (z) {
            c27840D9e.A0A.addAll(C27829D8l.A00(((FbUserSessionImpl) fbUserSession).A00));
        }
        BTP btp = c27840D9e.A04;
        if (btp == null || (list = (List) btp.A00) == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!AbstractC12100Xa.A15(c27840D9e.A0A, ((C23924BRb) obj).A0I)) {
                arrayListA0t.add(obj);
            }
        }
        List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
        BTP btp2 = c27840D9e.A04;
        if (btp2 == null) {
            return null;
        }
        E6D e6d = (E6D) btp2.A01;
        String str = btp2.A02;
        C24750yX.A0I(e6d, listA0m);
        return new BTP(e6d, str, listA0m);
    }

    public static final C81093pf A01(C27840D9e c27840D9e) {
        return AbstractC22357AkI.A0O(c27840D9e.A03);
    }

    public static String A02(C23341B4m c23341B4m) {
        return C23341B4m.A04(c23341B4m).A05.A07;
    }

    public static final void A03(BTP btp, C27840D9e c27840D9e) {
        List<C23924BRb> list;
        if (btp == null || (list = (List) btp.A00) == null) {
            return;
        }
        for (C23924BRb c23924BRb : list) {
            c27840D9e.A09.put(String.valueOf(c23924BRb.A0B.A02), new BSM(c23924BRb, 1, AnonymousClass001.A06()));
        }
    }
}
