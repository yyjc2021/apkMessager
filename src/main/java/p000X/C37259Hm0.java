package p000X;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hm0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37259Hm0 extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2208$t;
    public final float A00;
    public final Object A01;

    public C37259Hm0(Object obj, float f, int i) {
        this.f2208$t = i;
        this.A01 = obj;
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i = this.f2208$t;
        boolean zA0U = C24750yX.A0U(view, outline);
        if (i == 0) {
            outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getWidth(), view.getHeight(), ((C41681s6) this.A01).A0E.A01(this.A00));
            return;
        }
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getMeasuredWidth(), view.getMeasuredHeight(), this.A00);
        Drawable background = view.getBackground();
        if (background != null) {
            HTZ htz = (HTZ) this.A01;
            background.getOutline(outline);
            outline.setAlpha(htz.Ap7(65, 1.0f));
        }
    }
}
