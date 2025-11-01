package com.facebook.messaging.accountswitch;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC28041Cc;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C21L;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28051Cd;
import p000X.C2AO;
import p000X.C30721Ph;
import p000X.C32650FTk;
import p000X.C34681GdZ;
import p000X.C34983Gib;
import p000X.C48c;
import p000X.C49Y;
import p000X.C56S;
import p000X.ECG;
import p000X.ECH;
import p000X.ED8;
import p000X.EDM;
import p000X.EEG;
import p000X.F4O;
import p000X.GEP;
import p000X.GRh;
import p000X.HDY;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC36269HLv;
import p000X.InterfaceC36370HPv;
import p000X.InterfaceC83863v3;
import p000X.RunnableC36058HDa;

/* loaded from: classes7.dex */
public final class SwitchAccountActivity extends MessengerSettingActivity implements InterfaceC83863v3, InterfaceC33671cR, InterfaceC36269HLv {
    public static final CallerContext A0F = CallerContext.A06(SwitchAccountActivity.class);
    public static final C28051Cd A0G;
    public static final C28051Cd A0H;
    public F4O A00;
    public boolean A01;
    public final C273418w A06 = C27791Ba.A00(this, 65622);
    public final C273418w A07 = C18N.A0L();
    public final C273418w A0B = C273518x.A00(65995);
    public final C273418w A05 = C273318u.A00(65947);
    public final C273418w A03 = C273318u.A00(115622);
    public final C273418w A08 = C273318u.A00(49457);
    public final C273418w A0C = AbstractC165607oQ.A0K();
    public final C273418w A04 = C273518x.A00(16431);
    public final C273418w A0A = C273318u.A00(101290);
    public final C273418w A09 = C273518x.A00(66068);
    public final C273418w A02 = C273318u.A00(132363);
    public final List A0D = AnonymousClass001.A0t();
    public final InterfaceC36370HPv A0E = new C34983Gib(this);

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A0G = C18O.A0K(c28051Cd, "navigate_to_chat_thread_info/");
        A0H = C18O.A0K(c28051Cd, "trigger_bcf_info/");
    }

    private final String A1A(String str) {
        String queryParameter;
        Intent intent = getIntent();
        if ((intent != null ? intent.getData() : null) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(String.valueOf(intent.getData()));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && (queryParameter = uriA04.getQueryParameter(str)) != null) {
                return queryParameter;
            }
        }
        return "";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof F4O) {
            this.A00 = (F4O) fragment;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        setIntent(intent);
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Executor executorA0E;
        Runnable hdy;
        Bundle bundleA0G;
        C48c c48cA0A;
        C28051Cd c28051Cd;
        super.A31(bundle);
        this.A01 = getIntent().getBooleanExtra(AbstractC76793hO.A00(93), false);
        A3F();
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        if (ECG.A1a(C18N.A0N(((C2AO) C273418w.A0D(this.A09)).A00), 18298927208864786L)) {
            C273418w.A0G(this.A0A);
            C34681GdZ c34681GdZA00 = GEP.A00(this, fbUserSessionA0B, this.A0E);
            c34681GdZA00.A02(fbUserSessionA0B);
            C24750yX.A0G(fbUserSessionA0B, 0);
            ED8 ed8A00 = ED8.A00(c34681GdZA00, fbUserSessionA0B, 5);
            executorA0E = C273418w.A0E(c34681GdZA00.A04);
            hdy = new RunnableC36058HDa(fbUserSessionA0B, c34681GdZA00, ed8A00);
        } else {
            C273418w.A0J(this.A0C, EDM.A00(this, 3), ((C56S) C273418w.A0D(this.A08)).A03(fbUserSessionA0B, false, true));
            C24750yX.A0G(fbUserSessionA0B, 0);
            ED8 ed8A002 = ED8.A00(this, fbUserSessionA0B, 3);
            executorA0E = C273418w.A0E(this.A04);
            hdy = new HDY(fbUserSessionA0B, this, ed8A002);
        }
        executorA0E.execute(hdy);
        String stringExtra = getIntent().getStringExtra("extra_account_switch_redirect_source");
        if (bundle == null) {
            C48c c48cA0A2 = C273418w.A0A(this.A07);
            c48cA0A2.CkF(C30721Ph.A02, stringExtra);
            c48cA0A2.commit();
        }
        ((C49Y) C273418w.A0D(this.A06)).Cur(AnonymousClass001.A08("com.facebook.orca.notify.ACTION_CLEAR_SWITCH_TO_FB_ACCOUNT_NOTIFICATION"));
        F4O f4o = this.A00;
        if (f4o == null) {
            Uri data = getIntent().getData();
            if (data != null) {
                String authority = data.getAuthority();
                List<String> pathSegments = data.getPathSegments();
                if (authority != null && authority.length() != 0 && pathSegments.size() == 1 && (authority.equals("user") || authority.equals(C18M.A00(195)))) {
                    String strA0w = C18N.A0w(pathSegments, 0);
                    C48c c48cA0A3 = C273418w.A0A(this.A07);
                    c48cA0A3.CkF(A0G, AbstractC10760Rg.A0b(authority, strA0w, ','));
                    c48cA0A3.commit();
                }
                String queryParameter = data.getQueryParameter("link");
                if ("share".equals(authority) && queryParameter != null && queryParameter.length() != 0 && "mtouch_diode".equals(data.getQueryParameter("src"))) {
                    if (data.getBooleanQueryParameter("restricted_access", false)) {
                        boolean booleanQueryParameter = data.getBooleanQueryParameter("is_group", false);
                        c48cA0A = C273418w.A0B(this.A07).edit();
                        if (booleanQueryParameter) {
                            c28051Cd = A0H;
                            queryParameter = AbstractC10760Rg.A0Z(queryParameter, ",1");
                        } else {
                            c48cA0A.CkF(A0H, AbstractC10760Rg.A0k(queryParameter, ",1,", data.getQueryParameter("author_name")));
                            c48cA0A.commit();
                        }
                    } else {
                        c48cA0A = C273418w.A0A(this.A07);
                        c28051Cd = A0H;
                    }
                    c48cA0A.CkF(c28051Cd, queryParameter);
                    c48cA0A.commit();
                }
            }
            if (AbstractC76793hO.A00(415).equals(getIntent().getAction())) {
                String strA1A = A1A("browser_name");
                String strA1A2 = A1A("mb");
                CallerContext callerContext = F4O.A14;
                String stringExtra2 = getIntent().getStringExtra(AbstractC76793hO.A00(584));
                f4o = new F4O();
                bundleA0G = ECH.A04("browser_name", strA1A);
                bundleA0G.putString("mb", strA1A2);
                bundleA0G.putString("trigger_dialog_on_resume", "none");
                bundleA0G.putString("trigger_switch_user_id", stringExtra2);
                bundleA0G.putString("entering_source", stringExtra);
                bundleA0G.putParcelable("target_account_switch_ui_info", null);
            } else {
                String stringExtra3 = getIntent().getStringExtra("extra_account_switch_target_account_owner_id");
                if (stringExtra3 != null) {
                    f4o = new F4O();
                    bundleA0G = C18N.A0G();
                    bundleA0G.putString("target_owner_id_dialog_param", stringExtra3);
                    bundleA0G.putString("entering_source", stringExtra);
                } else {
                    String str = C24750yX.areEqual(getIntent().getAction(), AbstractC76793hO.A00(416)) ? "sso" : C24750yX.areEqual(getIntent().getAction(), "com.facebook.messaging.accountswitch.TRIGGER_ADD") ? "add" : "none";
                    String stringExtra4 = getIntent().getStringExtra("extra_account_switch_target_uid");
                    Parcelable parcelableExtra = getIntent().getParcelableExtra("extra_account_switch_target_ui_info");
                    f4o = new F4O();
                    bundleA0G = C18N.A0G();
                    bundleA0G.putString("trigger_dialog_on_resume", str);
                    bundleA0G.putString("target_user_id", stringExtra4);
                    bundleA0G.putString("entering_source", stringExtra);
                    bundleA0G.putParcelable("target_account_switch_ui_info", parcelableExtra);
                }
            }
            f4o.setArguments(bundleA0G);
            this.A00 = f4o;
        }
        A3H(f4o, false);
        f4o.A1g(this.A0D);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        F4O f4o = this.A00;
        if (f4o != null) {
            f4o.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        HashMap mapA0w = AnonymousClass001.A0w();
        C32650FTk c32650FTk = new C32650FTk();
        c32650FTk.A00 = mapA0w;
        C21L c21l = (C21L) C273418w.A0D(this.A0B);
        A2g();
        c21l.A02(this, c32650FTk, "3886504514709834");
        String stringExtra = getIntent().getStringExtra("extra_account_switch_redirect_source");
        C271818c c271818cA00 = C271818c.A00(101295);
        EEG eeg = EEG.A0M;
        if (C24750yX.areEqual(stringExtra, eeg.sourceName)) {
            ((GRh) c271818cA00.get()).A05(A2g(), C0RG.A00, true);
        }
        super.onBackPressed();
        if (C24750yX.areEqual(stringExtra, eeg.sourceName)) {
            ((GRh) c271818cA00.get()).A03(A2g(), C0RG.A00);
        }
    }
}
