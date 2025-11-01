package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37256Hlx extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2205$t;
    public final float A00;

    public C37256Hlx(float f, int i) {
        this.f2205$t = i;
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
