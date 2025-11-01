package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24506Bgt extends C1H4 {
    public FbUserSession A00;
    public MemoryViewModel A01;
    public D9D A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(AbstractC22361AkM.A0Q(C0RG.A03, iA1b, AbstractC165627oS.A0D()), C0RG.A00, C29680DwZ.A00(c479229a, this, new Object[iA1b], 38), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        D9D d9d = this.A02;
        MemoryViewModel memoryViewModel = this.A01;
        String str = this.A04;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93764aE.A0k(2, migColorScheme, d9d, memoryViewModel);
        C24508Bgv c24508Bgv = new C24508Bgv();
        c24508Bgv.A00 = fbUserSession;
        c24508Bgv.A03 = migColorScheme;
        c24508Bgv.A02 = d9d;
        c24508Bgv.A01 = memoryViewModel;
        c24508Bgv.A04 = str;
        return AbstractC22358AkJ.A0S(c24508Bgv, c41681s6, c2h4A0V, c29xA01);
    }
}
