package p000X;

import com.facebook.dsp.core.ColorData;
import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes8.dex */
public final class K6F implements InterfaceC44605KzP {
    public static final K6F A00 = new K6F();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
                return new C36995Hgk(EnumC41571rt.A0E, 0.0f);
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return null;
            case 10:
                return new C36995Hgk(EnumC41571rt.A0E, 1.0f);
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        int iA0D = AbstractC36436HSr.A0D(enumC41571rt, 0);
        if (iA0D == 283 || iA0D == 284) {
            return new ColorData(0, 0);
        }
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int i;
        switch (AbstractC22359AkK.A03(enumC40026Iyq)) {
            case 3:
            case 10:
            case 11:
                return 24;
            case 6:
            case 13:
            case 14:
            case 31:
            case 47:
                return 12;
            case 7:
                i = 10;
                break;
            case 8:
            case 32:
                return 8;
            case 9:
            case 12:
            case 26:
                return 16;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 4;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i);
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0R;
    }

    @Override // p000X.InterfaceC44605KzP
    public IF3 D7B(Integer num) {
        EnumC41571rt enumC41571rt;
        switch (C18P.A02(num)) {
            case 0:
            case 1:
            case 2:
                enumC41571rt = EnumC41571rt.A0M;
                break;
            case 3:
                enumC41571rt = EnumC41571rt.A0p;
                break;
            case 4:
                enumC41571rt = EnumC41571rt.A19;
                break;
            case 5:
            case 6:
            default:
                return null;
            case 7:
                enumC41571rt = EnumC41571rt.A2R;
                break;
        }
        return new IF3(enumC41571rt, enumC41571rt, 12.0f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DAy(EnumC40027Iyr enumC40027Iyr) {
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC40027Iyr);
        if (iA03 == 22) {
            f = 48.0f;
        } else {
            if (iA03 != 24) {
                return null;
            }
            f = 40.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC40031Iyv);
        if (iA03 == 100) {
            f = 14.0f;
        } else {
            if (iA03 != 101) {
                return null;
            }
            f = 12.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        EnumC40076Izq enumC40076Izq;
        Integer num;
        C49932Hw c49932HwA0L;
        float f;
        switch (AbstractC22359AkK.A03(enumC39850Ivv)) {
            case 0:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(24.0f);
                f = 17.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 1:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(24.0f);
                f = 18.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 2:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 16.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 3:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 16.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
                return null;
            case 8:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 17.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 9:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 15.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 11:
                EnumC40076Izq enumC40076Izq2 = EnumC40076Izq.A07;
                return AbstractC36439HSu.A0M(AbstractC36439HSu.A0L(36.0f), C0RG.A0N, enumC40076Izq2, 36.0f);
            case 12:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(36.0f);
                f = 28.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 13:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(26.0f);
                f = 20.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 20:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(21.0f);
                f = 16.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 21:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(18.0f);
                f = 14.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
        }
    }
}
