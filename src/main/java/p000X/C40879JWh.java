package p000X;

import android.view.View;
import android.widget.EditText;
import android.widget.PopupWindow;

/* renamed from: X.JWh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40879JWh {
    public final JLM A03 = new JLM(this);
    public final C52082Sn A02 = new C52082Sn();
    public final C0M4 A01 = C271918d.A00(115308);
    public final C0M4 A00 = C271818c.A00(65574);

    public void A00(View view, PopupWindow popupWindow) {
        if ((view instanceof EditText) && popupWindow.getContentView() != null) {
            view.setImportantForAutofill(2);
        }
        popupWindow.setWidth(view.getWidth());
        view.postDelayed(new KWN(view, popupWindow, this), 750L);
    }
}
