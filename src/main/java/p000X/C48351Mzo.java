package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Mzo */
/* loaded from: classes9.dex */
public final class C48351Mzo {
    public Context A00;
    public InputMethodManager A01;
    public InterfaceC76673fl A02;

    public static final C48351Mzo A00(C45U c45u) {
        C48351Mzo c48351Mzo = new C48351Mzo();
        Context contextA03 = ECH.A03();
        c48351Mzo.A00 = contextA03;
        c48351Mzo.A01 = (InputMethodManager) C28231Dh.A01(contextA03, 131209);
        c48351Mzo.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48351Mzo;
    }

    public void A01(Activity activity, View view) {
        if (view == null && (view = activity.getCurrentFocus()) == null) {
            return;
        }
        if (view.hasFocus()) {
            view.clearFocus();
        }
        view.requestFocus();
        this.A01.showSoftInput(view, 0);
    }
}
