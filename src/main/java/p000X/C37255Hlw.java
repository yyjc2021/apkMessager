package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37255Hlw extends ViewOutlineProvider {
    public final /* synthetic */ float A00;

    public C37255Hlw(float f) {
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
