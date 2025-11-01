package p000X;

import java.util.TreeSet;

/* renamed from: X.5dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116285dQ implements InterfaceC165517o7 {
    public long A00;
    public final long A01;
    public final TreeSet A02 = new TreeSet(new C50877OgE(5));

    public C116285dQ(long j) {
        this.A01 = j;
    }

    private void A00(InterfaceC165007nB interfaceC165007nB, long j) {
        AbstractC115865ce.A01("evictCache");
        while (this.A00 + j > this.A01) {
            TreeSet treeSet = this.A02;
            if (treeSet.isEmpty()) {
                break;
            } else {
                interfaceC165007nB.Cpa((C116825eJ) treeSet.first());
            }
        }
        AbstractC115865ce.A00();
    }

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
    }

    @Override // p000X.InterfaceC164547mM
    public synchronized void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        this.A02.add(c116825eJ);
        this.A00 += c116825eJ.A03;
        A00(interfaceC165007nB, 0L);
    }

    @Override // p000X.InterfaceC164547mM
    public synchronized void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        this.A02.remove(c116825eJ);
        this.A00 -= c116825eJ.A03;
    }

    @Override // p000X.InterfaceC164547mM
    public synchronized void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        C24750yX.A0G(c116825eJ2, 2);
        CVO(interfaceC165007nB, c116825eJ);
        CVN(interfaceC165007nB, c116825eJ2);
    }

    @Override // p000X.InterfaceC164547mM
    public synchronized void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        C24750yX.A0G(c116825eJ2, 2);
        C24750yX.A0G(num, 3);
        CVP(interfaceC165007nB, c116825eJ, c116825eJ2);
    }

    @Override // p000X.InterfaceC165517o7
    public synchronized void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(str, 1);
        if (j2 != -1) {
            A00(interfaceC165007nB, j2);
        }
    }
}
