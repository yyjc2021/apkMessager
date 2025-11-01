package p000X;

import android.view.View;
import java.util.Random;

/* loaded from: classes11.dex */
public final class SLV extends HU3 {
    public final /* synthetic */ C56629SMl A00;

    public SLV(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        float f = fA01 != 0.0f ? 1.0f + (fA01 * this.A00.A03) : 1.0f;
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        View view = c56629SMl.A09;
        view.setScaleX(f);
        view.setScaleY(f);
    }
}
