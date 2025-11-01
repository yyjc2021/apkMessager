package p000X;

import android.view.View;
import java.util.Random;

/* loaded from: classes11.dex */
public final class SLT extends HU3 {
    public final /* synthetic */ C56629SMl A00;

    public SLT(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        View view = c56629SMl.A0A;
        view.setScaleX(f);
        view.setScaleY(f);
        if (f <= c56629SMl.A00 || !c56629SMl.A0e) {
            return;
        }
        c56629SMl.A0e = false;
        c56629SMl.A0C.setVisibility(0);
        C113475Ty c113475Ty2 = c56629SMl.A0Q;
        if (c113475Ty2 == null) {
            C24750yX.A0O("whiteSpring");
            throw C0RU.createAndThrow();
        }
        c113475Ty2.A07(c56629SMl.A00);
        c56629SMl.A0d = true;
    }
}
