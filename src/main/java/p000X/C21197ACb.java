package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ACb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21197ACb implements InterfaceC22167Agv {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C9ZB A05;
    public final AIA A06;

    public C21197ACb(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(69172);
        this.A04 = AbstractC165607oQ.A0M();
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67625);
        this.A05 = C9ZB.A0d;
        this.A06 = new AIA(this, 1);
    }

    @Override // p000X.InterfaceC22167Agv
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A06);
        C9ZB c9zb = this.A05;
        c186938qrA00.A06 = c9zb;
        C2N6.A07(c9zb, "type");
        c186938qrA00.A04 = 2132022521;
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return C186938qr.A01(EnumC34131dQ.A28, AbstractC165617oR.A0D(this.A04), c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22167Agv
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return ((C208669vo) C273418w.A0D(this.A02)).A00(this.A01, interfaceC164647mX);
    }
}
