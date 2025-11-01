package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;

/* renamed from: X.KTg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42980KTg implements Runnable {
    public static final String __redex_internal_original_name = "BaseTransientBottomBar$3";
    public final /* synthetic */ AbstractC41920Jrl A00;

    public RunnableC42980KTg(AbstractC41920Jrl abstractC41920Jrl) {
        this.A00 = abstractC41920Jrl;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        AbstractC41920Jrl abstractC41920Jrl = this.A00;
        AbstractC37304Hmt abstractC37304Hmt = abstractC41920Jrl.A0C;
        if (abstractC37304Hmt == null || (context = abstractC41920Jrl.A06) == null) {
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        AbstractC37304Hmt abstractC37304Hmt2 = abstractC41920Jrl.A0C;
        abstractC37304Hmt2.getLocationOnScreen(iArrA1Z);
        int height = (i - (iArrA1Z[1] + abstractC37304Hmt2.getHeight())) + ((int) abstractC37304Hmt.getTranslationY());
        if (height < abstractC41920Jrl.A02) {
            ViewGroup.LayoutParams layoutParams = abstractC37304Hmt.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w("BaseTransientBottomBar", "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += abstractC41920Jrl.A02 - height;
            abstractC37304Hmt.requestLayout();
        }
    }
}
