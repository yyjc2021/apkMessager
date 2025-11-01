package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Mar, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47024Mar {
    public static LUY A00(Context context, InterfaceC50561OYr interfaceC50561OYr) {
        Intent intent;
        if (interfaceC50561OYr.getIntent() == null || (intent = (Intent) interfaceC50561OYr.getIntent().getParcelableExtra("extra_app_intent")) == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("extra_app_name");
        LUY luy = new LUY();
        luy.A03 = !TextUtils.isEmpty(stringExtra) ? C18O.A0f(context, stringExtra, R.string._name_removed__res_0x7f1400b8) : context.getString(R.string._name_removed__res_0x7f1400b7);
        luy.A00 = C01892.browser_open_with_app_links;
        return luy;
    }
}
