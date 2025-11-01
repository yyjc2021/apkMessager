package p000X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.login.p006ui.OxygenTosAcceptanceFragment;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.accountswitch.fragment.CblDialogFragment;
import com.facebook.messaging.accountswitch.fragment.DblDialogFragment;
import com.facebook.messaging.accountswitch.fragment.IGSSODialogFragment;
import com.facebook.messaging.accountswitch.fragment.LoginApprovalDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SOAPDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SwitchSavedAccountDialogFragment;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;
import com.facebook.messaging.analytics.perf.classpreload.AccountSwitchClassPreloader;
import com.facebook.messaging.auth.LaunchScreenActivity;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34425GQr {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public DialogC37896Hzm A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public C273418w A0P;
    public C273418w A0Q;
    public C273418w A0R;
    public C273418w A0S;
    public C273418w A0T;
    public C273418w A0U;
    public C273418w A0V;
    public C273418w A0W;
    public C273418w A0X;
    public C273418w A0Y;
    public C273418w A0Z;
    public C273418w A0a;
    public C273418w A0b;
    public C273418w A0c;
    public BaseLoadingActionDialogFragment A0d;
    public MessengerAccountInfo A0e;
    public InterfaceC36269HLv A0f;
    public InterfaceC36370HPv A0g;
    public C4GU A0h;
    public List A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;

    public static final void A00(MessengerAccountInfo messengerAccountInfo, C34425GQr c34425GQr) {
        Bundle bundleA0G;
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment;
        String str = messengerAccountInfo.A0A;
        if (str != null) {
            Parcelable parcelableA01 = ((C37981kX) C273418w.A0D(c34425GQr.A0I)).A01(str);
            C48362N0c c48362N0c = (C48362N0c) C273418w.A0D(c34425GQr.A0b);
            CloudBasedLoginCredentials cloudBasedLoginCredentials = null;
            if (((C37981kX) C272118f.A01(16683)).A01(str) == null) {
                C0M4 c0m4 = c48362N0c.A04.A00;
                if (!((C4MQ) c0m4.get()).Ac4(2324154297337535202L) && ((C4MQ) c0m4.get()).Ac4(2324154297337600739L)) {
                    C28051Cd c28051CdA0K = C18O.A0K(C1YC.A0R, str);
                    C0M4 c0m42 = c48362N0c.A02.A00;
                    String strBGH = C18N.A0R(c0m42).BGH(C18O.A0K(C1YC.A0k, str));
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    String strBGH2 = C18N.A0R(c0m42).BGH(c28051CdA0K);
                    String str2 = strBGH2 != null ? strBGH2 : "";
                    if (strBGH.length() > 0 && str2.length() > 0) {
                        EnumC46587MGu enumC46587MGu = EnumC46587MGu.A01;
                        cloudBasedLoginCredentials = new CloudBasedLoginCredentials();
                        cloudBasedLoginCredentials.A01 = str;
                        cloudBasedLoginCredentials.A02 = str2;
                        cloudBasedLoginCredentials.A00 = enumC46587MGu;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
            String str3 = messengerAccountInfo.A05;
            if (parcelableA01 != null) {
                boolean z = c34425GQr.A0k;
                String strA10 = ECI.A10(str3, str);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c34425GQr.A0H);
                C24750yX.A0G(migColorSchemeA0o, 3);
                DblDialogFragment dblDialogFragment = new DblDialogFragment();
                dblDialogFragment.A03 = z;
                dblDialogFragment.A1a(migColorSchemeA0o);
                bundleA0G = C18N.A0G();
                bundleA0G.putString("dbl_user_name", strA10);
                bundleA0G.putParcelable("dbl_lite_cred", parcelableA01);
                baseLoadingActionDialogFragment = dblDialogFragment;
            } else {
                if (cloudBasedLoginCredentials == null) {
                    c34425GQr.A01(messengerAccountInfo, false);
                    return;
                }
                boolean z2 = c34425GQr.A0k;
                String strA102 = ECI.A10(str3, str);
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c34425GQr.A0H);
                C24750yX.A0G(migColorSchemeA0o2, 3);
                CblDialogFragment cblDialogFragment = new CblDialogFragment();
                cblDialogFragment.A03 = z2;
                cblDialogFragment.A1a(migColorSchemeA0o2);
                bundleA0G = C18N.A0G();
                bundleA0G.putString("cbl_user_name", strA102);
                bundleA0G.putParcelable("cbl_cred", cloudBasedLoginCredentials);
                baseLoadingActionDialogFragment = cblDialogFragment;
            }
            baseLoadingActionDialogFragment.setArguments(bundleA0G);
            c34425GQr.A08(baseLoadingActionDialogFragment);
        }
    }

    private final void A01(MessengerAccountInfo messengerAccountInfo, boolean z) {
        boolean zA0K = C273418w.A0K(this.A04);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0H);
        C24750yX.A0G(migColorSchemeA0o, 3);
        SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = new SwitchSavedAccountDialogFragment();
        switchSavedAccountDialogFragment.A1a(migColorSchemeA0o);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC44809L6o.A00(298), messengerAccountInfo);
        bundleA0G.putBoolean("default_dbl_enabled", z);
        bundleA0G.putBoolean("mo_account", zA0K);
        switchSavedAccountDialogFragment.setArguments(bundleA0G);
        A08(switchSavedAccountDialogFragment);
    }

    public static final boolean A02(C34425GQr c34425GQr) {
        Context context = c34425GQr.A00;
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }

    public final LinkedHashMap A03() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(this.A0O));
        while (itA14.hasNext()) {
            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) itA14.next();
            String str = messengerAccountInfo.A0A;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            if (messengerAccountInfo.A0D) {
                arrayListA0t3.add(str);
            } else if (((C37981kX) C273418w.A0D(this.A0I)).A01(str) == null) {
                arrayListA0t2.add(str);
            } else {
                arrayListA0t.add(str);
            }
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("password_saved_user_ids", arrayListA0t.toString());
        linkedHashMapA10.put("non_password_saved_user_ids", arrayListA0t2.toString());
        linkedHashMapA10.put("page_ids", arrayListA0t3.toString());
        linkedHashMapA10.put("num_accounts", String.valueOf(((InterfaceC36412HRm) C273418w.A0D(this.A0O)).B2j()));
        return linkedHashMapA10;
    }

    public final void A04(Activity activity, Intent intent, FbUserSession fbUserSession) {
        if (activity == null) {
            activity = AbstractC460220k.A00(this.A00);
        }
        C18N.A1I(C273418w.A0A(((BackgroundAccountNotificationManager) C1C7.A02(null, fbUserSession, 100220)).A03), C1DM.A2C, true);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (activity == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Parcelable parcelable = extras.getParcelable("account_switch_result");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) parcelable;
        String string = extras.getString("operation_type");
        AuthenticationResult authenticationResult = accountSwitchingAuthenticationResult.A00;
        if (authenticationResult == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C32943Ffd c32943Ffd = (C32943Ffd) C273318u.A05(this.A00, 99528);
        String str = accountSwitchingAuthenticationResult.A01;
        if (!TextUtils.isEmpty(str)) {
            C48c c48cPutBoolean = C18P.A0V(c32943Ffd.A03).putBoolean(C30721Ph.A05, true);
            c48cPutBoolean.CkF(C30721Ph.A04, str);
            c48cPutBoolean.commit();
        }
        ((GB7) C273418w.A0D(this.A0V)).A00(accountSwitchingAuthenticationResult, fbUserSession, this.A0e, string);
        AccountSwitchPerfLogger.A01((AccountSwitchPerfLogger) C273418w.A0D(this.A0A), "LoginScreenActivityLaunched");
        NFx nFx = (NFx) C273418w.A0D(this.A08);
        String str2 = ((AuthenticationResultImpl) authenticationResult).A05;
        NFx.A00(fbUserSession, nFx, C0RG.A0N, str2, A03());
        C2OL c2ol = (C2OL) C273418w.A0D(this.A0B);
        if (c2ol.A00 != 0) {
            AbstractC93744aC.A0O(c2ol.A01).flowMarkPoint(c2ol.A00, C18M.A00(210));
        }
        if (string != null && string.equals(AbstractC44809L6o.A00(5))) {
            C34130G8h c34130G8h = (C34130G8h) C273418w.A0D(this.A0P);
            MessengerAccountInfo messengerAccountInfo = this.A0e;
            String str3 = messengerAccountInfo != null ? messengerAccountInfo.A0A : "";
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34130G8h.A00), "profile_engagement");
            if (c62112rgA0A.isSampled()) {
                ECI.A1I(c62112rgA0A, "impression");
                if (str3 == null) {
                    str3 = "";
                }
                c62112rgA0A.A7f("profile_id", str3);
                c62112rgA0A.A7f("profile_product_bucket", "messenger_profile_account_switcher");
                c62112rgA0A.A7f("profile_subsurface", "switch_account_page");
                c62112rgA0A.A7f("profile_item_type", "profile_switch_success");
                c62112rgA0A.A6Z("event_metadata", ECI.A15("profile_id", str2));
                c62112rgA0A.Beo();
            }
        }
        C273418w.A0G(this.A0E);
        String strA0q = AbstractC93754aD.A0q(C273418w.A0B(this.A0K), C30721Ph.A02);
        if (EEG.A08.sourceName.equals(strA0q)) {
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC187008qz.A01(), "messenger_business_app_redirect_account_mismatch_continued_to_switch_impression");
            if (c62112rgA0K.isSampled()) {
                C62112rg.A06(c62112rgA0K, AbstractC93724aA.A00(31));
                C30523ERc c30523ERc = new C30523ERc();
                c30523ERc.A07(Property.SYMBOL_Z_ORDER_SOURCE, strA0q);
                if (str2 == null) {
                    str2 = "";
                }
                c30523ERc.A07("target_user_id", str2);
                c30523ERc.A07("target_page_id", "");
                c62112rgA0K.A7h(c30523ERc, "event_data");
                c62112rgA0K.A6X("page_id", null);
                c62112rgA0K.A7f("referrer", null);
                c62112rgA0K.Beo();
            }
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("entry_point", "entry_point_switch_account_silent_login_request");
        C2OL c2ol2 = (C2OL) C273418w.A0D(this.A0B);
        if (c2ol2.A00 != 0) {
            AbstractC93744aC.A0O(c2ol2.A01).flowMarkPoint(c2ol2.A00, "login_start");
        }
        if (((C39511nr) C273418w.A0D(this.A09)).A00.Ac4(18311940959919160L)) {
            Object obj = this.A0f;
            if (obj != null) {
                ((MessengerSettingActivity) obj).A3H(new LTM(), false);
                return;
            }
            return;
        }
        C273418w.A0G(this.A0W);
        Intent intentA0E = C18N.A0E(activity, LaunchScreenActivity.class);
        intentA0E.putExtra(C18M.A00(226), OxygenTosAcceptanceFragment.class.getName());
        intentA0E.putExtras(bundleA0G);
        AbstractC10200Or.A09(activity, intentA0E);
        activity.finishAffinity();
    }

    public void A05(Intent intent) {
        if (AnonymousClass001.A1W("com.facebook.messaging.accountswitch.SWITH_OPERATION_COMPLETE", intent)) {
            ((NM3) C273418w.A0D(this.A05)).A04("switch_account_complete");
            NPK npk = (NPK) C273418w.A0D(this.A07);
            FbUserSession fbUserSession = this.A02;
            npk.A0E(EnumC46611MHt.A1r, C18M.A00(590));
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            A04(null, intent, fbUserSession);
            return;
        }
        if (!AnonymousClass001.A1W(AbstractC44809L6o.A00(367), intent)) {
            if (AnonymousClass001.A1W("com.facebook.messaging.accountswitch.PASWORD_REENTRY_REQUIRED", intent)) {
                String stringExtra = intent.getStringExtra("name");
                String stringExtra2 = intent.getStringExtra("user_id");
                boolean booleanExtra = intent.getBooleanExtra("enable_dbl", false);
                if (stringExtra == null || stringExtra2 == null) {
                    return;
                }
                A01(new MessengerAccountInfo(MessengerAccountInfo.A0H, null, stringExtra, null, null, null, null, stringExtra2, 0, -1L, 0L, false, false, false, false, false, false), booleanExtra);
                return;
            }
            return;
        }
        String stringExtra3 = intent.getStringExtra("user_id");
        Parcelable parcelableExtra = intent.getParcelableExtra("login_error");
        if (stringExtra3 == null || parcelableExtra == null) {
            return;
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0H);
        C24750yX.A0G(migColorSchemeA0o, 2);
        LoginApprovalDialogFragment loginApprovalDialogFragment = new LoginApprovalDialogFragment();
        loginApprovalDialogFragment.A1a(migColorSchemeA0o);
        Bundle bundleA04 = ECH.A04("user_id", stringExtra3);
        bundleA04.putParcelable("login_error", parcelableExtra);
        loginApprovalDialogFragment.setArguments(bundleA04);
        A08(loginApprovalDialogFragment);
    }

    public final void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        MessengerAccountInfo messengerAccountInfoClv = ((InterfaceC36412HRm) C273418w.A0D(this.A0O)).Clv(this.A02);
        if (messengerAccountInfoClv != null) {
            this.A0e = messengerAccountInfoClv;
        }
        C18N.A1I(C273418w.A0A(this.A0K), C30721Ph.A06, true);
        ((C56Z) C273418w.A0D(this.A0R)).A02();
        C273418w.A0G(this.A0D);
        if (C1068550a.A00(fbUserSession)) {
            C32730FaF c32730FaF = (C32730FaF) C273418w.A0D(this.A0a);
            long jA07 = AbstractC93734aB.A07(C273418w.A00(c32730FaF.A02));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("timestamp", String.valueOf(jA07));
            ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30788Ebz.class, "UpdateSALastSeen", null, null, "fbandroid", -916900860, 0, 1767129933L, 1767129933L, false, true)), 252356926025912L);
            ((C5LB) AbstractC93744aC.A0f(c32730FaF.A01, 49277)).A05(new ED5(c32730FaF, 1), listenableFutureA0p, "sa_last_seen_timestamp_mutation", C273418w.A0E(c32730FaF.A04));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo, HashMap map, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        BaseLoadingActionDialogFragment iGSSODialogFragment;
        Bundle bundleA0G;
        DialogC37896Hzm dialogC37896HzmA01;
        String str;
        String str2;
        C24750yX.A0G(messengerAccountInfo, 1);
        String str3 = messengerAccountInfo.A0A;
        if (str3 == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        if (A02(this) || str3.equals(ECH.A0y((User) AbstractC272018e.A05(66265)))) {
            return;
        }
        if (messengerAccountInfo.A0D || (!((str2 = messengerAccountInfo.A0A) == null || AbstractC272018e.A05(98345) == null || !C24750yX.areEqual(str2, ((ViewerContext) AbstractC272018e.A05(98345)).mUserId)) || messengerAccountInfo.A0E)) {
            C18N.A1I(C273418w.A0A(this.A0K), C1YC.A0g, true);
        } else {
            User user = (User) AbstractC272018e.A05(66265);
            Object objA05 = AbstractC272018e.A05(66266);
            if (objA05 != null && user != null && !objA05.equals(user.A17) && objA05.equals(messengerAccountInfo.A0A)) {
            }
        }
        boolean z6 = messengerAccountInfo.A0D || !((str = messengerAccountInfo.A0A) == null || AbstractC272018e.A05(98345) == null || !C24750yX.areEqual(str, ((ViewerContext) AbstractC272018e.A05(98345)).mUserId));
        NFx nFx = (NFx) C273418w.A0D(this.A08);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("is_page_account", String.valueOf(z6));
        NFx.A00(fbUserSession, nFx, C0RG.A0C, str3, linkedHashMapA10);
        C34101G5h c34101G5h = (C34101G5h) C273418w.A0D(this.A0L);
        c34101G5h.A05 = z6;
        c34101G5h.A04 = z6;
        if (!z6) {
            z2 = ((C39511nr) c34101G5h.A08.get()).A00.Ac4(18310459195152328L);
        }
        c34101G5h.A01 = z2;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (z6) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            z3 = mobileConfigUnsafeContext.Ac4(36310787396011405L) || mobileConfigUnsafeContext.Ac4(36310787396339088L);
        }
        c34101G5h.A00 = z3;
        if (z6) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            z4 = mobileConfigUnsafeContext2.Ac4(36310787396076942L) || mobileConfigUnsafeContext2.Ac4(36310787396273551L);
        }
        c34101G5h.A02 = z4;
        if (z6) {
            z5 = C18N.A1X(interfaceC90164IoA08, 36315417366570718L);
        }
        c34101G5h.A03 = z5;
        c34101G5h.A06 = ((C39511nr) c34101G5h.A08.get()).A00.Ac4(18310459195152328L);
        if (z6) {
            c34101G5h.A09.get();
        }
        ((MobileConfigUnsafeContext) C18N.A0N(c34101G5h.A0A)).Ac4(18298510596249722L);
        c34101G5h.A07 = z6 ? AbstractC93754aD.A1Z(interfaceC90164IoA08, 36315417366767327L) : false;
        if (z6) {
            String str4 = messengerAccountInfo.A0A;
            if (str4 == null) {
                throw AnonymousClass001.A0P("user id cannot be null for account switch.");
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str5 = messengerAccountInfo.A05;
            if (str5 == null) {
                str5 = "";
            }
            int iOrdinal = messengerAccountInfo.A03.ordinal();
            A0A(new MessengerAccountSwitchUiInfo(iOrdinal != 2 ? iOrdinal != 4 ? EnumC32451FKt.A05 : EnumC32451FKt.A04 : EnumC32451FKt.A03, str5, messengerAccountInfo.A06, str4, AbstractC93764aE.A0e("targetAccountType", hashSetA0x, hashSetA0x)), map);
            return;
        }
        C273418w.A0G(this.A0Z);
        if (!messengerAccountInfo.A0E) {
            List list = this.A0i;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(((LinkedFbUserFromIgSessionInfo) it.next()).A02, str3)) {
                        for (LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo : this.A0i) {
                            if (str3.equals(linkedFbUserFromIgSessionInfo.A02)) {
                                ((NPK) C273418w.A0D(this.A07)).A0A(EnumC46611MHt.A0i);
                                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0H);
                                C24750yX.A0G(migColorSchemeA0o, 1);
                                iGSSODialogFragment = new IGSSODialogFragment();
                                iGSSODialogFragment.A1a(migColorSchemeA0o);
                                bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("linked_fb_user_from_ig_session_info", linkedFbUserFromIgSessionInfo);
                            }
                        }
                        return;
                    }
                }
            }
            if (this.A0k) {
                dialogC37896HzmA01 = null;
            } else {
                Context context = this.A00;
                dialogC37896HzmA01 = DialogC37896Hzm.A01(context, "", context.getText(2132031006), true, false);
            }
            this.A03 = dialogC37896HzmA01;
            ((AccountSwitchClassPreloader) C273418w.A0D(((C2B0) C273418w.A0D(this.A0G)).A01)).A00();
            String str6 = messengerAccountInfo.A0A;
            if (str6 != null && ((C39511nr) C273418w.A0D(this.A09)).A00.Ac4(18311940958936107L) && ((C39511nr) C273418w.A0D(this.A09)).A00.Ac4(18311940959853623L) && ((DeviceBasedLoginSessionPersister) C273418w.A0D(this.A0J)).A07(str6)) {
                A00(messengerAccountInfo, this);
                return;
            } else {
                C273418w.A0J(this.A0c, new C49932O4r(1, fbUserSession, map, messengerAccountInfo, this, z), ((C56S) C273418w.A0D(this.A0Q)).A03(fbUserSession, false, true));
                return;
            }
        }
        C28051Cd c28051Cd = C30721Ph.A02;
        C28051Cd c28051CdA00 = AbstractC1083156q.A00(str3, true);
        C34130G8h c34130G8h = (C34130G8h) C273418w.A0D(this.A0P);
        User user2 = (User) AbstractC272018e.A05(66265);
        String str7 = user2 != null ? user2.A17 : null;
        int iAtr = C273418w.A0B(this.A0K).Atr(c28051CdA00, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34130G8h.A00), "profile_engagement");
        if (c62112rgA0A.isSampled()) {
            ECI.A1I(c62112rgA0A, "click");
            if (str7 == null) {
                str7 = "";
            }
            c62112rgA0A.A7f("profile_id", str7);
            c62112rgA0A.A7f("profile_product_bucket", "messenger_profile_account_switcher");
            c62112rgA0A.A7f("profile_subsurface", "switch_account_page");
            c62112rgA0A.A6Z("event_metadata", C05A.A03(AbstractC22356AkH.A1b("notification_num", String.valueOf(iAtr), C18N.A17("profile_id", str3))));
            c62112rgA0A.Beo();
        }
        MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A0H);
        C24750yX.A0G(migColorSchemeA0o2, 1);
        iGSSODialogFragment = new SOAPDialogFragment();
        iGSSODialogFragment.A1a(migColorSchemeA0o2);
        bundleA0G = C18N.A0G();
        bundleA0G.putString("soap_uid", messengerAccountInfo.A0A);
        bundleA0G.putString("soap_user_name", messengerAccountInfo.A05);
        bundleA0G.putString("soap_token", messengerAccountInfo.A04);
        bundleA0G.putString("soap_session_cookies", messengerAccountInfo.A08);
        iGSSODialogFragment.setArguments(bundleA0G);
        A08(iGSSODialogFragment);
    }

    public final void A08(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        MessengerAccountInfo messengerAccountInfoClv = ((InterfaceC36412HRm) C273418w.A0D(this.A0O)).Clv(this.A02);
        if (messengerAccountInfoClv != null) {
            this.A0e = messengerAccountInfoClv;
        }
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment2 = this.A0d;
        if (baseLoadingActionDialogFragment2 != null) {
            baseLoadingActionDialogFragment2.A08 = null;
            baseLoadingActionDialogFragment2.A10();
            this.A0d = null;
        }
        ((NM3) C273418w.A0D(this.A05)).A04(baseLoadingActionDialogFragment.AYw());
        this.A0d = baseLoadingActionDialogFragment;
        baseLoadingActionDialogFragment.A08 = this;
        baseLoadingActionDialogFragment.A1G(ECF.A0F(this.A01), "dialog", true);
    }

    public final void A09(MessengerAccountInfo messengerAccountInfo, C4GU c4gu) {
        C24750yX.A0I(c4gu, messengerAccountInfo);
        String str = messengerAccountInfo.A0A;
        if (str == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        C28051Cd c28051Cd = C30721Ph.A02;
        C273418w.A0B(this.A0K).DH1(c4gu, AbstractC1083156q.A00(str, !messengerAccountInfo.A0D));
    }

    public final void A0A(MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo, HashMap map) {
        Context context = this.A00;
        Bundle bundle = ActivityOptions.makeCustomAnimation(context, R.anim._name_removed__res_0x7f01008c, android.R.anim.fade_out).toBundle();
        MessengerAccountInfo messengerAccountInfo = this.A0e;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, PageAccountSwitchActivity.class);
        intentA0E.putExtra("target_account_ui_info", messengerAccountSwitchUiInfo);
        if (messengerAccountInfo != null) {
            intentA0E.putExtra("current_account_info", messengerAccountInfo);
        }
        if (map != null) {
            intentA0E.putExtra("extra_original_bundle", map);
        }
        if (bundle != null) {
            AbstractC10200Or.A03(context, intentA0E, bundle);
        } else {
            AbstractC10200Or.A09(context, intentA0E);
        }
    }

    public final void A0B(C4GU c4gu) {
        if (c4gu != null) {
            Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(this.A0O));
            while (itA14.hasNext()) {
                A09((MessengerAccountInfo) itA14.next(), c4gu);
            }
        }
        C273418w.A0G(this.A0D);
        if (C1068550a.A00(this.A02)) {
            ((C56Z) C273418w.A0D(this.A0R)).A02();
        }
    }

    public final void A0C(C4GU c4gu) {
        C24750yX.A0G(c4gu, 0);
        Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(this.A0O));
        while (itA14.hasNext()) {
            String str = ((MessengerAccountInfo) itA14.next()).A0A;
            if (str == null) {
                throw AnonymousClass001.A0P("User id can not be null");
            }
            C28051Cd c28051Cd = C30721Ph.A02;
            C273418w.A0B(this.A0K).CmX(c4gu, AbstractC1083156q.A00(str, !r2.A0D));
        }
    }
}
