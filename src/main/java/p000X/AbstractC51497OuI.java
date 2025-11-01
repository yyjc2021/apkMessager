package p000X;

import java.util.List;

/* renamed from: X.OuI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51497OuI extends AbstractC51498OuJ implements InterfaceC55899Rs1 {
    public long A00;
    public InterfaceC55899Rs1 A01;

    @Override // p000X.AbstractC51498OuJ
    public void A01() {
        super.A01();
        this.A01 = null;
    }

    @Override // p000X.InterfaceC55899Rs1
    public List AhT(long j) {
        InterfaceC55899Rs1 interfaceC55899Rs1 = this.A01;
        AbstractC116205dI.A01(interfaceC55899Rs1);
        return interfaceC55899Rs1.AhT(j - this.A00);
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        InterfaceC55899Rs1 interfaceC55899Rs1 = this.A01;
        AbstractC116205dI.A01(interfaceC55899Rs1);
        return interfaceC55899Rs1.Amy(i) + this.A00;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        InterfaceC55899Rs1 interfaceC55899Rs1 = this.A01;
        AbstractC116205dI.A01(interfaceC55899Rs1);
        return interfaceC55899Rs1.Amz();
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        InterfaceC55899Rs1 interfaceC55899Rs1 = this.A01;
        AbstractC116205dI.A01(interfaceC55899Rs1);
        return interfaceC55899Rs1.B1x(j - this.A00);
    }
}
