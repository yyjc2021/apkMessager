package p000X;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Aro, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22796Aro extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f1013$t;
    public final Object A00;

    public C22796Aro(Object obj, int i) {
        this.f1013$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i;
        float dimensionPixelSize;
        int width;
        int height;
        switch (this.f1013$t) {
            case 0:
                i = 0;
                C18O.A1K(view, 0, outline);
                width = view.getRight() - view.getLeft();
                int bottom = view.getBottom() - view.getTop();
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                height = bottom + C0CS.A00(contextA03, 20.0f);
                dimensionPixelSize = C0CS.A00(contextA03, 20.0f);
                break;
            case 1:
                i = 0;
                C18O.A1K(view, 0, outline);
                dimensionPixelSize = AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDimensionPixelSize(2132344911);
                width = view.getWidth();
                height = view.getHeight();
                break;
            case 2:
                C24750yX.A0G(outline, 1);
                C25003Bou c25003Bou = (C25003Bou) this.A00;
                width = c25003Bou.A02;
                height = c25003Bou.A01;
                dimensionPixelSize = c25003Bou.A00;
                i = 0;
                break;
            default:
                i = 0;
                C18O.A1K(view, 0, outline);
                width = view.getWidth();
                height = view.getHeight();
                dimensionPixelSize = ((C23046Aw0) this.A00).A00;
                break;
        }
        outline.setRoundRect(i, i, width, height, dimensionPixelSize);
    }
}
