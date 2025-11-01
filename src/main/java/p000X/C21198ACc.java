package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ACc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21198ACc implements InterfaceC22167Agv {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C9ZB A04;
    public final C4H5 A05;
    public final InterfaceC90084Ig A06;
    public final Context A07;
    public final InterfaceC22127AgD A08;
    public final boolean A09;

    public C21198ACc(Context context, ThreadKey threadKey, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig, boolean z) {
        C18Q.A0J(1, context, threadKey, c4h5, interfaceC90084Ig);
        this.A07 = context;
        this.A03 = threadKey;
        this.A05 = c4h5;
        this.A06 = interfaceC90084Ig;
        this.A09 = z;
        this.A02 = AbstractC165607oQ.A0M();
        this.A00 = C273518x.A00(69071);
        this.A01 = C273318u.A00(67407);
        this.A04 = C9ZB.A0C;
        this.A08 = new AIA(this, 2);
    }

    @Override // p000X.InterfaceC22167Agv
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        A0R a0r = (A0R) C273418w.A0D(this.A01);
        ThreadKey threadKey = this.A03;
        Long lA0j = AbstractC165617oR.A0j(threadKey);
        C2M9 c2m9 = threadKey.A06;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0r.A00), "messaging_ai_agent_interactions");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "view_name", 8);
            C62112rg.A07(c62112rgA0A, "action_type", 7);
            c62112rgA0A.A7f("selected_item", "user_message");
            AbstractC93734aB.A1K(c2m9 != null ? A0R.A00(c2m9) : null, c62112rgA0A);
            AbstractC165617oR.A13(c62112rgA0A, lA0j != null ? lA0j.toString() : null);
        }
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A08);
        C9ZB c9zb = this.A04;
        c186938qrA00.A06 = c9zb;
        C2N6.A07(c9zb, "type");
        c186938qrA00.A04 = 2132026533;
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return C186938qr.A01(EnumC34131dQ.A3u, AbstractC165617oR.A0D(this.A02), c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22167Agv
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return ((C141886kM) C273418w.A0D(this.A00)).A01(this.A07, C1BN.A02(), this.A03, interfaceC164647mX, this.A09);
    }
}
