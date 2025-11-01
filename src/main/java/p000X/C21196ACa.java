package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ACa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21196ACa implements InterfaceC22167Agv {
    public final C273418w A00;
    public final C273418w A01;
    public final C9ZB A02;
    public final C4H5 A03;
    public final FbUserSession A04;
    public final AIA A05;

    public C21196ACa(FbUserSession fbUserSession, C4H5 c4h5) {
        C18P.A1I(fbUserSession, c4h5);
        this.A04 = fbUserSession;
        this.A03 = c4h5;
        this.A00 = C273318u.A00(69171);
        this.A01 = AbstractC165607oQ.A0M();
        this.A02 = C9ZB.A0e;
        this.A05 = new AIA(this, 4);
    }

    @Override // p000X.InterfaceC22167Agv
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A05);
        C9ZB c9zb = this.A02;
        c186938qrA00.A06 = c9zb;
        C2N6.A07(c9zb, "type");
        c186938qrA00.A04 = 2132032575;
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return C186938qr.A01(EnumC34131dQ.A52, AbstractC165617oR.A0D(this.A01), c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22167Agv
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C206879rc c206879rc = (C206879rc) C273418w.A0D(this.A00);
        return !((C208669vo) C273418w.A0D(c206879rc.A00)).A00(this.A04, interfaceC164647mX) && (interfaceC164647mX instanceof C5W2) && !AbstractC18130li.A0Q(((C5W2) interfaceC164647mX).A03) && C18N.A1X(C1CO.A08(), 2342157103730401358L) && ((C2AO) C273418w.A0D(c206879rc.A01)).A0C();
    }
}
