package p000X;

/* renamed from: X.Qzq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54296Qzq implements InterfaceC133076Ni {
    public int A00;
    public boolean A01;
    public final /* synthetic */ C54288Qzi A02;

    public C54296Qzq(C54288Qzi c54288Qzi) {
        this.A02 = c54288Qzi;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        C54288Qzi c54288Qzi = this.A02;
        C6N1 c6n1 = c54288Qzi.A06;
        C132756Mc c132756Mc = c54288Qzi.A02;
        c6n1.A05(c132756Mc, null, AbstractC116985ea.A00(c132756Mc.A0b), 0, 0L);
        this.A01 = true;
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        return this.A02.A0B;
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() {
        C54288Qzi c54288Qzi = this.A02;
        if (c54288Qzi.A0C) {
            return;
        }
        c54288Qzi.A09.Bji();
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        A00();
        C54288Qzi c54288Qzi = this.A02;
        boolean z = c54288Qzi.A0B;
        if (z && c54288Qzi.A0D == null) {
            this.A00 = 2;
        }
        int i2 = this.A00;
        if (i2 == 2) {
            ((AbstractC50902Ogg) c6ki).A00 |= 4;
        } else {
            if ((i & 2) != 0 || i2 == 0) {
                c6kh.A00 = c54288Qzi.A02;
                this.A00 = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            AbstractC116205dI.A01(c54288Qzi.A0D);
            ((AbstractC50902Ogg) c6ki).A00 |= 1;
            c6ki.A00 = 0L;
            if ((i & 4) == 0) {
                c6ki.A03(c54288Qzi.A00);
                c6ki.A01.put(c54288Qzi.A0D, 0, c54288Qzi.A00);
            }
            if ((i & 1) == 0) {
                this.A00 = 2;
                return -4;
            }
        }
        return -4;
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        A00();
        if (j <= 0 || this.A00 == 2) {
            return 0;
        }
        this.A00 = 2;
        return 1;
    }
}
