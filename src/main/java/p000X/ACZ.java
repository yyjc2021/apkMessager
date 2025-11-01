package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* loaded from: classes5.dex */
public final class ACZ implements InterfaceC22167Agv {
    public final FbUserSession A00;
    public final C273418w A01;
    public final AIA A02;
    public final C9ZB A03;

    public ACZ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC165607oQ.A0M();
        this.A03 = C9ZB.A0t;
        this.A02 = new AIA(this, 3);
    }

    @Override // p000X.InterfaceC22167Agv
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A02);
        c186938qrA00.A06 = C9ZB.A0t;
        c186938qrA00.A04 = 2132020858;
        c186938qrA00.A03 = AbstractC165617oR.A0D(this.A01).A04(EnumC34131dQ.A0J);
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return new C209489xe(c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22167Agv
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C186288pk c186288pkA0U;
        C7pV c7pV;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!AbstractC165607oQ.A1Z(interfaceC164647mX) || (c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C69U.A00)) == null) {
            return false;
        }
        C186318pn c186318pn = (C186318pn) AbstractC12100Xa.A0V((List) c186288pkA0U.A00);
        InterfaceC21909AcT interfaceC21909AcT = c186318pn != null ? (InterfaceC21909AcT) c186318pn.A01 : null;
        return (!(interfaceC21909AcT instanceof C7pV) || (c7pV = (C7pV) interfaceC21909AcT) == null || c7pV.A01 == null) ? false : true;
    }
}
