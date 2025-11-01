package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.p049fx.fetchwebauthdata.FxMsgrFetchWebAuthDataActivity;

/* loaded from: classes9.dex */
public final class LJy extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        String str = (String) obj;
        C24750yX.A0I(context, str);
        Intent intentA0E = C18N.A0E(context, FxMsgrFetchWebAuthDataActivity.class);
        intentA0E.putExtra("url_param", str);
        return intentA0E;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        String stringExtra;
        if (intent == null || i != -1 || (stringExtra = intent.getStringExtra("key_uri")) == null) {
            return null;
        }
        return C0C4.A04(stringExtra);
    }
}
