package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37248Hlp extends ViewOutlineProvider {
    public float A00;

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
