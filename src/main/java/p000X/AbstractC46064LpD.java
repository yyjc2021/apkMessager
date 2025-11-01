package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.syncedclock.gen.ReceivedMessagesCache;
import com.facebook.rsys.syncedclock.gen.SyncedClockProxy;
import com.facebook.webrtc.lite.SignalingHandler;
import com.facebook.webrtc.signaling.WebrtcSignalingMessageInterface;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpD */
/* loaded from: classes9.dex */
public abstract class AbstractC46064LpD extends AbstractC878046y {
    public static final C44919LCl A00(C45U c45u) throws NumberFormatException {
        C44919LCl c44919LCl = C44919LCl.$redex_init_class;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C44919LCl c44919LCl2 = new C44919LCl();
        c44919LCl2.A01 = c1AeA0D;
        c44919LCl2.A04 = AbstractC93734aB.A0b();
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c44919LCl2.A03 = C273318u.A03(interfaceC76673fl, 66155);
        c44919LCl2.A09 = AbstractC22354AkF.A0M();
        c44919LCl2.A02 = C273518x.A00(131140);
        c44919LCl2.A05 = C273318u.A03(interfaceC76673fl, 99411);
        c44919LCl2.A08 = C273318u.A03(interfaceC76673fl, 69513);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A09(interfaceC76673fl, 65552));
        c44919LCl2.A00 = fbUserSessionA0A;
        c44919LCl2.A06 = C273318u.A03(interfaceC76673fl, 67575);
        c44919LCl2.A07 = C273518x.A00(67574);
        C8RC c8rc = new C8RC((WebrtcSignalingMessageInterface) AbstractC272018e.A09(interfaceC76673fl, 66747));
        c44919LCl2.A0A = c8rc;
        long j = Long.parseLong(((FbUserSessionImpl) fbUserSessionA0A).A00);
        C273418w.A0D(c44919LCl2.A02);
        c44919LCl2.A0C = SignalingHandler.CProxy.createSignalingHandler(j, Long.parseLong("256002347743983"), AbstractC44813L6s.A0d(c44919LCl2.A09), c8rc, (SyncedClockProxy) C273418w.A0D(c44919LCl2.A08), (ReceivedMessagesCache) C273418w.A0D(c44919LCl2.A05));
        c44919LCl2.A0B = C1CO.A03();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c44919LCl2;
    }
}
