package p000X;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlt */
/* loaded from: classes8.dex */
public final class C37252Hlt extends ViewOutlineProvider {
    public final /* synthetic */ C867441w A00;

    public C37252Hlt(C867441w c867441w) {
        this.A00 = c867441w;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        if (Build.VERSION.SDK_INT < 30) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
            return;
        }
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.arcTo(new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(view), AbstractC36435HSq.A05(view)), 260.0f, 220.0f);
        int width = view.getWidth() / 10;
        pathA0W.arcTo(AbstractC36435HSq.A0b(-width, 0.0f, view.getWidth() - width, AbstractC36435HSq.A05(view)), 120.0f, 150.0f);
        pathA0W.close();
        outline.setPath(pathA0W);
    }
}
