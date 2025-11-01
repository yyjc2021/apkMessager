package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes6.dex */
public final class DYN implements InterfaceC164367m2 {
    public FbUserSession A00;
    public C273418w A01;
    public MigColorScheme A02;

    @Override // p000X.InterfaceC164367m2
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) throws Resources.NotFoundException {
        boolean zA0V = C24750yX.A0V(c41681s6, interfaceC1518978u);
        AbstractC93764aE.A0k(2, capabilities, abstractC89334Eq, c4h5);
        FbUserSession fbUserSession = this.A00;
        DFJ dfjA01 = DFJ.A01(c4h5, interfaceC1518978u, this, 20);
        MigColorScheme migColorScheme = this.A02;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        String string = resourcesA09.getString(2132019184);
        String string2 = resourcesA09.getString(2132019181);
        String string3 = resourcesA09.getString(2132019182);
        Integer numValueOf = Integer.valueOf(((D9f) C273418w.A0D(this.A01)).A03(COA.A06, migColorScheme));
        C29Y c29y = C29X.A02;
        return new C25084BqD(dfjA01, fbUserSession, AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2), migColorScheme, numValueOf, string, string2, string3, zA0V);
    }

    @Override // p000X.InterfaceC164367m2
    public /* synthetic */ C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        return null;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        return ((C70J) AbstractC22361AkM.A0g(interfaceC1518978u, C70J.class)).A06;
    }
}
