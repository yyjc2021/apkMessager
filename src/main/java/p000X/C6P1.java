package p000X;

/* renamed from: X.6P1 */
/* loaded from: classes4.dex */
public final class C6P1 implements InterfaceC133076Ni, InterfaceC55518Rjj {
    public final int A00;
    public final /* synthetic */ C133126Nn A01;

    public C6P1(C133126Nn c133126Nn, int i) {
        this.A01 = c133126Nn;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        C133126Nn c133126Nn = this.A01;
        return (c133126Nn.A0C || C133126Nn.A06(c133126Nn) || !c133126Nn.A0H[this.A00].A0G(c133126Nn.A0B)) ? false : true;
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() throws C155117Mh {
        C133126Nn c133126Nn = this.A01;
        C133216Nw c133216Nw = c133126Nn.A0H[this.A00];
        if (c133216Nw.A0B != null) {
            c133216Nw.A08();
        }
        C133126Nn.A03(c133126Nn);
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        C133126Nn c133126Nn = this.A01;
        int i2 = this.A00;
        if (c133126Nn.A0C || C133126Nn.A06(c133126Nn)) {
            return -3;
        }
        C133126Nn.A04(c133126Nn, i2);
        int iA05 = c133126Nn.A0H[i2].A05(c6ki, c6kh, i, c133126Nn.A0B);
        if (iA05 == -3) {
            C133126Nn.A05(c133126Nn, i2);
        }
        return iA05;
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        C133126Nn c133126Nn = this.A01;
        int i = this.A00;
        if (c133126Nn.A0C || C133126Nn.A06(c133126Nn)) {
            return 0;
        }
        C133126Nn.A04(c133126Nn, i);
        C133216Nw c133216Nw = c133126Nn.A0H[i];
        int iA04 = c133216Nw.A04(j, c133126Nn.A0B);
        c133216Nw.A0D(iA04);
        if (iA04 == 0) {
            C133126Nn.A05(c133126Nn, i);
        }
        return iA04;
    }
}
