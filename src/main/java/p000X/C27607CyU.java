package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;

/* renamed from: X.CyU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27607CyU {
    public Context A00;
    public View A01;
    public Window A02;
    public FbUserSession A03;
    public C41681s6 A04;
    public C1071651o A05;

    public static final void A00(View view, MontageViewerReactionsOverlayView montageViewerReactionsOverlayView, BS3 bs3, String str) {
        C24750yX.A0G(bs3, 0);
        C22620Aog c22620Aog = (C22620Aog) AbstractC272018e.A05(82488);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        UserKey userKey = bs3.A07.A0n;
        C24750yX.A0C(userKey);
        MontageMessageReactionViewModel montageMessageReactionViewModel = new MontageMessageReactionViewModel(rect, userKey, str, c22620Aog.A00(str), 1);
        if (montageViewerReactionsOverlayView != null) {
            montageViewerReactionsOverlayView.A0U(montageMessageReactionViewModel);
        }
    }

    public final LithoView A01() {
        LithoView lithoView = new LithoView(this.A04);
        lithoView.setPadding(0, lithoView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19005a), 0, 0);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoView);
        C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
        c07550BiA00.A0F = false;
        anonymousClass209A0a.A08 = c07550BiA00.A00();
        anonymousClass209A0a.A05 = this.A05;
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoView);
        lithoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        return lithoView;
    }

    public final void A02(int i) {
        View rootView;
        Window window = this.A02;
        if (window != null) {
            window.setSoftInputMode(i);
            return;
        }
        View view = this.A01;
        if (view == null || (rootView = view.getRootView()) == null) {
            return;
        }
        Object systemService = this.A00.getSystemService("window");
        WindowManager.LayoutParams layoutParams = null;
        ViewManager viewManager = systemService instanceof WindowManager ? (ViewManager) systemService : null;
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        if ((layoutParams2 instanceof WindowManager.LayoutParams) && (layoutParams = (WindowManager.LayoutParams) layoutParams2) != null) {
            layoutParams.softInputMode = i;
        }
        if (viewManager != null) {
            viewManager.updateViewLayout(rootView, layoutParams);
        }
    }
}
