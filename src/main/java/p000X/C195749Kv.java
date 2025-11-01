package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195749Kv extends C1H4 {
    public FbUserSession A00;
    public InterfaceC36427HSh A01;
    public MigColorScheme A02;
    public boolean A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C196299My c196299My;
        C24750yX.A0G(c479229a, 0);
        InterfaceC36427HSh interfaceC36427HSh = this.A01;
        if (interfaceC36427HSh instanceof C21236ADr) {
            FbUserSession fbUserSession = this.A00;
            C21236ADr c21236ADr = (C21236ADr) interfaceC36427HSh;
            MigColorScheme migColorScheme = this.A02;
            boolean z = this.A03;
            C18Q.A0W(fbUserSession, c21236ADr, migColorScheme);
            C9NA c9na = new C9NA();
            c9na.A00 = fbUserSession;
            c9na.A01 = c21236ADr;
            c9na.A02 = migColorScheme;
            c9na.A03 = z;
            c196299My = c9na;
        } else {
            int i = C196299My.A03;
            FbUserSession fbUserSession2 = this.A00;
            C24750yX.A0K(interfaceC36427HSh, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.xma.BroadcastFlowFallbackXMAPreviewModel");
            C21237ADs c21237ADs = (C21237ADs) interfaceC36427HSh;
            MigColorScheme migColorScheme2 = this.A02;
            C18Q.A0W(fbUserSession2, c21237ADs, migColorScheme2);
            C196299My c196299My2 = new C196299My();
            c196299My2.A00 = fbUserSession2;
            c196299My2.A01 = c21237ADs;
            c196299My2.A02 = migColorScheme2;
            c196299My = c196299My2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A0C, 1.0f, 1), C0RG.A00, 1, Double.doubleToRawLongBits(1.0d));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165617oR.A0J(c196299My, c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00);
    }
}
