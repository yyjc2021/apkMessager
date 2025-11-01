package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hm2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37261Hm2 extends ViewOutlineProvider {
    public final int A00;
    public final int A01;

    public C37261Hm2(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public static void A00(AbstractC88894Cm abstractC88894Cm, int i, int i2, int i3) {
        abstractC88894Cm.A0m(i3);
        abstractC88894Cm.A2G(AnonymousClass001.A1N(i));
        abstractC88894Cm.A1T(i == 0 ? ViewOutlineProvider.BOUNDS : new C37261Hm2(i, i2));
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(Math.min(view.getHeight(), view.getWidth()) / 2.0f, this.A01 + (this.A00 / 2.0f)) + 0.5f);
    }
}
