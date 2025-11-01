package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Tep */
/* loaded from: classes11.dex */
public final class C58909Tep implements InterfaceC44598KzI {
    public static final C58909Tep A00 = new C58909Tep();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        return AbstractC56225RyY.A0f(num).ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        int i;
        int i2;
        int iA03 = AbstractC22359AkK.A03(s2e);
        if (iA03 == 36) {
            i = -1;
            i2 = -15392473;
        } else if (iA03 == 147) {
            i = 16777215;
            i2 = 16777215;
        } else {
            if (iA03 != 195) {
                return C58900Teg.A00.AGp(s2e);
            }
            i = -1;
            i2 = -14931149;
        }
        return AbstractC36439HSu.A0K(i, i2);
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
        return AbstractC56225RyY.A0f(num).DGG(num);
    }
}
