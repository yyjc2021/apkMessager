package p000X;

import com.facebook.dsp.core.ColorData;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Tef */
/* loaded from: classes11.dex */
public final class C58899Tef implements InterfaceC44598KzI {
    public static final C58899Tef A00 = new C58899Tef();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        int iA02 = C18P.A02(num);
        return (iA02 == 11 || iA02 == 12) ? new C36995Hgk(S2E.A0i, 1.0f) : C58904Tek.A00.ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        int i = -10787992;
        int i2 = -7498343;
        switch (AbstractC22359AkK.A03(s2e)) {
            case 8:
                return AbstractC36439HSu.A0K(-526861, -16117740);
            case 23:
                return AbstractC36439HSu.A0K(-16117740, -526086);
            case 24:
                return AbstractC36439HSu.A0K(-7498343, -9669254);
            case 77:
                return AbstractC36439HSu.A0K(-14931149, -920329);
            case 99:
                i = -1441736;
                i2 = -307103;
                break;
            case 116:
            case 177:
            case 231:
            case 239:
                return AbstractC36439HSu.A0K(-15264234, -328966);
            case 123:
                i = -436207617;
                i2 = -452984832;
                break;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                i = -12954268;
                i2 = -14565277;
                break;
            case 156:
                i = -4998723;
                i2 = -12695731;
                break;
            case 171:
            case 172:
                break;
            case 179:
                i = -921877;
                i2 = -14408154;
                break;
            case 183:
                return AbstractC36439HSu.A0K(-1, -14931149);
            default:
                return C58904Tek.A00.AGp(s2e);
        }
        return AbstractC36439HSu.A0K(i, i2);
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        return AbstractC56225RyY.A0g(num).AIi(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E == 0 || iA0E == 2) {
            return false;
        }
        return C58904Tek.A00.AUt(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        return AbstractC56225RyY.A00(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        int iA02 = C18P.A02(num);
        if (iA02 == 38) {
            return 0.0f;
        }
        if (iA02 != 59) {
            return C58904Tek.A00.DBZ(num);
        }
        return 4.0f;
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        EnumC36999Hgo enumC36999Hgo;
        Integer num2;
        C36996Hgl c36996HglA0W;
        float f;
        float f2;
        float f3;
        float f4 = 1.0001f;
        switch (C18P.A02(num)) {
            case 0:
                enumC36999Hgo = EnumC36999Hgo.A0A;
                num2 = C0RG.A00;
                f4 = 1.430143f;
                c36996HglA0W = AbstractC56224RyX.A0W(f4);
                f = 14.0f;
                f2 = 0.25f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 1:
            case 8:
                enumC36999Hgo = EnumC36999Hgo.A0B;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(f4);
                f = 14.0f;
                f2 = 0.25f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 2:
            case 4:
            case 7:
            default:
                return C58904Tek.A00.DGG(num);
            case 3:
                enumC36999Hgo = EnumC36999Hgo.A0A;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.27f);
                f = 22.0f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 5:
                enumC36999Hgo = EnumC36999Hgo.A0A;
                num2 = C0RG.A01;
                f3 = 1.5f;
                c36996HglA0W = AbstractC56224RyX.A0W(f3);
                f = 16.0f;
                f2 = 0.2f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 6:
                enumC36999Hgo = EnumC36999Hgo.A0A;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.33f);
                f = 12.0f;
                f2 = 0.2f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 9:
                enumC36999Hgo = EnumC36999Hgo.A0A;
                num2 = C0RG.A00;
                f3 = 1.50015f;
                c36996HglA0W = AbstractC56224RyX.A0W(f3);
                f = 16.0f;
                f2 = 0.2f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
        }
    }
}
