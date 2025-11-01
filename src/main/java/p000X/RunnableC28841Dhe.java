package p000X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.Dhe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28841Dhe implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksComponentsMsgSurveyNotificationRenderUnit$renderComponent$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ C1GB A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ HTZ A03;

    public RunnableC28841Dhe(FrameLayout frameLayout, C1GB c1gb, C118825ig c118825ig, HTZ htz) {
        this.A00 = frameLayout;
        this.A03 = htz;
        this.A01 = c1gb;
        this.A02 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00;
        frameLayout.removeAllViews();
        HTZ htz = this.A03;
        C1GB c1gb = this.A01;
        C118825ig c118825ig = this.A02;
        Context context = c118825ig.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        AbstractC22364AkP.A11(ComponentTree.A01(c1gb, AbstractC22352AkD.A0L(context)), lithoViewA0N, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        frameLayout.addView(lithoViewA0N);
        C44301x5 c44301x5 = new C44301x5();
        c1gb.measureMightNotCacheInternalNode(AbstractC22352AkD.A0L(context), AbstractC22355AkG.A00(frameLayout.getWidth()), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
        int i = c44301x5.A00;
        if (i <= 0 || htz.getInt(31, 0) == i) {
            return;
        }
        HYL.A04(c118825ig).A0F(new CHb(i), htz.A04);
    }
}
