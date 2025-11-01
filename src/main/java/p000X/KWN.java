package p000X;

import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* loaded from: classes8.dex */
public final class KWN implements Runnable {
    public static final String __redex_internal_original_name = "PymbUiHelper$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ PopupWindow A01;
    public final /* synthetic */ C40879JWh A02;

    public KWN(View view, PopupWindow popupWindow, C40879JWh c40879JWh) {
        this.A02 = c40879JWh;
        this.A01 = popupWindow;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A01.showAsDropDown(this.A00);
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
