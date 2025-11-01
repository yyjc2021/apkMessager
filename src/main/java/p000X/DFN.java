package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DFN implements View.OnLayoutChangeListener {

    /* renamed from: $t */
    public final int f1192$t;
    public final Object A00;

    public DFN(Object obj, int i) {
        this.f1192$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Resources resources;
        Configuration configuration;
        int i9;
        switch (this.f1192$t) {
            case 0:
                C23059AwH c23059AwH = (C23059AwH) this.A00;
                View view2 = c23059AwH.A02;
                if (view2 != null && (resources = view2.getResources()) != null && (configuration = resources.getConfiguration()) != null && (i9 = configuration.orientation) != c23059AwH.A00) {
                    c23059AwH.A00 = i9;
                    Function0 function0 = c23059AwH.A04;
                    if (function0 != null) {
                        function0.invoke();
                        break;
                    }
                }
                break;
            case 1:
                C27263Crb c27263Crb = (C27263Crb) this.A00;
                WeakReference weakReference = c27263Crb.A02;
                ViewGroup viewGroup = weakReference != null ? (ViewGroup) weakReference.get() : null;
                if (view.getMeasuredHeight() != c27263Crb.A01 && viewGroup != null) {
                    TransitionManager.beginDelayedTransition(viewGroup, new ChangeBounds());
                    c27263Crb.A01 = view.getMeasuredHeight();
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), view.getMeasuredHeight() + c27263Crb.A00);
                    viewGroup.invalidate();
                    viewGroup.requestLayout();
                    break;
                }
                break;
            case 2:
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                c25693C4o.A0H = Integer.valueOf(i4 - i2);
                C25693C4o.A04(c25693C4o);
                break;
            case 3:
                B55.A07((B55) this.A00);
                break;
            default:
                int i10 = i4 - i2;
                if (i8 - i6 == 0 && i10 > 0) {
                    ((C25145BrC) this.A00).A0C.CGZ();
                    break;
                }
                break;
        }
    }
}
