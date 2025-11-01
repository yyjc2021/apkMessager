package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes6.dex */
public final class DYP implements InterfaceC164367m2 {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;

    public static final void A00(Context context, DYP dyp) {
        long j = dyp.A02.A02;
        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
        N3I n3i = new N3I(AbstractC44809L6o.A00(362));
        n3i.A02(AbstractC93724aA.A00(308), String.valueOf(j));
        C44827L7j.A02(context, dyp.A00, null, c44827L7jA06, n3i.A00(), 90, 48);
    }

    @Override // p000X.InterfaceC164367m2
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) throws Resources.NotFoundException {
        C18O.A1K(c41681s6, 0, interfaceC1518978u);
        AbstractC93764aE.A0k(2, capabilities, abstractC89334Eq, c4h5);
        FbUserSession fbUserSession = this.A01;
        DFI dfiA01 = DFI.A01(c41681s6, this, 45);
        MigColorScheme migColorScheme = this.A03;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        String string = resourcesA09.getString(2132019173);
        String string2 = resourcesA09.getString(2132019168);
        String string3 = resourcesA09.getString(2132019169);
        C29Y c29y = C29X.A02;
        return new C25084BqD(dfiA01, fbUserSession, AbstractC165607oQ.A0d(null, AbstractC22358AkJ.A0n(C0RG.A00, migColorScheme.BHB())), migColorScheme, null, string, string2, string3, false);
    }

    @Override // p000X.InterfaceC164367m2
    public C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        AbstractC93754aD.A1L(c41681s6, c4h5);
        int i = AbstractC93944aY.A00;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        DBA dba = new DBA(resourcesA09.getString(2132019167));
        dba.A03 = AbstractC93744aC.A0k(resourcesA09, 2132019170);
        MigColorScheme migColorScheme = this.A03;
        dba.A0B(migColorScheme);
        DBA.A08(dba, c41681s6, this, 32);
        C93954aZ c93954aZA09 = dba.A09();
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
        c93934aXA0l.A2S(2132019171);
        c93934aXA0l.A2U(EnumC34121dP.A04);
        c93934aXA0l.A2W(c93954aZA09);
        C28260DSg.A01(c93934aXA0l, c4h5, 7);
        c93934aXA0l.A2a(true);
        return c93934aXA0l.A2N();
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        return ((C72Z) AbstractC22361AkM.A0g(interfaceC1518978u, C72Z.class)).A00;
    }
}
