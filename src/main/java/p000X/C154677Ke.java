package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.7Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154677Ke extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C181488gO c181488gO = this.A02;
        Integer num = c181488gO.A0F;
        C24750yX.A0B(num);
        boolean z = c181488gO.A0a;
        Message message = c181488gO.A03;
        C178458aD c178458aD = new C178458aD(message.A0V, num, 0, false, z, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false);
        C41681s6 c41681s6 = c479229a.A06;
        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c178478aFA05.A2P(fbUserSession);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
        c178438aBA05.A2P(fbUserSession);
        c178438aBA05.A2R(c178458aD);
        c178438aBA05.A2Q(interfaceC187048r6);
        String strA13 = AbstractC93734aB.A13(message);
        if (strA13 == null) {
            strA13 = c41681s6.A0P(2132021507);
        }
        c178438aBA05.A2S(strA13);
        c178478aFA05.A2Q(c178438aBA05.A2N());
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A2R(interfaceC187048r6);
        return c178478aFA05.A2N();
    }
}
