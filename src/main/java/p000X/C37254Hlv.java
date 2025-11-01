package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37254Hlv extends ViewOutlineProvider {
    public final /* synthetic */ int A00;

    public C37254Hlv(int i) {
        this.A00 = i;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), AbstractC81593qX.A02(this.A00 != 0 ? r1 : 8.0f));
    }
}
