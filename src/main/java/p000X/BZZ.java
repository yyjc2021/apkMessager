package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZZ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25480BxI A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25480BxI A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A02 = super.A02.A0A(i);
        this.A02.set(0);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(C29T c29t) {
        this.A01.A04 = c29t;
        this.A02.set(4);
    }

    public void A2S(InterfaceC30140EAa interfaceC30140EAa) {
        this.A01.A06 = interfaceC30140EAa;
        this.A02.set(3);
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A09 = charSequence;
        this.A02.set(2);
    }
}
