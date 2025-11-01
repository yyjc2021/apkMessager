package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Cq */
/* loaded from: classes4.dex */
public final class C109735Cq implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109745Cr c109745Cr = (C109745Cr) e7d;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c109745Cr, c79793nF);
        C195299Jc c195299JcA05 = C179298bo.A05(c41681s6, 0);
        c195299JcA05.A2P(fbUserSession);
        float f = c79793nF.A00;
        C179298bo c179298bo = c195299JcA05.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) c195299JcA05).A02;
        c179298bo.A01 = c41731sB.A01(f);
        c195299JcA05.A01.A00 = c41731sB.A02(22.0f);
        c195299JcA05.A2Q(c109745Cr.A00);
        C53612aB c53612aB = c109745Cr.A01;
        if (c53612aB == null) {
            c53612aB = c79793nF.A01;
        }
        c195299JcA05.A01.A04 = c53612aB;
        C179298bo c179298boA2N = c195299JcA05.A2N();
        C24750yX.A0C(c179298boA2N);
        return c179298boA2N;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109745Cr.class;
    }
}
