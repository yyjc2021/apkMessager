package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Teh */
/* loaded from: classes11.dex */
public final class C58901Teh implements InterfaceC44598KzI {
    public static final C58901Teh A00 = new C58901Teh();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        return AbstractC56225RyY.A0h(num).ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        C24750yX.A0G(s2e, 0);
        return C58911Ter.A00.AGp(s2e);
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        if (C18P.A02(num) == 27) {
            return 8;
        }
        return S28.A00.AIi(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        return AbstractC56225RyY.A0h(num).AUt(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        if (C18P.A02(num) == 13) {
            return 256.0f;
        }
        return S28.A00.DAz(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        if (C18P.A02(num) == 47) {
            return 40.0f;
        }
        return S28.A00.DBZ(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        EnumC36999Hgo enumC36999Hgo;
        Integer num2;
        C36996Hgl c36996HglA0W;
        float f;
        float f2;
        switch (C18P.A02(num)) {
            case 0:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.19f);
                f = 14.0f;
                f2 = 0.09f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 1:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.19f);
                f = 14.0f;
                f2 = 0.09f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 2:
            case 3:
            case 4:
            case 8:
            default:
                return S28.A00.DGG(num);
            case 5:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0C;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 16.0f;
                f2 = 0.43f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 6:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 12.0f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 7:
            case 12:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 12.0f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 9:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 14.0f;
                f2 = 0.3f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 10:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 14.0f;
                f2 = 0.3f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 11:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 12.0f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 13:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 10.0f;
                f2 = 0.44f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
        }
    }
}
