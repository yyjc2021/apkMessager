package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.IZd */
/* loaded from: classes8.dex */
public final class C38783IZd extends J81 {
    public boolean A00;
    public boolean A01;
    public final C113475Ty A02;

    public C38783IZd(View view) {
        C24750yX.A0G(view, 1);
        super.A00 = view;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) C271918d.A00(49282).get());
        c113475Ty.A09(C865641e.A03(40.0d, 3.0d));
        c113475Ty.A05 = true;
        c113475Ty.A03();
        c113475Ty.A02();
        c113475Ty.A0A(new C8t0(view, this, 2));
        this.A02 = c113475Ty;
        this.A00 = true;
        this.A01 = true;
    }

    public final void A02() {
        C113475Ty c113475Ty = this.A02;
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
        super.A00.setVisibility(8);
    }

    public final void A03() {
        C113475Ty c113475Ty = this.A02;
        c113475Ty.A06(1.0d);
        c113475Ty.A02();
        if (c113475Ty.A09.A00 == 1.0d) {
            super.A00.setVisibility(0);
        }
    }
}
