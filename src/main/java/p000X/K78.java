package p000X;

import com.facebook.dsp.core.ColorData;
import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes8.dex */
public final class K78 implements InterfaceC44605KzP {
    public static final K78 A00 = new K78();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        int i;
        int i2 = 872415231;
        switch (AbstractC22359AkK.A03(enumC41571rt)) {
            case 25:
            case 28:
            case 157:
                return AbstractC36439HSu.A0K(-1, -1727000559);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i2 = 651219927;
                return AbstractC36439HSu.A0K(-986379, i2);
            case 106:
                i2 = -3091497;
                i = 867218360;
                return AbstractC36439HSu.A0K(i2, i);
            case 183:
            case 187:
                return AbstractC36439HSu.A0K(-10131348, 1726540526);
            case 220:
                i = 218103807;
                return AbstractC36439HSu.A0K(i2, i);
            case 264:
                return AbstractC36439HSu.A0K(-1, -1307570159);
            case 279:
                return AbstractC36439HSu.A0K(-986379, i2);
            case 299:
                i2 = -854793;
                i = -669246435;
                return AbstractC36439HSu.A0K(i2, i);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int i;
        int iA03 = AbstractC22359AkK.A03(enumC40026Iyq);
        if (iA03 == 5) {
            i = 8;
        } else if (iA03 == 9) {
            i = 16;
        } else {
            if (iA03 != 25) {
                return null;
            }
            i = 12;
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
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        return null;
    }
}
