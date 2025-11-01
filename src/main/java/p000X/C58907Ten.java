package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Ten */
/* loaded from: classes11.dex */
public final class C58907Ten implements InterfaceC44598KzI {
    public static final C58907Ten A00 = new C58907Ten();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        int iA02 = C18P.A02(num);
        return (iA02 == 11 || iA02 == 12) ? new C36995Hgk(S2E.A0i, 1.0f) : C58904Tek.A00.ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        int iA03 = AbstractC22359AkK.A03(s2e);
        return iA03 != 77 ? iA03 != 183 ? C58904Tek.A00.AGp(s2e) : AbstractC36439HSu.A0K(-1, -14931149) : AbstractC36439HSu.A0K(-14931149, -920329);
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
        return AbstractC56225RyY.A0g(num).DBZ(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        return AbstractC56225RyY.A0g(num).DGG(num);
    }
}
