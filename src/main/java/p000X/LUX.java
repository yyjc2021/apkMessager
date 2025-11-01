package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes9.dex */
public final class LUX extends NLh {
    public LUX() {
        super("ACTION_INSTALL_APP");
    }

    public static LUX A00(Context context, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb) {
        Intent intent;
        if (interfaceC50561OYr == null || interfaceC50561OYr.getIntent() == null || (intent = (Intent) interfaceC50561OYr.getIntent().getParcelableExtra("extra_install_intent")) == null || !interfaceC50550OYb.BYL()) {
            return null;
        }
        String stringExtra = intent.getStringExtra("extra_app_name");
        LUX lux = new LUX();
        lux.A00 = C01892.browser_install_app;
        lux.A03 = !TextUtils.isEmpty(stringExtra) ? C18O.A0f(context, stringExtra, R.string._name_removed__res_0x7f1400b5) : context.getString(R.string._name_removed__res_0x7f1400b4);
        return lux;
    }
}
