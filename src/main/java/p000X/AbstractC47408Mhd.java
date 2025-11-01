package p000X;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebookpay.expresscheckout.models.AuthScreenStyle;

/* renamed from: X.Mhd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47408Mhd {
    public static void A00(Bundle bundle, Toolbar toolbar, String str, boolean z) {
        int i;
        TextView textViewA0D = ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b0821);
        if (textViewA0D == null) {
            toolbar.A0S(str);
            return;
        }
        AuthScreenStyle authScreenStyle = (AuthScreenStyle) bundle.getParcelable("AUTH_SCREEN_STYLE");
        if (authScreenStyle == null || (i = authScreenStyle.A00) == 0) {
            i = 2132022613;
            if (z) {
                i = 2132026867;
            }
        } else if (i == -1) {
            textViewA0D.setText("");
            return;
        }
        textViewA0D.setText(i);
    }
}
