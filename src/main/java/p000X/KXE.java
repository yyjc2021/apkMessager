package p000X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KXE implements Runnable {
    public static final String __redex_internal_original_name = "AnimationsUtilKt$pipImmediate$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ Function0 A02;

    public KXE(View view, View view2, Function0 function0) {
        this.A01 = view;
        this.A00 = view2;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A01;
        view.setPivotX(AbstractC36435HSq.A04(view));
        view.setPivotY(AbstractC36435HSq.A05(view));
        View view2 = this.A00;
        view.setX(AbstractC36435HSq.A04(view2) - view.getPivotX());
        view.setY(AbstractC36435HSq.A05(view2) - view.getPivotY());
        view.setScaleX(0.55f);
        view.setScaleY(0.55f);
        this.A02.invoke();
    }
}
