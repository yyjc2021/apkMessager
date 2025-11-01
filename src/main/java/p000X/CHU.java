package p000X;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bloks.components.bkavatareditorverticalsplitpane.CustomBehavior;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CHU extends AbstractC22836AsU {
    public static final void A05(Context context, CoordinatorLayout coordinatorLayout) {
        View chq = new CHQ(context);
        C26088CRg c26088CRg = new C26088CRg();
        c26088CRg.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        chq.setTag(c26088CRg);
        coordinatorLayout.addView(chq);
        CustomBehavior customBehavior = new CustomBehavior();
        C43461va c43461va = new C43461va(-1, -1);
        c43461va.A01(customBehavior);
        chq.setLayoutParams(c43461va);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(context);
        CHQ chq = new CHQ(context);
        coordinatorLayout.addView(chq);
        chq.setLayoutParams(new C43461va(-2, -2));
        A05(context, coordinatorLayout);
        return coordinatorLayout;
    }
}
