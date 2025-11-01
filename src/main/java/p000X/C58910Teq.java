package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Teq */
/* loaded from: classes11.dex */
public final class C58910Teq implements InterfaceC44598KzI {
    public static final C58910Teq A00 = new C58910Teq();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        return AbstractC56225RyY.A0f(num).ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        return AbstractC56225RyY.A0f(s2e).AGp(s2e);
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        return AbstractC56225RyY.A0f(num).AIi(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        return AbstractC56225RyY.A0f(num).AUt(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        return AbstractC56225RyY.A00(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        return AbstractC56225RyY.A0f(num).DBZ(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        if (C18P.A02(num) != 3) {
            return C58900Teg.A00.DGG(num);
        }
        EnumC36999Hgo enumC36999Hgo = EnumC36999Hgo.A08;
        return new C2I2(AbstractC56224RyX.A0W(1.0001f), C0RG.A0C, enumC36999Hgo, 24.0f, 0.9f);
    }
}
