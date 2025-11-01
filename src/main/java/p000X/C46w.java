package p000X;

import java.util.Map;

/* renamed from: X.46w, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C46w extends C44O {
    public static final String __redex_internal_original_name = "StatefulProducerRunnable";
    public final InterfaceC877346o A00;
    public final C4Hb A01;
    public final InterfaceC90394Jt A02;
    public final String A03;

    public C46w(InterfaceC877346o interfaceC877346o, C4Hb c4Hb, InterfaceC90394Jt interfaceC90394Jt, String str) {
        C24750yX.A0G(interfaceC877346o, 1);
        C24750yX.A0G(interfaceC90394Jt, 2);
        this.A00 = interfaceC877346o;
        this.A02 = interfaceC90394Jt;
        this.A01 = c4Hb;
        this.A03 = str;
        interfaceC90394Jt.CMi(c4Hb, str);
    }

    @Override // p000X.C44O
    public void A02() {
        InterfaceC90394Jt interfaceC90394Jt = this.A02;
        C4Hb c4Hb = this.A01;
        String str = this.A03;
        interfaceC90394Jt.Crj(c4Hb, str);
        interfaceC90394Jt.CMc(c4Hb, str);
        this.A00.BtI();
    }

    @Override // p000X.C44O
    public void A03(Exception exc) {
        InterfaceC90394Jt interfaceC90394Jt = this.A02;
        C4Hb c4Hb = this.A01;
        String str = this.A03;
        interfaceC90394Jt.Crj(c4Hb, str);
        interfaceC90394Jt.CMe(c4Hb, str, exc, null);
        this.A00.onFailure(exc);
    }

    @Override // p000X.C44O
    public void A04(Object obj) {
        InterfaceC90394Jt interfaceC90394Jt = this.A02;
        C4Hb c4Hb = this.A01;
        String str = this.A03;
        interfaceC90394Jt.CMg(c4Hb, str, interfaceC90394Jt.Crj(c4Hb, str) ? A07(obj) : null);
        this.A00.CHQ(obj, 1);
    }

    public Map A07(Object obj) {
        return null;
    }
}
