package p000X;

import android.view.KeyEvent;
import android.view.View;
import android.widget.PopupWindow;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AwH */
/* loaded from: classes6.dex */
public final class C23059AwH extends PopupWindow {
    public int A00;
    public View.OnLayoutChangeListener A01;
    public View A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    public final void A00() {
        if (isShowing()) {
            super.dismiss();
            View view = this.A02;
            if (view == null) {
                throw C18N.A0j();
            }
            view.getRootView().removeOnLayoutChangeListener(this.A01);
            this.A02 = null;
            this.A00 = 0;
            View contentView = getContentView();
            C24750yX.A0K(contentView, "null cannot be cast to non-null type com.facebook.rendercore.RenderTreeHostView");
            ((AbstractC36581HZq) contentView).D40(null);
            this.A05 = null;
            this.A03 = null;
            this.A04 = null;
        }
    }

    public final void A01(View view, int i, int i2) {
        if (isShowing()) {
            return;
        }
        this.A02 = view;
        this.A00 = view.getResources().getConfiguration().orientation;
        View view2 = this.A02;
        if (view2 == null) {
            throw C18N.A0j();
        }
        view2.getRootView().removeOnLayoutChangeListener(this.A01);
        view2.getRootView().addOnLayoutChangeListener(this.A01);
        super.showAtLocation(view, 0, i, i2);
    }

    @Override // android.widget.PopupWindow
    @Deprecated(level = EnumC12680ac.A02, message = "Use hide() instead", replaceWith = @ReplaceWith(expression = "hide()", imports = {}))
    public void dismiss() {
        Function0 function0 = getContentView().getKeyDispatcherState().isTracking(new KeyEvent(0, 4)) ? this.A03 : this.A05;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.widget.PopupWindow
    @Deprecated(level = EnumC12680ac.A02, message = "Use show() instead", replaceWith = @ReplaceWith(expression = "show()", imports = {}))
    public void showAsDropDown(View view) {
    }

    @Override // android.widget.PopupWindow
    @Deprecated(level = EnumC12680ac.A02, message = "Use show() instead", replaceWith = @ReplaceWith(expression = "show()", imports = {}))
    public void showAtLocation(View view, int i, int i2, int i3) {
    }

    @Override // android.widget.PopupWindow
    @Deprecated(level = EnumC12680ac.A02, message = "Use show() instead", replaceWith = @ReplaceWith(expression = "show()", imports = {}))
    public void showAsDropDown(View view, int i, int i2, int i3) {
    }

    @Override // android.widget.PopupWindow
    @Deprecated(level = EnumC12680ac.A02, message = "Use show() instead", replaceWith = @ReplaceWith(expression = "show()", imports = {}))
    public void showAsDropDown(View view, int i, int i2) {
    }
}
