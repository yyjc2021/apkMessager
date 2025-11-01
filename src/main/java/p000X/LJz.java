package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.p049fx.thirdpartyoauth.FxMsgrThirdPartyOAuthActivity;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJz extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        C03R c03r = (C03R) obj;
        boolean zA0V = C24750yX.A0V(context, c03r);
        String str = (String) c03r.first;
        String str2 = (String) c03r.second;
        C24750yX.A0H(str, zA0V ? 1 : 0, str2);
        Intent intentA0E = C18N.A0E(context, FxMsgrThirdPartyOAuthActivity.class);
        intentA0E.putExtra("url_param", str);
        intentA0E.putExtra("browser_type_param", str2);
        return intentA0E;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("state");
            stringExtra2 = intent.getStringExtra("code");
            stringExtra3 = intent.getStringExtra("error");
        } else {
            stringExtra = null;
            stringExtra2 = null;
        }
        MZU mzu = new MZU();
        mzu.A02 = stringExtra;
        mzu.A00 = stringExtra2;
        mzu.A01 = stringExtra3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mzu;
    }
}
