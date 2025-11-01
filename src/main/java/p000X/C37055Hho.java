package p000X;

import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hho */
/* loaded from: classes8.dex */
public final class C37055Hho extends Drawable.ConstantState {
    public final /* synthetic */ C37092HiP A00;

    public C37055Hho(C37092HiP c37092HiP) {
        this.A00 = c37092HiP;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C37092HiP c37092HiP = this.A00;
        Drawable.ConstantState constantState = c37092HiP.A01.getConstantState();
        if (constantState == null) {
            throw AnonymousClass001.A0O();
        }
        Drawable drawable = c37092HiP.A02;
        Drawable drawableNewDrawable = constantState.newDrawable();
        C24750yX.A0C(drawableNewDrawable);
        int i = c37092HiP.A00;
        C24750yX.A0G(drawable, 1);
        C37092HiP c37092HiP2 = new C37092HiP();
        c37092HiP2.A01 = drawableNewDrawable;
        c37092HiP2.A02 = drawable;
        c37092HiP2.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37092HiP2;
    }
}
