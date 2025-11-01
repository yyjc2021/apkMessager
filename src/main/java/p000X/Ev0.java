package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class Ev0 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C32054EyE A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C32054EyE A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 22);
        A0D();
        return this.A01;
    }

    public void A2P(AbstractC89334Eq abstractC89334Eq) {
        this.A01.A02 = abstractC89334Eq;
        this.A02.set(13);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(2);
    }

    public void A2R(C52082Sn c52082Sn) {
        this.A01.A05 = c52082Sn;
        this.A02.set(16);
    }

    public void A2S(InterfaceC30117E9d interfaceC30117E9d) {
        this.A01.A0E = interfaceC30117E9d;
        this.A02.set(15);
    }

    public void A2T(InterfaceC30118E9e interfaceC30118E9e) {
        this.A01.A0F = interfaceC30118E9e;
        this.A02.set(4);
    }

    public void A2U(EAF eaf) {
        this.A01.A0G = eaf;
        this.A02.set(17);
    }

    public void A2V(InterfaceC36398HQy interfaceC36398HQy) {
        this.A01.A0H = interfaceC36398HQy;
        this.A02.set(14);
    }

    public void A2W(C45J c45j) {
        this.A01.A0I = c45j;
        this.A02.set(1);
    }

    public void A2X(C2B8 c2b8) {
        this.A01.A0K = c2b8;
        this.A02.set(18);
    }

    public void A2Y(MigColorScheme migColorScheme) {
        this.A01.A0P = migColorScheme;
        this.A02.set(0);
    }

    public void A2Z(ImmutableList immutableList) {
        this.A01.A0S = immutableList;
        this.A02.set(19);
    }

    public void A2a(ImmutableList immutableList) {
        this.A01.A0U = immutableList;
        this.A02.set(20);
    }

    public void A2b(CharSequence charSequence) {
        this.A01.A0X = charSequence;
        this.A02.set(5);
    }

    public void A2c(String str) {
        this.A01.A0i = str;
        this.A02.set(6);
    }

    public void A2d(boolean z) {
        this.A01.A11 = z;
        this.A02.set(7);
    }

    public void A2e(boolean z) {
        this.A01.A12 = z;
        this.A02.set(8);
    }

    public void A2f(boolean z) {
        this.A01.A13 = z;
        this.A02.set(9);
    }

    public void A2g(boolean z) {
        this.A01.A17 = z;
        this.A02.set(10);
    }

    public void A2h(boolean z) {
        this.A01.A18 = z;
        this.A02.set(11);
    }

    public void A2i(boolean z) {
        this.A01.A19 = z;
        this.A02.set(12);
    }
}
