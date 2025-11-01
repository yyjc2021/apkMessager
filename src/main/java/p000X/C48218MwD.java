package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwD */
/* loaded from: classes9.dex */
public final class C48218MwD {
    public final C49121Ngz A00(Intent intent, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb) {
        C48008Mrz c48008Mrz;
        IABAdsContext iABAdsContext;
        C49121Ngz c49121Ngz = new C49121Ngz();
        c49121Ngz.A02 = interfaceC50561OYr;
        c49121Ngz.A03 = interfaceC50550OYb;
        c49121Ngz.A00 = intent;
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        c49121Ngz.A06 = c273418wA0b;
        c49121Ngz.A07 = C273518x.A00(131737);
        c49121Ngz.A09 = C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36324333718820344L);
        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c49121Ngz.A06), 36324763215353734L);
        C49121Ngz.A0A = c49121Ngz;
        IabCommonTrait iabCommonTrait = (IabCommonTrait) AbstractC27652CzN.A00(intent, IabCommonTrait.class, "EXTRA_IAB_CONTEXT");
        String str = (iabCommonTrait == null || !(iabCommonTrait instanceof IABAdsContext) || (iABAdsContext = (IABAdsContext) iabCommonTrait) == null) ? null : iABAdsContext.A0K;
        String stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
        String stringExtra2 = intent.getStringExtra("BWP_MEDIA_ID");
        Bundle bundleA0G = C18N.A0G();
        if (str != null) {
            bundleA0G.putString("ad_id", str);
        }
        if (stringExtra != null) {
            bundleA0G.putString("iab_session_id", stringExtra);
        }
        if (stringExtra2 != null) {
            bundleA0G.putString("media_id", stringExtra2);
        }
        C48706NLt c48706NLt = C48706NLt.A08;
        if (c48706NLt != null && (c48008Mrz = c48706NLt.A00) != null) {
            bundleA0G.putLong("expiry_time", c48008Mrz.A00);
            bundleA0G.putString("token_source", AbstractC47021Mao.A00(c48008Mrz.A01));
        }
        bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, "JS_BRIDGE");
        C48706NLt c48706NLt2 = C48706NLt.A08;
        if (c48706NLt2 != null) {
            bundleA0G.putBoolean("is_organic", c48706NLt2.A06);
            bundleA0G.putString("entry_point", c48706NLt2.A06 ? "organic" : "ad");
        }
        c49121Ngz.A01 = bundleA0G;
        FragmentActivity activity = interfaceC50561OYr.getActivity();
        activity.getClass();
        C48852Nc9 c48852Nc9 = new C48852Nc9(c49121Ngz, 2);
        MUG mug = new MUG();
        mug.A04 = activity;
        mug.A01 = bundleA0G;
        mug.A00 = intent;
        mug.A02 = c48852Nc9;
        mug.A03 = C18O.A0M().A08(c48852Nc9, activity, new C069708t());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c49121Ngz.A04 = mug;
        String strA0v = C18N.A0v(AbstractC93744aC.A0L(c49121Ngz.A06), 36886854175753919L);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        FragmentActivity activity2 = interfaceC50561OYr.getActivity();
        if (activity2 == null) {
            throw C18N.A0j();
        }
        C48852Nc9 c48852Nc92 = new C48852Nc9(c49121Ngz, 2);
        C18P.A1J(fbUserSessionA02, strA0v);
        C46888MUu c46888MUu = new C46888MUu();
        c46888MUu.A04 = activity2;
        c46888MUu.A02 = c48852Nc92;
        c46888MUu.A00 = intent;
        c46888MUu.A01 = bundleA0G;
        c46888MUu.A03 = C18O.A0M().A08(c48852Nc92, activity2, new C069708t());
        c46888MUu.A05 = fbUserSessionA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c49121Ngz.A05 = c46888MUu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49121Ngz.A0A = c49121Ngz;
        return c49121Ngz;
    }
}
