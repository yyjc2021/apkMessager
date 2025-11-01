package p000X;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlz */
/* loaded from: classes8.dex */
public final class C37258Hlz extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2207$t;
    public final Object A00;

    public C37258Hlz(Object obj, int i) {
        this.f2207$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int width;
        int height;
        float fA04;
        int i;
        HTZ htz;
        float fAp7;
        switch (this.f2207$t) {
            case 0:
                boolean zA0U = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                fA04 = ((IPH) this.A00).A00;
                i = zA0U;
                outline.setRoundRect(i, i, width, height, fA04);
                return;
            case 1:
                boolean zA0U2 = C24750yX.A0U(view, outline);
                fA04 = AbstractC36435HSq.A04(view) * 0.0189f;
                float f = ((C40282J8c) this.A00).A00;
                if (f > 0.0f) {
                    fA04 /= f;
                }
                width = view.getWidth();
                height = view.getHeight();
                i = zA0U2;
                outline.setRoundRect(i, i, width, height, fA04);
                return;
            case 2:
                throw new NullPointerException("chipDrawable");
            case 3:
                C24750yX.A0I(view, outline);
                Drawable background = view.getBackground();
                if (background != null) {
                    htz = (HTZ) this.A00;
                    background.getOutline(outline);
                    fAp7 = htz.Ap7(65, 1.0f);
                    outline.setAlpha(fAp7);
                    return;
                }
                return;
            default:
                boolean zA0U3 = C24750yX.A0U(view, outline);
                Drawable background2 = view.getBackground();
                if (background2 != null) {
                    background2.getOutline(outline);
                    htz = (HTZ) this.A00;
                    fAp7 = htz.Ap7(65, 1.0f);
                    outline.setAlpha(fAp7);
                    return;
                }
                outline.setRect(zA0U3 ? 1 : 0, zA0U3 ? 1 : 0, view.getWidth(), view.getHeight());
                fAp7 = 0.0f;
                outline.setAlpha(fAp7);
                return;
        }
    }
}
