package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hly, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37257Hly extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2206$t;
    public final int A00;

    public C37257Hly(int i, int i2) {
        this.f2206$t = i2;
        this.A00 = i;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
