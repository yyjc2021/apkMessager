package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwC */
/* loaded from: classes9.dex */
public final class C48217MwC {
    public final C45169LUl A00(Intent intent, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb) {
        C46119Lqo c46119Lqo;
        C48007Mry c48007Mry;
        IABAdsContext iABAdsContext;
        C45169LUl c45169LUl = new C45169LUl();
        c45169LUl.A02 = interfaceC50561OYr;
        c45169LUl.A03 = interfaceC50550OYb;
        c45169LUl.A00 = intent;
        IabCommonTrait iabCommonTrait = (IabCommonTrait) intent.getParcelableExtra("EXTRA_IAB_CONTEXT");
        String str = null;
        if (iabCommonTrait != null && (iabCommonTrait instanceof IABAdsContext) && (iABAdsContext = (IABAdsContext) iabCommonTrait) != null) {
            str = iABAdsContext.A0K;
        }
        String stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
        Bundle bundleA0G = C18N.A0G();
        if (str != null) {
            bundleA0G.putString("ad_id", str);
        }
        if (stringExtra != null) {
            bundleA0G.putString("iab_session_id", stringExtra);
            bundleA0G.putString(AnonymousClass000.A00(26), stringExtra);
        }
        bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, "JS_BRIDGE");
        bundleA0G.putString("entry_point", C24750yX.A04("AD"));
        NG3 ng3 = NG3.A07;
        if (ng3 != null && (c48007Mry = ng3.A00) != null) {
            bundleA0G.putLong("expiry_time", c48007Mry.A00);
            bundleA0G.putString("token_source", AbstractC47019Mam.A00(c48007Mry.A01));
        }
        c45169LUl.A01 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NG3 ng32 = NG3.A07;
        String strValueOf = String.valueOf((ng32 == null || (c46119Lqo = ng32.A02) == null) ? null : c46119Lqo.A01);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        FragmentActivity activity = interfaceC50561OYr.getActivity();
        if (activity == null) {
            throw C18N.A0j();
        }
        C48852Nc9 c48852Nc9 = new C48852Nc9(c45169LUl, 1);
        Bundle bundle = c45169LUl.A01;
        C18P.A1J(fbUserSessionA02, strValueOf);
        C24750yX.A0G(bundle, 6);
        C46888MUu c46888MUu = new C46888MUu();
        c46888MUu.A04 = activity;
        c46888MUu.A02 = c48852Nc9;
        c46888MUu.A00 = intent;
        c46888MUu.A01 = bundle;
        c46888MUu.A03 = C18O.A0M().A08(c48852Nc9, activity, new C069708t());
        c46888MUu.A05 = fbUserSessionA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45169LUl.A04 = c46888MUu;
        C45169LUl.A00 = c45169LUl;
        return c45169LUl;
    }
}
