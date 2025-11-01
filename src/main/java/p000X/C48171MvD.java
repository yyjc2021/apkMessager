package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.MvD */
/* loaded from: classes9.dex */
public final class C48171MvD {
    public Context A00;
    public C47030Max A01;
    public C47661Mm7 A02;
    public List A03;
    public Map A04;
    public Map A05;
    public Map A06;

    public static final Map A00(Intent intent) {
        String strA02;
        IABAdsContext iABAdsContext;
        String stringExtra = intent.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES");
        if (stringExtra == null || (strA02 = AbstractC48728NNx.A02(stringExtra)) == null) {
            IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(intent);
            strA02 = (iabCommonTraitA00 == null || !(iabCommonTraitA00 instanceof IABAdsContext) || (iABAdsContext = (IABAdsContext) iabCommonTraitA00) == null) ? null : iABAdsContext.A0O;
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("ad_id", AbstractC48728NNx.A01(intent, intent.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES"))), C18N.A17("tracking_token", strA02), C18N.A17("iab_session_id", intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID")));
        C24750yX.A0K(linkedHashMapA07, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any, kotlin.Any>");
        return C07260Aa.A02(linkedHashMapA07);
    }
}
