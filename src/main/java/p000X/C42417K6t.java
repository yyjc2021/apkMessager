package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.K6t */
/* loaded from: classes8.dex */
public final class C42417K6t implements InterfaceC44605KzP {
    public static final C42417K6t A00 = new C42417K6t();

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
        switch (AbstractC22359AkK.A03(enumC40026Iyq)) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return 12;
            default:
                return null;
        }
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
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC40031Iyv);
        if (iA03 != 24) {
            f = 4.0f;
            if (iA03 != 39) {
                f = 12.0f;
                if (iA03 != 55) {
                    if (iA03 == 86) {
                        f = 10.0f;
                    } else if (iA03 != 96) {
                        return null;
                    }
                }
            }
        } else {
            f = 8.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        return null;
    }
}
