package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.auth.credentials.NonceCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lt4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46194Lt4 extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginCredentialsSSOBaseFragment";
    public FbUserSession A04;
    public NOy A05;
    public NOy A06;
    public final C0M4 A0A = ECF.A0V(this, 16682);
    public final C0M4 A0B = C271918d.A00(101391);
    public final C0M4 A0C = C271918d.A00(32884);
    public final C0M4 A09 = AbstractC93744aC.A0G();
    public final C0M4 A08 = AbstractC44811L6q.A0G();
    public String A00 = "";
    public String A01 = "";
    public String A03 = "";
    public String A02 = "";
    public String A07 = "";
    public final MMk A0D = new C46211LtP(this, 3);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = ECJ.A09(this);
        String strA00 = C18M.A00(326);
        MMk mMk = this.A0D;
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, null, mMk, strA00, "auth_browser_to_native_sso_operation", "nativeSSO", true);
        NOy.A03(nOy);
        this.A05 = nOy;
        NOy nOy2 = new NOy(this, ((AbstractC44967LEr) this).A01, null, mMk, "auth_nonce", "auth_nonce_operation", "nonceCredentials", true);
        NOy.A03(nOy2);
        this.A06 = nOy2;
    }

    public String A1e(String str) {
        Intent intent;
        String stringExtra;
        String queryParameter;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.hasExtra("is_msite_sso_uri") && (stringExtra = intent.getStringExtra("is_msite_sso_uri")) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(stringExtra);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && (queryParameter = uriA04.getQueryParameter(str)) != null) {
                return queryParameter;
            }
        }
        return "";
    }

    public void A1f() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        activity.getIntent().setData(null);
    }

    public void A1g() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            C83923vA c83923vA = (C83923vA) this.A0C.get();
            AnonymousClass066.A00(this.A04);
            if (c83923vA.A05(intent)) {
                Preconditions.checkNotNull(intent.getData());
                if (!TextUtils.isEmpty(r0.getQueryParameter("nonce"))) {
                    NOy nOy = this.A06;
                    Uri data = intent.getData();
                    AnonymousClass066.A00(data);
                    String queryParameter = data.getQueryParameter("nonce");
                    String queryParameter2 = intent.getData().getQueryParameter("uid");
                    A1f();
                    C3LI c3li = (C3LI) this.A0B.get();
                    AnonymousClass066.A00(this.A04);
                    C3LI.A00(c3li, "nonce_login_attempt", AbstractC44811L6q.A0q("uid", queryParameter2));
                    NPK.A03(this, EnumC46611MHt.A13, AbstractC44810L6p.A0K(this.A08));
                    EnumC46591MGz enumC46591MGz = EnumC46591MGz.MESSENGER_REG;
                    NonceCredentials nonceCredentials = new NonceCredentials();
                    nonceCredentials.A04 = queryParameter2;
                    nonceCredentials.A06 = queryParameter;
                    nonceCredentials.A07 = "";
                    nonceCredentials.A00 = enumC46591MGz;
                    nonceCredentials.A01 = null;
                    nonceCredentials.A02 = null;
                    nonceCredentials.A09 = null;
                    nonceCredentials.A05 = null;
                    nonceCredentials.A08 = null;
                    nonceCredentials.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nOy.A06(nonceCredentials, "action_auth_with_msite_nonce", 2132017811);
                }
            }
        }
    }

    public void A1h() {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || intent.getData() == null) {
            return;
        }
        C0M4 c0m4 = this.A0C;
        if (((C83923vA) c0m4.get()).A04(intent)) {
            C83923vA c83923vA = (C83923vA) c0m4.get();
            AnonymousClass066.A00(this.A04);
            String strBGI = C18N.A0Q(c83923vA.A01).BGI(AbstractC37941kT.A09, null);
            C83923vA c83923vA2 = (C83923vA) c0m4.get();
            AnonymousClass066.A00(this.A04);
            String strA03 = c83923vA2.A03();
            String queryParameter = intent.getData().getQueryParameter("token");
            String queryParameter2 = intent.getData().getQueryParameter("blob");
            A1f();
            if (TextUtils.isEmpty(strA03) || TextUtils.isEmpty(queryParameter) || !strA03.equals(queryParameter)) {
                return;
            }
            NOy nOy = this.A05;
            C3LI c3li = (C3LI) this.A0B.get();
            AnonymousClass066.A00(this.A04);
            C3LI.A00(c3li, "native_sso_login_attempt", null);
            NPK.A03(this, EnumC46611MHt.A12, AbstractC44810L6p.A0K(this.A08));
            EnumC46586MGt enumC46586MGt = EnumC46586MGt.A01;
            BrowserToNativeSSOCredentials browserToNativeSSOCredentials = new BrowserToNativeSSOCredentials();
            browserToNativeSSOCredentials.A02 = strBGI;
            browserToNativeSSOCredentials.A01 = queryParameter2;
            browserToNativeSSOCredentials.A00 = enumC46586MGt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            nOy.A06(browserToNativeSSOCredentials, "action_auth_with_browser_to_native_sso", 2132017811);
        }
    }

    public void A1i(EnumC46611MHt enumC46611MHt) {
        Context context = getContext();
        if (context != null) {
            this.A01 = A1e("entry_point");
            String strA1e = A1e("vcuid");
            this.A03 = strA1e;
            if ("page_message_button".equals(this.A01) && AbstractC29281Ij.A0A(strA1e)) {
                return;
            }
            this.A02 = enumC46611MHt == EnumC46611MHt.A1A ? "fb4a_sso_screen_" : "login_form_screen_";
            this.A00 = A1e("browser_name");
            this.A07 = A1e("mb");
            C0M4 c0m4 = this.A08;
            NPK.A03(this, EnumC46611MHt.A19, AbstractC44810L6p.A0K(c0m4));
            NPK.A03(this, EnumC46611MHt.A1C, AbstractC44810L6p.A0K(c0m4));
            NPK.A03(this, enumC46611MHt, AbstractC44810L6p.A0K(c0m4));
            C37931kS c37931kS = (C37931kS) this.A0A.get();
            FbUserSession fbUserSession = this.A04;
            AnonymousClass066.A00(fbUserSession);
            c37931kS.A05(context, fbUserSession, C0RG.A00, this.A00, this.A07, true, false);
        }
    }
}
