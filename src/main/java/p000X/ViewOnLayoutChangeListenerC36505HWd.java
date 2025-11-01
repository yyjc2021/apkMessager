package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;

/* renamed from: X.HWd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnLayoutChangeListenerC36505HWd implements View.OnLayoutChangeListener {

    /* renamed from: $t */
    public final int f2145$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public ViewOnLayoutChangeListenerC36505HWd(Object obj, Object obj2, int i) {
        this.f2145$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Integer num;
        switch (this.f2145$t) {
            case 0:
                View view2 = (View) this.A01;
                int height = view2.getHeight();
                InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController = (InThreadContextualSuggestionsLifeCycleController) ((DGJ) this.A00).A00;
                if (height == 0) {
                    num = C0RG.A00;
                } else {
                    inThreadContextualSuggestionsLifeCycleController.A01.DHp(view2.getHeight() + C0CS.A00(view2.getContext(), 40.0f));
                    num = C0RG.A01;
                }
                C24750yX.A0G(num, 0);
                return;
            case 1:
                if (view.getMeasuredWidth() == 0 || view.getMeasuredHeight() == 0) {
                    return;
                }
                JXD jxd = (JXD) this.A00;
                if (jxd.A05.getChildCount() == 0) {
                    return;
                }
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                int iIndexOf = jxd.A06.indexOf(jxd.A04);
                if (jxd.A06.size() < 1 || iIndexOf == -1) {
                    return;
                }
                jxd.A00(fbUserSession);
                int childCount = jxd.A05.getChildCount();
                int i9 = 0;
                while (true) {
                    ReboundHorizontalScrollView reboundHorizontalScrollView = jxd.A05;
                    if (i9 >= childCount) {
                        reboundHorizontalScrollView.A0G.A06(ReboundHorizontalScrollView.A01(reboundHorizontalScrollView, iIndexOf));
                        AbstractC36438HSt.A19(jxd.A05.getChildAt(iIndexOf));
                        jxd.A00 = iIndexOf;
                        return;
                    } else {
                        View childAt = reboundHorizontalScrollView.getChildAt(i9);
                        childAt.setAlpha(0.5f);
                        childAt.setScaleX(0.9285714f);
                        childAt.setScaleY(0.9285714f);
                        i9++;
                    }
                }
                break;
            case 2:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                View view3 = (View) this.A01;
                int i10 = i4 / 2;
                FbUserSession fbUserSession2 = montageViewerFragment.A06;
                if (fbUserSession2 != null) {
                    int iA00 = i10 - AbstractC22624Aom.A00(C18N.A0B(C1CO.A03(), 72622317816120338L));
                    fbUserSession2 = montageViewerFragment.A06;
                    if (fbUserSession2 != null) {
                        C0AH.A0H(view3, Collections.singletonList(AbstractC36435HSq.A0Z(0, iA00, i3, i10 + AbstractC22624Aom.A00(C18N.A0B(C1CO.A03(), 72622317816185875L)))));
                        return;
                    }
                }
                Preconditions.checkNotNull(fbUserSession2);
                throw C0RU.createAndThrow();
            case 3:
                ((View) this.A01).removeOnLayoutChangeListener(this);
                ((Runnable) this.A00).run();
                return;
            default:
                ((View) this.A01).getVisibility();
                return;
        }
    }
}
