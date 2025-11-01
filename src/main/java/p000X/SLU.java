package p000X;

import java.util.Random;

/* loaded from: classes11.dex */
public final class SLU extends HU3 {
    public final /* synthetic */ C56629SMl A00;

    public SLU(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        float f2 = c56629SMl.A02;
        c56629SMl.A0K.setTextSize(0, f2 + (f * (c56629SMl.A01 - f2)));
    }
}
