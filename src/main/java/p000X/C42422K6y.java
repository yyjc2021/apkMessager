package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.K6y */
/* loaded from: classes8.dex */
public final class C42422K6y implements InterfaceC44605KzP {
    public static final C42422K6y A00 = new C42422K6y();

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
        int i = 16;
        if (iA03 != 6) {
            i = 28;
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
            f = 100.0f;
        } else {
            if (iA03 != 24) {
                return null;
            }
            f = 60.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        EnumC40076Izq enumC40076Izq;
        Integer num;
        C49932Hw c49932HwA0L;
        EnumC40076Izq enumC40076Izq2;
        Integer num2;
        switch (AbstractC22359AkK.A03(enumC39850Ivv)) {
            case 0:
            case 8:
                enumC40076Izq = EnumC40076Izq.A03;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(28.0f);
                break;
            case 1:
                enumC40076Izq = EnumC40076Izq.A03;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(28.0f);
                break;
            case 2:
            case 4:
            case 6:
            case 9:
                enumC40076Izq2 = EnumC40076Izq.A03;
                num2 = C0RG.A01;
                return AbstractC36439HSu.A0M(AbstractC36439HSu.A0L(24.0f), num2, enumC40076Izq2, 24.0f);
            case 3:
                enumC40076Izq2 = EnumC40076Izq.A03;
                num2 = C0RG.A0N;
                return AbstractC36439HSu.A0M(AbstractC36439HSu.A0L(24.0f), num2, enumC40076Izq2, 24.0f);
            case 5:
            case 7:
            case 10:
            default:
                return null;
            case 11:
                enumC40076Izq = EnumC40076Izq.A03;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(32.0f);
                break;
        }
        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, 28.0f);
    }
}
