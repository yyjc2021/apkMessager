package p000X;

import android.view.View;
import android.widget.PopupWindow;

/* renamed from: X.NbX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnFocusChangeListenerC48820NbX implements View.OnFocusChangeListener {
    public final /* synthetic */ PopupWindow A00;
    public final /* synthetic */ C40879JWh A01;

    public ViewOnFocusChangeListenerC48820NbX(PopupWindow popupWindow, C40879JWh c40879JWh) {
        this.A00 = popupWindow;
        this.A01 = c40879JWh;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        PopupWindow popupWindow = this.A00;
        if (popupWindow != null) {
            if (z) {
                this.A01.A00(view, popupWindow);
            } else {
                popupWindow.dismiss();
            }
        }
    }
}
