package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.K6d */
/* loaded from: classes8.dex */
public final class C42401K6d implements InterfaceC44605KzP {
    public static final C42401K6d A00 = new C42401K6d();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int iA03 = AbstractC22359AkK.A03(enumC40026Iyq);
        int i = 44;
        if (iA03 != 6) {
            i = 24;
            if (iA03 != 7 && iA03 != 8) {
                return null;
            }
        }
        return Integer.valueOf(i);
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0R;
    }

    @Override // p000X.InterfaceC44605KzP
    public IF3 D7B(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DAy(EnumC40027Iyr enumC40027Iyr) {
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC40027Iyr);
        if (iA03 == 22) {
            f = 40.0f;
        } else if (iA03 == 24) {
            f = 32.0f;
        } else {
            if (iA03 != 26) {
                return null;
            }
            f = 24.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        if (AbstractC22359AkK.A03(enumC40031Iyv) == 103) {
            return Float.valueOf(8.0f);
        }
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        EnumC40076Izq enumC40076Izq;
        Integer num;
        C49932Hw c49932HwA0L;
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC39850Ivv);
        if (iA03 == 8 || iA03 == 9) {
            enumC40076Izq = EnumC40076Izq.A07;
            num = C0RG.A01;
            c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
            f = 15.0f;
        } else if (iA03 == 10) {
            enumC40076Izq = EnumC40076Izq.A07;
            num = C0RG.A00;
            c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
            f = 13.0f;
        } else {
            if (iA03 != 18) {
                return null;
            }
            enumC40076Izq = EnumC40076Izq.A07;
            num = C0RG.A00;
            c49932HwA0L = AbstractC36439HSu.A0L(18.5f);
            f = 16.0f;
        }
        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
    }
}
