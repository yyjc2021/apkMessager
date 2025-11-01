package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70473Ld {
    public InterfaceC09560Li A00;
    public MobileConfigUnsafeContext A01;
    public final InterfaceC90144Im A02;
    public final MobileConfigUnsafeContext A03;
    public final MobileConfigUnsafeContext A04;
    public final C4K6 A05;

    public C70473Ld(InterfaceC90144Im interfaceC90144Im, MobileConfigUnsafeContext mobileConfigUnsafeContext, MobileConfigUnsafeContext mobileConfigUnsafeContext2, MobileConfigUnsafeContext mobileConfigUnsafeContext3) {
        this.A02 = interfaceC90144Im;
        this.A03 = mobileConfigUnsafeContext;
        this.A04 = mobileConfigUnsafeContext2;
        this.A00 = interfaceC90144Im.getOrCreateOverridesTable();
        C1B0 c1b0A01 = AbstractC98824jb.A01(mobileConfigUnsafeContext2);
        this.A05 = c1b0A01 != null ? c1b0A01.A08 : new C27751Aw();
        this.A01 = mobileConfigUnsafeContext3;
    }

    public static MobileConfigUnsafeContext A00(C70473Ld c70473Ld, long j) {
        int i = (int) ((j >>> 54) & 63);
        return i != 1 ? (i == 2 || i == 3 || i != 4) ? c70473Ld.A03 : c70473Ld.A01 : c70473Ld.A04;
    }

    public double A01(long j) {
        MobileConfigUnsafeContext mobileConfigUnsafeContextA00 = A00(this, j);
        if (mobileConfigUnsafeContextA00 == null) {
            return this.A05.AkO(j);
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        C1DO c1doA01 = C1DO.A01(c1doA02);
        c1doA01.A05 = true;
        return mobileConfigUnsafeContextA00.AkV(c1doA01, j);
    }

    public double A02(long j) {
        InterfaceC09560Li interfaceC09560Li = this.A00;
        if (interfaceC09560Li == null || !interfaceC09560Li.hasDoubleOverrideForParam(j)) {
            return A01(j);
        }
        double dAkO = this.A05.AkO(j);
        InterfaceC09560Li interfaceC09560Li2 = this.A00;
        return interfaceC09560Li2 != null ? interfaceC09560Li2.doubleOverrideForParam(j, dAkO) : dAkO;
    }

    public long A03(long j) {
        MobileConfigUnsafeContext mobileConfigUnsafeContextA00 = A00(this, j);
        if (mobileConfigUnsafeContextA00 == null) {
            return this.A05.AxN(j);
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        C1DO c1doA01 = C1DO.A01(c1doA02);
        c1doA01.A05 = true;
        return mobileConfigUnsafeContextA00.AxU(c1doA01, j);
    }

    public long A04(long j) {
        InterfaceC09560Li interfaceC09560Li = this.A00;
        if (interfaceC09560Li == null || !interfaceC09560Li.hasIntOverrideForParam(j)) {
            return A03(j);
        }
        long jAxN = this.A05.AxN(j);
        InterfaceC09560Li interfaceC09560Li2 = this.A00;
        return interfaceC09560Li2 != null ? interfaceC09560Li2.intOverrideForParam(j, jAxN) : jAxN;
    }

    public String A05(long j) {
        MobileConfigUnsafeContext mobileConfigUnsafeContextA00 = A00(this, j);
        if (mobileConfigUnsafeContextA00 == null) {
            return this.A05.BGM(j);
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        C1DO c1doA01 = C1DO.A01(c1doA02);
        c1doA01.A05 = true;
        return mobileConfigUnsafeContextA00.BGU(c1doA01, j);
    }

    public String A06(long j) {
        InterfaceC09560Li interfaceC09560Li = this.A00;
        if (interfaceC09560Li == null || !interfaceC09560Li.hasStringOverrideForParam(j)) {
            return A05(j);
        }
        String strBGM = this.A05.BGM(j);
        InterfaceC09560Li interfaceC09560Li2 = this.A00;
        return interfaceC09560Li2 != null ? interfaceC09560Li2.stringOverrideForParam(j, strBGM) : strBGM;
    }

    public boolean A07(long j) {
        MobileConfigUnsafeContext mobileConfigUnsafeContextA00 = A00(this, j);
        if (mobileConfigUnsafeContextA00 == null) {
            return this.A05.Ac2(j);
        }
        C1DO c1doA02 = AbstractC62132rj.A02();
        ((AbstractC62132rj) c1doA02).A00 = true;
        C1DO c1doA01 = C1DO.A01(c1doA02);
        c1doA01.A05 = true;
        return mobileConfigUnsafeContextA00.AcD(c1doA01, j);
    }

    public boolean A08(long j) {
        InterfaceC09560Li interfaceC09560Li = this.A00;
        if (interfaceC09560Li == null || !interfaceC09560Li.hasBoolOverrideForParam(j)) {
            return A07(j);
        }
        boolean zAc2 = this.A05.Ac2(j);
        InterfaceC09560Li interfaceC09560Li2 = this.A00;
        return interfaceC09560Li2 != null ? interfaceC09560Li2.boolOverrideForParam(j, zAc2) : zAc2;
    }
}
