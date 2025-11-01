package p000X;

import android.content.res.Resources;
import com.facebook.mobileconfig.factory.MobileConfigValueSource;

/* renamed from: X.45N, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C45N implements InterfaceC76713fp {
    public final InterfaceC09560Li A00;
    public final C4K6 A01;

    public C45N(InterfaceC09560Li interfaceC09560Li, C4K6 c4k6) {
        this.A00 = interfaceC09560Li;
        this.A01 = c4k6;
    }

    public abstract double A04(long j, double d, boolean z);

    public abstract long A05(long j, long j2, boolean z);

    public abstract C1B8 A06(long j);

    public abstract String A07(long j, String str, boolean z);

    public abstract boolean A08(long j, boolean z, boolean z2);

    public synchronized void A5Y(C4EA c4ea) {
        C1JJ.A00(null).A00(c4ea, this);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac4(long j) {
        return AcD(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac5(long j, boolean z) {
        return AcE(C1DO.A09, j, z);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac6(C28471Ev c28471Ev) {
        return AcD(C1DO.A09, c28471Ev.A00);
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
        return AcE(c1do, j, this.A01.Ac2(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcE(C1DO c1do, long j, boolean z) {
        InterfaceC09560Li interfaceC09560Li;
        if (C1B4.A0B && (interfaceC09560Li = this.A00) != null && interfaceC09560Li.hasBoolOverrideForParam(j)) {
            if (c1do.A06) {
                c1do.A03(MobileConfigValueSource.OVERRIDE);
            }
            return interfaceC09560Li.boolOverrideForParam(j, z);
        }
        if (c1do.A06) {
            C1B8 c1b8A06 = A06(j);
            c1do.A04 = c1b8A06;
            MobileConfigValueSource mobileConfigValueSource = c1b8A06.A00;
            if (mobileConfigValueSource != MobileConfigValueSource.SERVER && mobileConfigValueSource != MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL) {
                return z;
            }
        }
        return A08(j, z, ((AbstractC62132rj) c1do).A00);
    }

    @Override // p000X.InterfaceC76713fp
    public int Agy() {
        return 0;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkJ(long j) {
        return AkV(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkK(long j, double d) {
        return AkU(C1DO.A09, d, j);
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
        InterfaceC09560Li interfaceC09560Li;
        if (C1B4.A0B && (interfaceC09560Li = this.A00) != null && interfaceC09560Li.hasDoubleOverrideForParam(j)) {
            if (c1do.A06) {
                c1do.A03(MobileConfigValueSource.OVERRIDE);
            }
            return interfaceC09560Li.doubleOverrideForParam(j, d);
        }
        if (c1do.A06) {
            C1B8 c1b8A06 = A06(j);
            c1do.A04 = c1b8A06;
            MobileConfigValueSource mobileConfigValueSource = c1b8A06.A00;
            if (mobileConfigValueSource != MobileConfigValueSource.SERVER && mobileConfigValueSource != MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL) {
                return d;
            }
        }
        return A04(j, d, ((AbstractC62132rj) c1do).A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkV(C1DO c1do, long j) {
        return AkU(c1do, this.A01.AkO(j), j);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkW(C28471Ev c28471Ev, C1DO c1do, double d) {
        return AkU(c1do, d, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxI(long j) {
        return AxU(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxJ(long j, long j2) {
        return AxT(C1DO.A09, j, j2);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxK(C28471Ev c28471Ev) {
        return AxU(C1DO.A09, c28471Ev.A00);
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
        InterfaceC09560Li interfaceC09560Li;
        if (C1B4.A0B && (interfaceC09560Li = this.A00) != null && interfaceC09560Li.hasIntOverrideForParam(j)) {
            if (c1do.A06) {
                c1do.A03(MobileConfigValueSource.OVERRIDE);
            }
            return interfaceC09560Li.intOverrideForParam(j, j2);
        }
        if (c1do.A06) {
            C1B8 c1b8A06 = A06(j);
            c1do.A04 = c1b8A06;
            MobileConfigValueSource mobileConfigValueSource = c1b8A06.A00;
            if (mobileConfigValueSource != MobileConfigValueSource.SERVER && mobileConfigValueSource != MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL) {
                return j2;
            }
        }
        return A05(j, j2, ((AbstractC62132rj) c1do).A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxU(C1DO c1do, long j) {
        return AxT(c1do, j, this.A01.AxN(j));
    }

    @Override // p000X.InterfaceC76713fp
    public String Axl() {
        return "";
    }

    @Override // p000X.InterfaceC76713fp
    public InterfaceC90144Im Axm() {
        return null;
    }

    @Override // p000X.InterfaceC76713fp
    public String BAH() {
        return null;
    }

    @Override // p000X.InterfaceC76713fp
    public String BAK() {
        return null;
    }

    @Override // p000X.InterfaceC76713fp
    public long BAR() {
        return 0L;
    }

    @Override // p000X.InterfaceC76713fp
    public String BBt() {
        return null;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGD(long j) {
        return BGU(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGE(long j, String str) {
        return BGV(C1DO.A09, str, j);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGF(C28471Ev c28471Ev) {
        return BGU(C1DO.A09, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGG(C28471Ev c28471Ev, String str) {
        return BGE(c28471Ev.A00, str);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGK(Resources resources, int i, long j) {
        String strBGV = BGV(C1DO.A09, null, j);
        return strBGV == null ? resources.getString(i) : strBGV;
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGT(C28471Ev c28471Ev, C1DO c1do) {
        return BGU(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGU(C1DO c1do, long j) {
        return BGV(c1do, this.A01.BGM(j), j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r1 != com.facebook.mobileconfig.factory.MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL) goto L22;
     */
    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String BGV(C1DO c1do, String str, long j) {
        InterfaceC09560Li interfaceC09560Li;
        if (!C1B4.A0B || (interfaceC09560Li = this.A00) == null || !interfaceC09560Li.hasStringOverrideForParam(j)) {
            if (c1do.A06) {
                C1B8 c1b8A06 = A06(j);
                c1do.A04 = c1b8A06;
                MobileConfigValueSource mobileConfigValueSource = c1b8A06.A00;
                if (mobileConfigValueSource != MobileConfigValueSource.SERVER) {
                }
            }
            return A07(j, str, ((AbstractC62132rj) c1do).A00);
        }
        if (c1do.A06) {
            c1do.A03(MobileConfigValueSource.OVERRIDE);
        }
        String strStringOverrideForParam = interfaceC09560Li.stringOverrideForParam(j, str);
        if (!C18M.A00(893).equals(strStringOverrideForParam)) {
            return strStringOverrideForParam;
        }
        return str;
    }

    @Override // p000X.InterfaceC76713fp
    public int BKw() {
        return 0;
    }
}
