package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6fz */
/* loaded from: classes4.dex */
public final class C139496fz implements InterfaceC164547mM {
    public long A00;
    public final int A01;
    public final /* synthetic */ C116265dO A02;

    public C139496fz(C116265dO c116265dO, int i) {
        this.A02 = c116265dO;
        this.A01 = i;
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(c116825eJ, 1);
        long j = c116825eJ.A04;
        long j2 = this.A01;
        if (j < j2) {
            long j3 = this.A00;
            long j4 = c116825eJ.A03;
            if (j + j4 > j2) {
                j4 = j2 - j;
            }
            this.A00 = j3 + j4;
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(c116825eJ, 1);
        if (c116825eJ.A04 == 0 && this.A02.A07 != null && AbstractC116855eM.A00(c116825eJ.A06) != null) {
            EnumEntries enumEntries = EnumC52203Pfl.A01;
            AbstractC103564sq.A02("ServiceEventCallbackImpl", "skipping log because listener is null for event type: ", C18N.A1Z());
        }
        C116325dU c116325dUA03 = this.A02.A03();
        if (c116325dUA03 != null) {
            c116325dUA03.Cp0(this, c116825eJ.A06);
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
    }
}
