package p000X;

/* renamed from: X.Qzp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54295Qzp implements InterfaceC133076Ni {
    public boolean A00;
    public final InterfaceC133076Ni A01;
    public final /* synthetic */ C133666Pr A02;

    public C54295Qzp(C133666Pr c133666Pr, InterfaceC133076Ni interfaceC133076Ni) {
        this.A02 = c133666Pr;
        this.A01 = interfaceC133076Ni;
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        return !this.A02.A00() && this.A01.BaO();
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() {
        this.A01.Bji();
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        C133666Pr c133666Pr = this.A02;
        if (c133666Pr.A00()) {
            return -3;
        }
        if (this.A00) {
            ((AbstractC50902Ogg) c6ki).A00 = 4;
            return -4;
        }
        int iCks = this.A01.Cks(c6ki, c6kh, i);
        if (iCks != -5) {
            long j = c133666Pr.A00;
            if (j == Long.MIN_VALUE || (iCks != -4 ? !(iCks == -3 && c133666Pr.Acf() == Long.MIN_VALUE && !c6ki.A03) : c6ki.A00 < j)) {
                return iCks;
            }
            c6ki.A01();
            ((AbstractC50902Ogg) c6ki).A00 = 4;
            this.A00 = true;
            return -4;
        }
        C132756Mc c132756Mc = c6kh.A00;
        AbstractC116205dI.A01(c132756Mc);
        int i2 = c132756Mc.A0B;
        if (i2 != 0 || c132756Mc.A0C != 0) {
            if (c133666Pr.A01 != 0) {
                i2 = 0;
            }
            int i3 = c133666Pr.A00 == Long.MIN_VALUE ? c132756Mc.A0C : 0;
            C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
            c133136NoA0N.A09 = i2;
            c133136NoA0N.A0A = i3;
            c6kh.A00 = AbstractC50863Ofy.A0O(c133136NoA0N);
        }
        return -5;
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        if (this.A02.A00()) {
            return -3;
        }
        return this.A01.DB4(j);
    }
}
