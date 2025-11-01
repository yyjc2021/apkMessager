package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Tee */
/* loaded from: classes11.dex */
public final class C58898Tee implements InterfaceC44598KzI {
    public static final C58898Tee A00 = new C58898Tee();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        C24750yX.A0G(num, 0);
        return C58897Ted.A00.ACB(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        return AbstractC22359AkK.A03(s2e) == 128 ? AbstractC56224RyX.A0V(-1) : C58897Ted.A00.AGp(s2e);
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        int iA02 = C18P.A02(num);
        if (iA02 == 18) {
            return 8;
        }
        if (iA02 == 22) {
            return 12;
        }
        if (iA02 != 26) {
            return C58897Ted.A00.AIi(num);
        }
        return 8;
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        return AbstractC56225RyY.A0g(num).AUt(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        return AbstractC56225RyY.A00(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        int iA02 = C18P.A02(num);
        if (iA02 == 36) {
            return 52.0f;
        }
        if (iA02 == 48 || iA02 == 49) {
            return 6.0f;
        }
        return C58897Ted.A00.DBZ(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        C24750yX.A0G(num, 0);
        return C58897Ted.A00.DGG(num);
    }
}
