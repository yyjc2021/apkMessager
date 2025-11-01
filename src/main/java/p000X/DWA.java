package p000X;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DWA implements InterfaceC76003eL {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ InThreadContextualSuggestionsLifeCycleController A01;

    @NeverInline
    public DWA(Activity activity, InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController) {
        this.A01 = inThreadContextualSuggestionsLifeCycleController;
        this.A00 = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC76003eL
    public void C98(View view) {
        InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController = this.A01;
        LithoView lithoView = (LithoView) view;
        inThreadContextualSuggestionsLifeCycleController.A00 = lithoView;
        lithoView.setVisibility(0);
        inThreadContextualSuggestionsLifeCycleController.A00.requestLayout();
        C27360CtO c27360CtO = (C27360CtO) inThreadContextualSuggestionsLifeCycleController.A07.get();
        LithoView lithoView2 = inThreadContextualSuggestionsLifeCycleController.A00;
        Activity activity = this.A00;
        C26775CjM c26775CjM = inThreadContextualSuggestionsLifeCycleController.A08;
        C24750yX.A0G(lithoView2, 0);
        C18P.A1I(activity, c26775CjM);
        c27360CtO.A02 = lithoView2;
        c27360CtO.A03 = c26775CjM;
        c27360CtO.A01 = AbstractC22361AkM.A0B(activity);
        C23117AxT c23117AxT = (C23117AxT) new ViewModelProvider((ViewModelStoreOwner) activity, (C27970DGs) C273418w.A0D(c27360CtO.A06)).get(C23117AxT.class);
        c27360CtO.A04 = c23117AxT;
        if (c23117AxT == null) {
            C24750yX.A0O("contextualSuggestionViewModel");
            throw C0RU.createAndThrow();
        }
        c23117AxT.A01.observe((LifecycleOwner) activity, c27360CtO.A05);
    }
}
