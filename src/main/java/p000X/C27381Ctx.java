package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* renamed from: X.Ctx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27381Ctx {
    public int A00;
    public Activity A01;
    public Context A02;
    public Bitmap A03;
    public RectF A04;
    public RectF A05;
    public ViewGroup.LayoutParams A06;
    public ViewGroup A07;
    public ViewGroup A08;
    public FrameLayout A09;
    public ImageView A0A;
    public EnumC56719STc A0B;
    public C36667HbG A0C;
    public C118825ig A0D;
    public C36590Ha1 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    public static final void A00(C27381Ctx c27381Ctx) {
        FrameLayout frameLayout = c27381Ctx.A09;
        if (frameLayout.getWindowToken() != null) {
            c27381Ctx.A0H = true;
            return;
        }
        if (c27381Ctx.A0H) {
            return;
        }
        try {
            ((ViewManager) AbstractC22360AkL.A0o(c27381Ctx.A02)).addView(frameLayout, new WindowManager.LayoutParams(-1, -1, 99, 8, -3));
            c27381Ctx.A0H = true;
        } catch (WindowManager.BadTokenException e) {
            AbstractC36971HgL.A03("FullScreenCoordinator", e);
        }
    }
}
