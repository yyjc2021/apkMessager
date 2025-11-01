package p000X;

import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzi */
/* loaded from: classes10.dex */
public final class C54288Qzi implements InterfaceC165217nY, InterfaceC164417m8 {
    public int A00;
    public long A01;
    public C132756Mc A02;
    public InterfaceC55596RlJ A03;
    public C6OB A04;
    public InterfaceC55897Rrz A05;
    public C6N1 A06;
    public C6M2 A07;
    public InterfaceC55610RlX A08;
    public C133166Nr A09;
    public ArrayList A0A;
    public boolean A0B;
    public boolean A0C;
    public byte[] A0D;

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        if (this.A0B) {
            return false;
        }
        C133166Nr c133166Nr = this.A09;
        if (c133166Nr.A00 != null || c133166Nr.A01 != null) {
            return false;
        }
        InterfaceC56106Rw6 interfaceC56106Rw6AJw = this.A03.AJw();
        InterfaceC55897Rrz interfaceC55897Rrz = this.A05;
        if (interfaceC55897Rrz != null) {
            interfaceC56106Rw6AJw.A7p(interfaceC55897Rrz);
        }
        C6OB c6ob = this.A04;
        R0C r0c = new R0C();
        C6O1.A03.getAndIncrement();
        r0c.A00 = c6ob;
        r0c.A01 = new C133246Nz(interfaceC56106Rw6AJw);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i = ((C132986Mz) this.A08).A00;
        if (i == -1) {
            i = 3;
        }
        c133166Nr.A01(this, r0c, i);
        C6N1 c6n1 = this.A06;
        c6n1.A09(new C6O1(c6ob), new C6O3(this.A02, null, 1, -1, 0, C6N1.A00(c6n1, 0L), C6N1.A00(c6n1, this.A01)));
        return true;
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        return j;
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A0B ? Long.MIN_VALUE : 0L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        return this.A0B ? Long.MIN_VALUE : 0L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return (this.A0B || this.A09.A00 != null) ? Long.MIN_VALUE : 0L;
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A07;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A09.A00 != null;
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() {
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
        R0C r0c = (R0C) interfaceC163397kO;
        this.A06.A03(null, AbstractC50864Ofz.A0Z(r0c.A00, r0c.A01), null, 1, -1, 0, 0L, this.A01);
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) {
        R0C r0c = (R0C) interfaceC163397kO;
        C133246Nz c133246Nz = r0c.A01;
        this.A00 = (int) c133246Nz.A00;
        byte[] bArr = r0c.A02;
        AbstractC116205dI.A01(bArr);
        this.A0D = bArr;
        this.A0B = true;
        this.A06.A04(this.A02, AbstractC50864Ofz.A0Z(r0c.A00, c133246Nz), null, 1, -1, 0, 0L, this.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    @Override // p000X.InterfaceC164417m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) {
        boolean z;
        C133176Ns c133176Ns;
        R0C r0c = (R0C) interfaceC163397kO;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0c.A00, r0c.A01);
        C132756Mc c132756Mc = this.A02;
        long j3 = this.A01;
        C6O3 c6o3 = new C6O3(c132756Mc, null, 1, -1, 0, 0L, Util.A0C(j3));
        InterfaceC55610RlX interfaceC55610RlX = this.A08;
        long jBAx = interfaceC55610RlX.BAx(new QJS(c6o1A0Z, c6o3, iOException, i));
        if (jBAx == -9223372036854775807L) {
            z = true;
        } else {
            int i2 = ((C132986Mz) interfaceC55610RlX).A00;
            if (i2 == -1) {
                i2 = 3;
            }
            z = false;
            if (i >= i2) {
            }
        }
        if (this.A0C && z) {
            AbstractC116545dq.A06("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.A0B = true;
            c133176Ns = C133166Nr.A03;
        } else {
            c133176Ns = jBAx != -9223372036854775807L ? new C133176Ns(0, jBAx) : C133166Nr.A04;
        }
        int i3 = c133176Ns.A00;
        boolean z2 = true;
        if (i3 != 0 && i3 != 1) {
            z2 = false;
        }
        this.A06.A01(c132756Mc, c6o1A0Z, iOException, null, 1, -1, 0, 0L, j3, !z2);
        return c133176Ns;
    }

    @Override // p000X.InterfaceC164417m8
    public /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        interfaceC56111RwB.CM0(this);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        return -9223372036854775807L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
    }

    @Override // p000X.InterfaceC165217nY
    public long Cuf(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A0A;
            if (i >= arrayList.size()) {
                return j;
            }
            C54296Qzq c54296Qzq = (C54296Qzq) arrayList.get(i);
            if (c54296Qzq.A00 == 2) {
                c54296Qzq.A00 = 1;
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        for (int i = 0; i < interfaceC132646LrArr.length; i++) {
            InterfaceC133076Ni interfaceC133076Ni = interfaceC133076NiArr[i];
            if (interfaceC133076Ni != null && (interfaceC132646LrArr[i] == null || !zArr[i])) {
                this.A0A.remove(interfaceC133076Ni);
                interfaceC133076NiArr[i] = null;
            }
            if (interfaceC133076NiArr[i] == null && interfaceC132646LrArr[i] != null) {
                C54296Qzq c54296Qzq = new C54296Qzq(this);
                this.A0A.add(c54296Qzq);
                interfaceC133076NiArr[i] = c54296Qzq;
                zArr2[i] = true;
            }
        }
        return j;
    }
}
