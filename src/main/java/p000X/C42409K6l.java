package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.K6l */
/* loaded from: classes8.dex */
public final class C42409K6l implements InterfaceC44605KzP {
    public static final C42409K6l A00 = new C42409K6l();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        EnumC41571rt enumC41571rt;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        float f = 0.0f;
        if (iA0E == 0 || iA0E == 1) {
            enumC41571rt = EnumC41571rt.A0E;
        } else {
            if (iA0E != 2) {
                return null;
            }
            enumC41571rt = EnumC41571rt.A0E;
            f = 1.0f;
        }
        return new C36995Hgk(enumC41571rt, f);
    }

    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        switch (AbstractC36436HSr.A0D(enumC40026Iyq, 0)) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return 0;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0a;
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
        int iA03 = AbstractC22359AkK.A03(enumC40031Iyv);
        float f = 8.0f;
        if (iA03 != 24) {
            f = 12.0f;
            if (iA03 != 39 && iA03 != 86) {
                if (iA03 != 96) {
                    return null;
                }
                f = 16.0f;
            }
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        return null;
    }
}
