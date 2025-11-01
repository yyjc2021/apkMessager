package p000X;

import android.widget.EditText;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;

/* renamed from: X.Mxy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48250Mxy {
    public final /* synthetic */ C46193Lt3 A00;

    public C48250Mxy(C46193Lt3 c46193Lt3) {
        this.A00 = c46193Lt3;
    }

    public void A00(String str) {
        EditText editText;
        C46193Lt3 c46193Lt3 = this.A00;
        c46193Lt3.A0J = true;
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
        accountLoginSegueCredentials.A0A = str;
        accountLoginSegueCredentials.A0D = "";
        C46193Lt3.A05(c46193Lt3);
        LithoView lithoView = ((AbstractC46195Lt5) c46193Lt3).A00;
        if (lithoView != null && (editText = (EditText) lithoView.findViewWithTag("password_field_tag")) != null) {
            if (editText.getText() != null) {
                editText.getText().clear();
            }
            editText.requestFocus();
        }
        c46193Lt3.A1d();
    }
}
