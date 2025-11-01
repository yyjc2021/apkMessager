package p000X;

import android.content.res.Resources;
import java.util.List;
import java.util.Map;

/* renamed from: X.1DU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1DU implements InterfaceC76713fp {
    public final InterfaceC76713fp A00;
    public final C4M5 A01;

    public C1DU(InterfaceC76713fp interfaceC76713fp, C4M5 c4m5) {
        this.A01 = c4m5;
        this.A00 = interfaceC76713fp;
    }

    private void A00(C1DO c1do, long j) {
        int iIntValue = this.A01.Aej().intValue();
        C24M c24m = c1do.A03;
        if (iIntValue != 0) {
            if (c24m != null) {
                C1DO.A01(c1do).A02 = j;
            }
        } else if (c24m != null) {
            C1DO.A01(c1do).A00 = j;
        }
    }

    @Override // p000X.InterfaceC88924Cq
    public void A5Y(C4EA c4ea) {
        this.A00.A5Y(c4ea);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac4(long j) {
        return this.A00.Ac4(this.A01.DFq(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac5(long j, boolean z) {
        return this.A00.Ac5(this.A01.DFq(j), z);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac6(C28471Ev c28471Ev) {
        return Ac4(c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac9(C28471Ev c28471Ev) {
        return Ac5(c28471Ev.A00, false);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean AcC(C28471Ev c28471Ev, C1DO c1do) {
        return AcD(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcD(C1DO c1do, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AcD(c1do, jDFq);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcE(C1DO c1do, long j, boolean z) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AcE(c1do, jDFq, z);
    }

    @Override // p000X.InterfaceC76713fp
    public int Agy() {
        return this.A00.Agy();
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkJ(long j) {
        return this.A00.AkJ(this.A01.DFq(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkK(long j, double d) {
        return this.A00.AkK(this.A01.DFq(j), d);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkN(C28471Ev c28471Ev) {
        return AkK(c28471Ev.A00, 0.0d);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkT(C28471Ev c28471Ev, C1DO c1do) {
        return AkV(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkU(C1DO c1do, double d, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AkU(c1do, d, jDFq);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkV(C1DO c1do, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AkV(c1do, jDFq);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkW(C28471Ev c28471Ev, C1DO c1do, double d) {
        return AkU(c1do, d, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public Map Ala() {
        return this.A00.Ala();
    }

    @Override // p000X.InterfaceC76713fp
    public String AxB(long j) {
        return this.A00.AxB(this.A01.DFq(j));
    }

    @Override // p000X.InterfaceC76713fp
    public int AxE(long j) {
        return this.A00.AxE(this.A01.DFq(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxI(long j) {
        return this.A00.AxI(this.A01.DFq(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxJ(long j, long j2) {
        return this.A00.AxJ(this.A01.DFq(j), j2);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxK(C28471Ev c28471Ev) {
        return AxI(c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxL(C28471Ev c28471Ev, long j) {
        return AxJ(c28471Ev.A00, j);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxS(C28471Ev c28471Ev, C1DO c1do) {
        return AxU(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxT(C1DO c1do, long j, long j2) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AxT(c1do, jDFq, j2);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxU(C1DO c1do, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.AxU(c1do, jDFq);
    }

    @Override // p000X.InterfaceC76713fp
    public String Axl() {
        return this.A00.Axl();
    }

    @Override // p000X.InterfaceC76713fp
    public InterfaceC90144Im Axm() {
        return this.A00.Axm();
    }

    @Override // p000X.InterfaceC76713fp
    public String BAH() {
        return this.A00.BAH();
    }

    @Override // p000X.InterfaceC76713fp
    public String BAK() {
        return this.A00.BAK();
    }

    @Override // p000X.InterfaceC76713fp
    public long BAR() {
        return this.A00.BAR();
    }

    @Override // p000X.InterfaceC76713fp
    public String BBt() {
        return this.A00.BBt();
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGD(long j) {
        return this.A00.BGD(this.A01.DFq(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGE(long j, String str) {
        return this.A00.BGE(this.A01.DFq(j), str);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGF(C28471Ev c28471Ev) {
        return BGD(c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGG(C28471Ev c28471Ev, String str) {
        return BGE(c28471Ev.A00, str);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGK(Resources resources, int i, long j) {
        return this.A00.BGK(resources, i, this.A01.DFq(j));
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGT(C28471Ev c28471Ev, C1DO c1do) {
        return BGU(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGU(C1DO c1do, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.BGU(c1do, jDFq);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGV(C1DO c1do, String str, long j) {
        long jDFq = this.A01.DFq(j);
        A00(c1do, jDFq);
        return this.A00.BGV(c1do, str, jDFq);
    }

    @Override // p000X.InterfaceC76713fp
    public int BKw() {
        int i = 0;
        int i2 = 0;
        for (C1DU c1du = this; c1du != null; c1du = (C1DU) c1du.A00) {
            i |= (c1du.A01.Aej().intValue() != 0 ? 2 : 1) << i2;
            i2 += 3;
            if (!(c1du.A00 instanceof C1DU)) {
                break;
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC76713fp
    public List BLu() {
        return this.A00.BLu();
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean BV7(long j) {
        return this.A00.BV7(j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public void Bfl(long j) {
        this.A00.Bfl(this.A01.DFq(j));
    }
}
