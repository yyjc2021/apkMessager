package p000X;

import android.content.Context;
import android.view.ActionProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hq1 */
/* loaded from: classes8.dex */
public final class ActionProviderVisibilityListenerC37409Hq1 extends C0U8 implements ActionProvider.VisibilityListener {
    public C0U7 A00;
    public final ActionProvider A01;
    public final /* synthetic */ MenuItemC37367Hoq A02;

    public ActionProviderVisibilityListenerC37409Hq1(Context context, ActionProvider actionProvider, MenuItemC37367Hoq menuItemC37367Hoq) {
        this.A02 = menuItemC37367Hoq;
        super.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public void onActionProviderVisibilityChanged(boolean z) {
        C0U7 c0u7 = this.A00;
        if (c0u7 != null) {
            K2O k2o = ((K2S) c0u7).A00.A0G;
            k2o.A0B = true;
            k2o.A0C(true);
        }
    }
}
