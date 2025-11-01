package com.facebook.messaging.auth;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.login.p006ui.LogoutFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.nativepagereply.plugins.sessionexpiredhandler.businessinboxsessionexpiredhandler.BusinessInboxSessionExpiredHandlerImplementation;
import com.facebook.messenger.app.MessengerApplication;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC10200Or;
import p000X.AbstractC22353AkE;
import p000X.AbstractC28041Cc;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC46731MNl;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CL;
import p000X.C1Y5;
import p000X.C1YC;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C2AO;
import p000X.C2R7;
import p000X.C30721Ph;
import p000X.C35291fi;
import p000X.C47686MmW;
import p000X.C4H2;
import p000X.C83923vA;
import p000X.C83943vC;
import p000X.ECE;
import p000X.ECF;
import p000X.ECG;
import p000X.EEG;
import p000X.InterfaceC24200xI;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC75773db;
import p000X.InterfaceC83553uI;
import p000X.InterfaceC83863v3;
import p000X.LNR;
import p000X.MGO;
import p000X.MUo;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class LaunchScreenActivity extends FbFragmentActivity implements InterfaceC83863v3, InterfaceC75773db, InterfaceC33671cR, InterfaceC83553uI {
    public static final C28051Cd A07 = C18N.A0S(AbstractC28041Cc.A04, "reached_neue_activity/");
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public boolean A04;
    public final C0M4 A05 = C271818c.A00(131476);
    public final C0M4 A06 = C271918d.A00(67724);

    private boolean A1A() {
        String stringExtra;
        return (getIntent() == null || (stringExtra = getIntent().getStringExtra(C18M.A00(226))) == null || !LogoutFragment.class.getName().equals(stringExtra)) ? false : true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC93744aC.A0F();
        this.A03 = AbstractC44811L6q.A0E();
        this.A00 = AbstractC93744aC.A0H();
        this.A02 = C271918d.A00(32885);
        if (bundle != null) {
            this.A04 = bundle.getBoolean("launch_completed");
        }
        if (this.A04) {
            finish();
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "start_screen_config";
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A0N;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("launch_completed", this.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01ed A[Catch: all -> 0x0327, TRY_LEAVE, TryCatch #2 {all -> 0x0327, blocks: (B:205:0x0157, B:207:0x015b, B:229:0x01d7, B:232:0x01e4, B:277:0x0309, B:286:0x0323, B:287:0x0326, B:233:0x01e7, B:235:0x01ed, B:237:0x021f, B:283:0x0318, B:236:0x01f5, B:281:0x0316, B:208:0x0167, B:210:0x016b, B:212:0x0171, B:226:0x01be, B:228:0x01c4, B:230:0x01d9, B:231:0x01e0, B:213:0x0176, B:215:0x017c, B:217:0x0180, B:218:0x0185, B:224:0x01b6, B:221:0x018b, B:223:0x01b3, B:271:0x02fe, B:272:0x0301, B:274:0x0303, B:275:0x0307), top: B:294:0x0157, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02a0 A[PHI: r0 r3
      0x02a0: PHI (r0v33 android.content.Intent) = (r0v32 android.content.Intent), (r0v43 android.content.Intent), (r0v44 android.content.Intent) binds: [B:246:0x0288, B:260:0x02c4, B:252:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a0: PHI (r3v1 boolean) = (r3v0 boolean), (r3v4 boolean), (r3v5 boolean) binds: [B:246:0x0288, B:260:0x02c4, B:252:0x029e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02a6  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        int i;
        String strA00;
        Intent intentA1C;
        long j;
        int i2;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        int iA00 = C0DX.A00(940040714);
        super.onStart();
        if (this.A04) {
            finish();
            i = -358925136;
        } else {
            if (!isFinishing()) {
                if (getIntent() != null && getIntent().getBooleanExtra("single_sso_auto_login_switch_account", false)) {
                    strA00 = "entry_point_switch_account";
                } else if (getIntent() != null) {
                    strA00 = AnonymousClass000.A00(145).equals(getIntent().getStringExtra(AnonymousClass000.A00(138))) ? "entry_point_logout_session_expired" : A1A() ? "entry_point_logout" : ((FbSharedPreferences) ECG.A0t(this.A01)).Ac7(((C30721Ph) this.A06.get()).A01(), false) ? ECE.A00(493) : (getIntent() == null || TextUtils.isEmpty(getIntent().getStringExtra("entry_point"))) ? "entry_point_app_start" : AbstractC44811L6q.A0X(this, "entry_point");
                }
                FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
                if (A1A() && "entry_point_logout_session_expired".equals(strA00)) {
                    long jAxM = ((FbSharedPreferences) ECG.A0t(this.A01)).AxM(C1YC.A0b, 0L);
                    if (jAxM > 0 && !((FbUserSessionImpl) fbUserSessionA0Z).A04) {
                        C0M4 c0m4 = this.A00;
                        Preconditions.checkNotNull(c0m4);
                        long jA0D = C18P.A0D(c0m4) - jAxM;
                        C2R7 c2r7A0H = ECF.A0H(C18M.A00(934));
                        c2r7A0H.A0D("switch_account_param_timestamp", jAxM);
                        c2r7A0H.A0D("switch_account_param_time_passed_ms", jA0D);
                        C35291fi c35291fi = (C35291fi) ECG.A0t(this.A03);
                        if (LNR.A00 == null) {
                            synchronized (LNR.class) {
                                if (LNR.A00 == null) {
                                    LNR.A00 = new LNR(c35291fi);
                                }
                            }
                        }
                        LNR.A00.A03(c2r7A0H);
                    }
                }
                if (getIntent() != null) {
                    if (AnonymousClass000.A00(145).equals(getIntent().getStringExtra(AnonymousClass000.A00(138)))) {
                        C47686MmW c47686MmW = (C47686MmW) C1Y5.A00("com_facebook_messaging_auth_plugins_interfaces_sessionexpiredhandler_SessionExpiredHandlerInterfaceSpec", "SessionExpiredHandler", new Object[]{A2g(), this});
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MUo mUo = c47686MmW.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = mUo.A04;
                        c1ye.A05("messaging.auth.sessionexpiredhandler.SessionExpiredHandlerInterfaceSpec", "sessionExpiredHandlerIntent");
                        try {
                            if (mUo.A05 == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye2 = mUo.A04;
                                c1ye2.A02("messaging.nativepagereply.sessionexpiredhandler.businessinboxsessionexpiredhandler.BusinessInboxSessionExpiredHandlerImplementation");
                                try {
                                    try {
                                        C4H2 c4h2 = mUo.A02;
                                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.sessionexpiredhandler.BusinessInboxSessionExpiredHandlerKillSwitch")) == null) {
                                            int i3 = C1Y5.A00;
                                            int i4 = AbstractC46731MNl.A00;
                                            if (i4 != i3 || (bool = AbstractC46731MNl.A01) == null) {
                                                if (AbstractC46731MNl.A01 == null || i4 != i3) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye2.A03("messaging.nativepagereply.sessionexpiredhandler.BusinessInboxSessionExpiredHandlerKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC46731MNl.A01 = AbstractC22353AkE.A0q(C18N.A1X(C18N.A0N(((C2AO) C272118f.A01(66068)).A00), 18298927208733713L));
                                                            AbstractC46731MNl.A00 = i3;
                                                        } finally {
                                                            c1ye2.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC46731MNl.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue = boolBZU.booleanValue();
                                        }
                                        if (zBooleanValue && C18P.A1O()) {
                                            Context context = mUo.A00;
                                            FbUserSession fbUserSession = mUo.A01;
                                            C24750yX.A0G(context, 1);
                                            C24750yX.A0G(fbUserSession, 2);
                                            BusinessInboxSessionExpiredHandlerImplementation businessInboxSessionExpiredHandlerImplementation = new BusinessInboxSessionExpiredHandlerImplementation();
                                            businessInboxSessionExpiredHandlerImplementation.A00 = context;
                                            businessInboxSessionExpiredHandlerImplementation.A01 = fbUserSession;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            mUo.A03 = businessInboxSessionExpiredHandlerImplementation;
                                            mUo.A05 = C1Y5.A02;
                                        } else {
                                            mUo.A05 = C1Y5.A03;
                                        }
                                        C18P.A17(c1ye2);
                                        if (mUo.A05 == C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.sessionexpiredhandler.businessinboxsessionexpiredhandler.BusinessInboxSessionExpiredHandlerImplementation", "sessionExpiredHandlerIntent");
                                            try {
                                                try {
                                                    BusinessInboxSessionExpiredHandlerImplementation businessInboxSessionExpiredHandlerImplementation2 = mUo.A03;
                                                    ViewerContext viewerContextA01 = C1CL.A01(businessInboxSessionExpiredHandlerImplementation2.A01);
                                                    C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                                                    Context context2 = businessInboxSessionExpiredHandlerImplementation2.A00;
                                                    C24750yX.A0G(context2, 0);
                                                    intentA1C = C18N.A0E(context2, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A0U.sourceName).putExtra("extra_account_switch_target_uid", viewerContextA01.mUserId);
                                                    C24750yX.A0C(intentA1C);
                                                    C18P.A18(c1ye);
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i2 = 820237276;
                                                C0CT.A00(j, i2);
                                                throw th;
                                            }
                                        } else {
                                            c1ye.A00();
                                            intentA1C = AccountLoginActivity.A1A(this, MGO.A04, strA00, null, ((FbUserSessionImpl) fbUserSessionA0Z).A00, false);
                                        }
                                    } catch (Exception e3) {
                                        mUo.A05 = C1Y5.A03;
                                        throw e3;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye2.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            } else if (mUo.A05 == C1Y5.A03) {
                            }
                        } finally {
                            c1ye.A00();
                        }
                    } else if (A1A()) {
                        intentA1C = AccountLoginActivity.A1B(this, strA00);
                        C0M4 c0m42 = this.A01;
                        Preconditions.checkNotNull(c0m42);
                        C18N.A1I(C18P.A0V(c0m42), C1YC.A0t, false);
                    } else if (((FbSharedPreferences) ECG.A0t(this.A01)).Ac7(((C30721Ph) this.A06.get()).A01(), false)) {
                        intentA1C = AccountLoginActivity.A1A(this, MGO.A05, strA00, null, null, false);
                    } else {
                        Intent intent = getIntent();
                        boolean zA02 = C83923vA.A02(getIntent());
                        if (!zA02) {
                            ComponentCallbacks2 application = getApplication();
                            if (!(application instanceof InterfaceC24200xI) || (intent = ((MessengerApplication) ((InterfaceC24200xI) application)).A00) == null) {
                                getIntent();
                            } else {
                                zA02 = C83923vA.A02(intent);
                                if (zA02) {
                                    Uri data = intent.getData();
                                    String string = data == null ? data.toString() : "";
                                    intentA1C = AccountLoginActivity.A1C(this, strA00, string, zA02);
                                }
                            }
                            if (((C83943vC) ECG.A0t(this.A02)).A00(null, getIntent())) {
                                intent = getIntent();
                                Uri data2 = intent.getData();
                                if (data2 == null) {
                                }
                                intentA1C = AccountLoginActivity.A1C(this, strA00, string, zA02);
                            }
                            intentA1C = AccountLoginActivity.A1C(this, strA00, string, zA02);
                        }
                    }
                    C0M4 c0m43 = this.A01;
                    Preconditions.checkNotNull(c0m43);
                    C18N.A1I(C18P.A0V(c0m43), A07, false);
                    AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(this.A05), "AccountLoginActivityLaunched_start");
                    intentA1C.addFlags(65536);
                    AbstractC10200Or.A09(this, intentA1C);
                    this.A04 = true;
                }
            }
            i = -1568516401;
        }
        C0DX.A07(i, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-292122177);
        super.onStop();
        if (this.A04) {
            finish();
        }
        C0DX.A07(-663932020, iA00);
    }
}
