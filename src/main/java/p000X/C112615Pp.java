package p000X;

import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.5Pp */
/* loaded from: classes4.dex */
public final class C112615Pp implements InterfaceC78153k7, InterfaceC127355zJ, C4BQ {
    public final C1071651o A00 = new C1071651o(C0RG.A00);
    public final /* synthetic */ C51612Qg A01;

    public C112615Pp(C51612Qg c51612Qg) {
        this.A01 = c51612Qg;
        InterfaceC78153k7 interfaceC78153k7 = c51612Qg.A0E;
        if (interfaceC78153k7 != null) {
            interfaceC78153k7.A6H(this);
        }
    }

    @Override // p000X.InterfaceC78153k7
    public synchronized void A6H(C4BQ c4bq) {
        this.A00.A6H(c4bq);
    }

    @Override // p000X.InterfaceC127355zJ
    public LifecycleOwner Aw5() {
        InterfaceC127355zJ interfaceC127355zJ;
        InterfaceC78153k7 interfaceC78153k7 = this.A01.A0E;
        if (!(interfaceC78153k7 instanceof InterfaceC127355zJ) || (interfaceC127355zJ = (InterfaceC127355zJ) interfaceC78153k7) == null) {
            return null;
        }
        return interfaceC127355zJ.Aw5();
    }

    @Override // p000X.InterfaceC78153k7
    public Integer BOI() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC78153k7
    public void Bki(Integer num) {
        C24750yX.A0G(num, 0);
        AbstractC42311tU.A00();
        this.A00.Bki(num);
        if (num == C0RG.A0C) {
            C51612Qg c51612Qg = this.A01;
            InterfaceC78153k7 interfaceC78153k7 = c51612Qg.A0E;
            if (interfaceC78153k7 != null) {
                interfaceC78153k7.Cos(this);
            }
            c51612Qg.A01 = null;
            c51612Qg.A07 = false;
        }
    }

    @Override // p000X.C4BQ
    public void CG4(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        Bki(iIntValue != 0 ? iIntValue != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00);
    }

    @Override // p000X.InterfaceC78153k7
    public synchronized void Cos(C4BQ c4bq) {
        this.A00.Cos(c4bq);
    }
}
