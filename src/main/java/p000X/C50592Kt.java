package p000X;

import java.util.Map;

/* renamed from: X.2Kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50592Kt implements InterfaceC90394Jt, AnonymousClass446 {
    public final InterfaceC90394Jt A00;
    public final InterfaceC876145y A01;
    public final AnonymousClass446 A02;
    public final InterfaceC90054Ia A03;

    public C50592Kt(AnonymousClass446 anonymousClass446, InterfaceC90054Ia interfaceC90054Ia) {
        this.A01 = interfaceC90054Ia;
        this.A00 = anonymousClass446;
        this.A03 = interfaceC90054Ia;
        this.A02 = anonymousClass446;
    }

    @Override // p000X.InterfaceC90394Jt
    public void CMa(C4Hb c4Hb) {
        this.A01.CMZ(((C46J) c4Hb).A09, "NetworkFetchProducer", "intermediate_result");
        this.A00.CMa(c4Hb);
    }

    @Override // p000X.InterfaceC90394Jt
    public void CMc(C4Hb c4Hb, String str) {
        C24750yX.A0G(c4Hb, 0);
        this.A01.CMb(((C46J) c4Hb).A09, str, null);
        this.A00.CMc(c4Hb, str);
    }

    @Override // p000X.InterfaceC90394Jt
    public void CMe(C4Hb c4Hb, String str, Throwable th, Map map) {
        C24750yX.A0G(c4Hb, 0);
        this.A01.CMd(((C46J) c4Hb).A09, str, th, map);
        this.A00.CMe(c4Hb, str, th, map);
    }

    @Override // p000X.InterfaceC90394Jt
    public void CMg(C4Hb c4Hb, String str, Map map) {
        C24750yX.A0G(c4Hb, 0);
        this.A01.CMf(((C46J) c4Hb).A09, str, map);
        this.A00.CMg(c4Hb, str, map);
    }

    @Override // p000X.InterfaceC90394Jt
    public void CMi(C4Hb c4Hb, String str) {
        C24750yX.A0G(c4Hb, 0);
        this.A01.CMh(((C46J) c4Hb).A09, str);
        this.A00.CMi(c4Hb, str);
    }

    @Override // p000X.AnonymousClass446
    public void CPY(C4Hb c4Hb) {
        this.A03.CPX(((C46J) c4Hb).A09);
        this.A02.CPY(c4Hb);
    }

    @Override // p000X.AnonymousClass446
    public void CPk(C4Hb c4Hb, Throwable th) {
        C46J c46j = (C46J) c4Hb;
        this.A03.CPj(c46j.A07, c46j.A09, th, c4Hb.BaC());
        this.A02.CPk(c4Hb, th);
    }

    @Override // p000X.AnonymousClass446
    public void CPr(C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        this.A03.CPq(c46j.A07, c46j.A08, c46j.A09, c4Hb.BaC());
        this.A02.CPr(c4Hb);
    }

    @Override // p000X.AnonymousClass446
    public void CPt(C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        this.A03.CPs(c46j.A07, c46j.A09, c4Hb.BaC());
        this.A02.CPt(c4Hb);
    }

    @Override // p000X.InterfaceC90394Jt
    public void Cbu(C4Hb c4Hb, String str, boolean z) {
        C24750yX.A0G(c4Hb, 0);
        this.A01.Cbt(((C46J) c4Hb).A09, str, z);
        this.A00.Cbu(c4Hb, str, z);
    }

    @Override // p000X.InterfaceC90394Jt
    public boolean Crj(C4Hb c4Hb, String str) {
        C24750yX.A0G(c4Hb, 0);
        Boolean boolValueOf = Boolean.valueOf(this.A01.Cri(((C46J) c4Hb).A09));
        if (!C24750yX.areEqual(boolValueOf, true)) {
            boolValueOf = Boolean.valueOf(this.A00.Crj(c4Hb, str));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
