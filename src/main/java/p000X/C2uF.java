package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.accountlogin.plugins.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation;
import com.facebook.messaging.chatheads.plugins.core.inboxlifecycle.InboxLifecycleImplementation;
import com.facebook.messaging.integrity.frx.proactivewarning.plugins.appstartup.inboxlifecycle.InboxLifecycleProactiveWarningExposureLogging;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.fragmenterrorhandler.FragmentErrorHandlerImplementation;
import com.facebook.messaging.neue.nux.acctlogin.AccountSSOAutoLoginCardFragment;
import com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.AndroidTNotificationPermissionPostPromptNuxActivity;
import com.facebook.messaging.notify.plugins.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation;
import com.facebook.messaging.prefetcher.plugins.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher;
import com.facebook.messaging.threadwarning.plugins.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.events.common.lifecycle.OnBeforeCreate;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreate;
import com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy;
import com.facebook.xapp.messaging.events.common.lifecycle.OnPause;
import com.facebook.xapp.messaging.events.common.lifecycle.OnResume;
import com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStart;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStop;
import com.google.common.collect.RegularImmutableSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2uF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2uF extends AbstractC90684La {

    /* renamed from: $t */
    public final int f235$t;
    public final Object A00;

    public C2uF(Object obj, int i) {
        this.f235$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
        if (this.f235$t == 0) {
            C24750yX.A0G(fragment, 0);
            C37891kN c37891kN = ((C37851kJ) this.A00).A00;
            if (c37891kN == null) {
                C24750yX.A0O("lifecycleInterface");
                throw C0RU.createAndThrow();
            }
            C37881kM c37881kM = c37891kN.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onActivityResult");
            try {
                if (C37881kM.A04(c37881kM)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.permissions.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation", "onActivityResult");
                    try {
                        try {
                            InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation = c37881kM.A09;
                            if (i == 1 && i2 == -1) {
                                String stringExtra = intent != null ? intent.getStringExtra(ECE.A00(641)) : null;
                                String strA00 = AbstractC44809L6o.A00(122);
                                if (!C24750yX.areEqual(stringExtra, strA00)) {
                                    Context context = inboxLifecycleNotificationsPermissionImplementation.A01;
                                    AbstractC10200Or.A09(context, C18N.A0E(context, AndroidTNotificationPermissionPostPromptNuxActivity.class));
                                } else if (C24750yX.areEqual(stringExtra, strA00)) {
                                    InboxLifecycleNotificationsPermissionImplementation.A00(inboxLifecycleNotificationsPermissionImplementation);
                                }
                            }
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f5 A[Catch: all -> 0x03f3, TRY_LEAVE, TryCatch #2 {all -> 0x03f3, blocks: (B:10:0x002a, B:12:0x0030, B:76:0x027b, B:155:0x03d9, B:158:0x03e4, B:159:0x03e7, B:77:0x027e, B:79:0x0282, B:99:0x02ec, B:142:0x03bc, B:100:0x02ef, B:102:0x02f5, B:104:0x030f, B:105:0x0312, B:107:0x0316, B:122:0x0358, B:149:0x03ca, B:123:0x035b, B:125:0x035f, B:127:0x039e, B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:153:0x03d7, B:103:0x02fd, B:126:0x0367, B:108:0x0320, B:110:0x0328, B:120:0x0347, B:121:0x0356, B:111:0x032d, B:113:0x0333, B:115:0x0337, B:116:0x033c, B:146:0x03c6, B:147:0x03c8, B:80:0x028c, B:82:0x0294, B:96:0x02dc, B:98:0x02ea, B:97:0x02e8, B:83:0x0299, B:85:0x029f, B:87:0x02a3, B:88:0x02a8, B:94:0x02d4, B:91:0x02ae, B:93:0x02d1, B:136:0x03b1, B:137:0x03b4, B:139:0x03b6, B:140:0x03ba), top: B:168:0x002a, inners: #3, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0316 A[Catch: all -> 0x03f3, TRY_LEAVE, TryCatch #2 {all -> 0x03f3, blocks: (B:10:0x002a, B:12:0x0030, B:76:0x027b, B:155:0x03d9, B:158:0x03e4, B:159:0x03e7, B:77:0x027e, B:79:0x0282, B:99:0x02ec, B:142:0x03bc, B:100:0x02ef, B:102:0x02f5, B:104:0x030f, B:105:0x0312, B:107:0x0316, B:122:0x0358, B:149:0x03ca, B:123:0x035b, B:125:0x035f, B:127:0x039e, B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:153:0x03d7, B:103:0x02fd, B:126:0x0367, B:108:0x0320, B:110:0x0328, B:120:0x0347, B:121:0x0356, B:111:0x032d, B:113:0x0333, B:115:0x0337, B:116:0x033c, B:146:0x03c6, B:147:0x03c8, B:80:0x028c, B:82:0x0294, B:96:0x02dc, B:98:0x02ea, B:97:0x02e8, B:83:0x0299, B:85:0x029f, B:87:0x02a3, B:88:0x02a8, B:94:0x02d4, B:91:0x02ae, B:93:0x02d1, B:136:0x03b1, B:137:0x03b4, B:139:0x03b6, B:140:0x03ba), top: B:168:0x002a, inners: #3, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035f A[Catch: all -> 0x03f3, TRY_LEAVE, TryCatch #2 {all -> 0x03f3, blocks: (B:10:0x002a, B:12:0x0030, B:76:0x027b, B:155:0x03d9, B:158:0x03e4, B:159:0x03e7, B:77:0x027e, B:79:0x0282, B:99:0x02ec, B:142:0x03bc, B:100:0x02ef, B:102:0x02f5, B:104:0x030f, B:105:0x0312, B:107:0x0316, B:122:0x0358, B:149:0x03ca, B:123:0x035b, B:125:0x035f, B:127:0x039e, B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:153:0x03d7, B:103:0x02fd, B:126:0x0367, B:108:0x0320, B:110:0x0328, B:120:0x0347, B:121:0x0356, B:111:0x032d, B:113:0x0333, B:115:0x0337, B:116:0x033c, B:146:0x03c6, B:147:0x03c8, B:80:0x028c, B:82:0x0294, B:96:0x02dc, B:98:0x02ea, B:97:0x02e8, B:83:0x0299, B:85:0x029f, B:87:0x02a3, B:88:0x02a8, B:94:0x02d4, B:91:0x02ae, B:93:0x02d1, B:136:0x03b1, B:137:0x03b4, B:139:0x03b6, B:140:0x03ba), top: B:168:0x002a, inners: #3, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4 A[Catch: Exception -> 0x03d6, all -> 0x03d8, TryCatch #5 {Exception -> 0x03d6, blocks: (B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:103:0x02fd, B:126:0x0367), top: B:171:0x0038, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b9 A[Catch: Exception -> 0x03d6, all -> 0x03d8, TryCatch #5 {Exception -> 0x03d6, blocks: (B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:103:0x02fd, B:126:0x0367), top: B:171:0x0038, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0219 A[Catch: Exception -> 0x03d6, all -> 0x03d8, TryCatch #5 {Exception -> 0x03d6, blocks: (B:13:0x0038, B:15:0x0042, B:20:0x0061, B:23:0x0066, B:34:0x00aa, B:35:0x00ad, B:37:0x00d4, B:38:0x00ed, B:40:0x00f3, B:41:0x010f, B:43:0x0119, B:45:0x0134, B:46:0x01a9, B:48:0x01b9, B:49:0x01c1, B:51:0x01e2, B:53:0x01e6, B:56:0x01f0, B:58:0x01f8, B:60:0x01fe, B:62:0x0219, B:132:0x03ad, B:63:0x0228, B:65:0x023f, B:67:0x0252, B:69:0x025e, B:71:0x0262, B:73:0x0268, B:75:0x0276, B:16:0x0051, B:26:0x006c, B:28:0x0074, B:29:0x0087, B:31:0x0097, B:33:0x00a3, B:103:0x02fd, B:126:0x0367), top: B:171:0x0038, outer: #3 }] */
    @Override // p000X.AbstractC90684La, p000X.C4GK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Boc(Bundle bundle, Fragment fragment) {
        long j;
        boolean zA0F;
        int i;
        Object obj;
        Object obj2;
        InterfaceC875945w interfaceC875945w;
        String str;
        boolean zA00;
        Boolean bool;
        Object obj3;
        boolean zBooleanValue;
        Boolean bool2;
        Object obj4;
        char c;
        String strA00;
        boolean z;
        boolean zA01;
        C37951kU c37951kU;
        FbUserSession fbUserSession;
        String str2;
        C37971kW c37971kW;
        DblLiteCredentials dblLiteCredentialsA01;
        C0M4 c0m4;
        DblLiteCredentials dblLiteCredentialsA012;
        String str3;
        String str4;
        DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister;
        if (this.f235$t == 0) {
            C37851kJ c37851kJ = (C37851kJ) this.A00;
            C37891kN c37891kN = c37851kJ.A00;
            if (c37891kN != null) {
                C37881kM c37881kM = c37891kN.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c37881kM.A0c;
                c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onCreate");
                try {
                    try {
                        if (C37881kM.A01(c37881kM)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.accountlogin.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation", "onCreate");
                            try {
                                SSOAutoLoginInboxLifecycleImplementation sSOAutoLoginInboxLifecycleImplementation = c37881kM.A00;
                                if (SSOAutoLoginInboxLifecycleImplementation.A01(sSOAutoLoginInboxLifecycleImplementation, SSOAutoLoginInboxLifecycleImplementation.A0E)) {
                                    zA01 = SSOAutoLoginInboxLifecycleImplementation.A01(sSOAutoLoginInboxLifecycleImplementation, SSOAutoLoginInboxLifecycleImplementation.A09);
                                    c = '\n';
                                    strA00 = AbstractC44809L6o.A00(266);
                                    z = false;
                                } else if (SSOAutoLoginInboxLifecycleImplementation.A01(sSOAutoLoginInboxLifecycleImplementation, SSOAutoLoginInboxLifecycleImplementation.A0B)) {
                                    c = '\f';
                                    strA00 = "oauth_auto_login_bottom_sheet";
                                    z = true;
                                    zA01 = false;
                                } else {
                                    C28051Cd c28051Cd = SSOAutoLoginInboxLifecycleImplementation.A0C;
                                    if (SSOAutoLoginInboxLifecycleImplementation.A01(sSOAutoLoginInboxLifecycleImplementation, c28051Cd)) {
                                        C18N.A1I(C273418w.A0A(sSOAutoLoginInboxLifecycleImplementation.A05), c28051Cd, false);
                                        SSOAutoLoginInboxLifecycleImplementation.A00(sSOAutoLoginInboxLifecycleImplementation, "oauth_auto_login_bottom_sheet", "switcher_add_account_", true, false);
                                    } else {
                                        C0M4 c0m42 = sSOAutoLoginInboxLifecycleImplementation.A03.A00;
                                        if (((C37931kS) c0m42.get()).A0B() || ((C37931kS) c0m42.get()).A0C()) {
                                            SSOAutoLoginInboxLifecycleImplementation.A00(sSOAutoLoginInboxLifecycleImplementation, "switcher_sso_auto_login_bottom_sheet", null, false, false);
                                        }
                                    }
                                    c37951kU = (C37951kU) C273418w.A0D(sSOAutoLoginInboxLifecycleImplementation.A07);
                                    Context context = sSOAutoLoginInboxLifecycleImplementation.A01;
                                    fbUserSession = sSOAutoLoginInboxLifecycleImplementation.A02;
                                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                                    str2 = fbUserSessionImpl.A00;
                                    if (!((C1Ed) C273418w.A0D(c37951kU.A02)).Ac4(2324154640934919063L)) {
                                        FbSharedPreferences fbSharedPreferencesA00 = C37951kU.A00(c37951kU);
                                        C28051Cd c28051Cd2 = AbstractC37941kT.A02;
                                        Set setKeySet = fbSharedPreferencesA00.AmS(c28051Cd2).keySet();
                                        C24750yX.A0C(setKeySet);
                                        ArrayList arrayListA1R = AnonymousClass177.A1R(setKeySet);
                                        Iterator it = setKeySet.iterator();
                                        while (it.hasNext()) {
                                            String strA01 = ((C4JC) it.next()).A01();
                                            C24750yX.A0C(strA01);
                                            String strA012 = c28051Cd2.A01();
                                            C24750yX.A0C(strA012);
                                            arrayListA1R.add(AbstractC18130li.A0D(strA012, strA01));
                                        }
                                        if (!AbstractC12100Xa.A0m(arrayListA1R).contains(str2)) {
                                            FbSharedPreferences fbSharedPreferencesA002 = C37951kU.A00(c37951kU);
                                            C28051Cd c28051Cd3 = AbstractC37961kV.A03;
                                            if (System.currentTimeMillis() - C18O.A06(fbSharedPreferencesA002, C18O.A0K(c28051Cd3, str2)) > 864000000) {
                                                C0BN c0bn = new C0BN();
                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                C48c c48cEdit = C37951kU.A00(c37951kU).edit();
                                                c48cEdit.CkB(C18O.A0K(c28051Cd3, str2), System.currentTimeMillis());
                                                c48cEdit.commit();
                                                C49933O4s c49933O4s = new C49933O4s(2, fbUserSession, c37951kU, context, mapA0w, c0bn);
                                                C64272ve c64272ve = (C64272ve) AbstractC272018e.A05(131649);
                                                String strA02 = ((C59362mL) c64272ve.A01.get()).A02();
                                                Bundle bundleA0G = C18N.A0G();
                                                bundleA0G.putString("account_id", fbUserSessionImpl.A02);
                                                bundleA0G.putString("machine_id", strA02);
                                                C1E6.A0C(c64272ve.A02, c49933O4s, C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, C64272ve.A03, (BlueServiceOperationFactory) c64272ve.A00.get(), "msgr_set_previously_authenticated_nonce", 1013793355), true));
                                            }
                                        }
                                    }
                                    C0M4 c0m43 = sSOAutoLoginInboxLifecycleImplementation.A06.A00;
                                    c37971kW = (C37971kW) c0m43.get();
                                    if (C37971kW.A04(fbUserSession, c37971kW, null)) {
                                        C37971kW.A03(c37971kW, str2);
                                        C37971kW.A01(context, fbUserSession, L8C.A07, c37971kW);
                                    }
                                    ((C37971kW) c0m43.get()).A08(fbUserSession, context);
                                    C39501np c39501np = (C39501np) C273418w.A0D(sSOAutoLoginInboxLifecycleImplementation.A04);
                                    dblLiteCredentialsA01 = ((C37981kX) C272118f.A01(16683)).A01(str2);
                                    if (dblLiteCredentialsA01 != null && (str4 = dblLiteCredentialsA01.nonce) != null && str4.length() != 0) {
                                        deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) C272118f.A01(16684);
                                        if (deviceBasedLoginSessionPersister.A06(str2) && deviceBasedLoginSessionPersister.A07(str2)) {
                                            if (C18P.A0P().now() - C18Q.A04(C272118f.A01(66309), str2) <= 604800000) {
                                                ((DeviceBasedLoginSessionPersister) C273418w.A0D(c39501np.A01)).A04(str2);
                                                C39501np.A00(fbUserSession, true);
                                            }
                                            C18P.A18(c1ye);
                                        }
                                    }
                                    c0m4 = c39501np.A00.A00;
                                    if (((C39511nr) c0m4.get()).A00.Ac4(18311940958936107L) && ((C39511nr) c0m4.get()).A00.Ac4(18311940959788086L) && (dblLiteCredentialsA012 = ((C37981kX) C272118f.A01(16683)).A01(str2)) != null && (str3 = dblLiteCredentialsA012.nonce) != null && str3.length() != 0 && !((DeviceBasedLoginSessionPersister) C273418w.A0D(c39501np.A01)).A07(str2)) {
                                        C39501np.A00(fbUserSession, false);
                                    }
                                    C18P.A18(c1ye);
                                }
                                if ((c & 2) != 0) {
                                    z = false;
                                }
                                if ((c & 4) != 0) {
                                    zA01 = false;
                                }
                                SSOAutoLoginInboxLifecycleImplementation.A00(sSOAutoLoginInboxLifecycleImplementation, strA00, null, z, zA01);
                                c37951kU = (C37951kU) C273418w.A0D(sSOAutoLoginInboxLifecycleImplementation.A07);
                                Context context2 = sSOAutoLoginInboxLifecycleImplementation.A01;
                                fbUserSession = sSOAutoLoginInboxLifecycleImplementation.A02;
                                FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) fbUserSession;
                                str2 = fbUserSessionImpl2.A00;
                                if (!((C1Ed) C273418w.A0D(c37951kU.A02)).Ac4(2324154640934919063L)) {
                                }
                                C0M4 c0m432 = sSOAutoLoginInboxLifecycleImplementation.A06.A00;
                                c37971kW = (C37971kW) c0m432.get();
                                if (C37971kW.A04(fbUserSession, c37971kW, null)) {
                                }
                                ((C37971kW) c0m432.get()).A08(fbUserSession, context2);
                                C39501np c39501np2 = (C39501np) C273418w.A0D(sSOAutoLoginInboxLifecycleImplementation.A04);
                                dblLiteCredentialsA01 = ((C37981kX) C272118f.A01(16683)).A01(str2);
                                if (dblLiteCredentialsA01 != null) {
                                    deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) C272118f.A01(16684);
                                    if (deviceBasedLoginSessionPersister.A06(str2)) {
                                        if (C18P.A0P().now() - C18Q.A04(C272118f.A01(66309), str2) <= 604800000) {
                                        }
                                        C18P.A18(c1ye);
                                    }
                                }
                                c0m4 = c39501np2.A00.A00;
                                if (((C39511nr) c0m4.get()).A00.Ac4(18311940958936107L)) {
                                    C39501np.A00(fbUserSession, false);
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (c37881kM.A0J == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A02("messaging.integrity.frx.proactivewarning.appstartup.inboxlifecycle.InboxLifecycleProactiveWarningExposureLogging");
                            try {
                                try {
                                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.integrity.frx.proactivewarning.plugins.appstartup.ProactiveWarningAppStartupPluginKillSwitch");
                                    if (boolBZU != null) {
                                        zBooleanValue = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        int i3 = AbstractC39521ns.A00;
                                        if (i3 != i2 || (bool2 = AbstractC39521ns.A01) == null) {
                                            if (AbstractC39521ns.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.integrity.frx.proactivewarning.appstartup.ProactiveWarningAppStartupPluginKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC272018e.A05(67134);
                                                        AbstractC39521ns.A01 = C18P.A0b(C1CO.A0A(C1BN.A02()), 36315060884678055L);
                                                        AbstractC39521ns.A00 = i2;
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            }
                                            zBooleanValue = AbstractC39521ns.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool2.booleanValue();
                                        }
                                    }
                                    if (zBooleanValue) {
                                        c37881kM.A04 = new InboxLifecycleProactiveWarningExposureLogging(c37881kM.A0a);
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c37881kM.A0J = obj4;
                                    C18P.A17(c1ye);
                                    obj = c37881kM.A0J;
                                    obj2 = C1Y5.A03;
                                    if (obj != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.integrity.frx.proactivewarning.appstartup.inboxlifecycle.InboxLifecycleProactiveWarningExposureLogging", "onCreate");
                                        ((MobileConfigUnsafeContext) C273418w.A09(c37881kM.A04.A01)).Ac4(36315060884678055L);
                                        C18P.A18(c1ye);
                                    }
                                    if (c37881kM.A0L == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A02("messaging.msys.errorhandler.errorhandler.fragmenterrorhandler.FragmentErrorHandlerImplementation");
                                        try {
                                            try {
                                                Boolean boolBZU2 = c37881kM.A0b.BZU("com.facebook.messaging.msys.errorhandler.plugins.errorhandler.MsysErrorhandlerErrorhandlerKillSwitch");
                                                if (boolBZU2 != null) {
                                                    zA00 = boolBZU2.booleanValue();
                                                } else {
                                                    int i4 = C1Y5.A00;
                                                    zA00 = (AbstractC39541nu.A00 != i4 || (bool = AbstractC39541nu.A01) == null) ? AbstractC39541nu.A00(c1ye, atomicIntegerA15, i4) : bool.booleanValue();
                                                }
                                                if (zA00) {
                                                    c37881kM.A06 = new FragmentErrorHandlerImplementation(c37881kM.A0Y, c37881kM.A0Z, c37881kM.A0a);
                                                    obj3 = C1Y5.A02;
                                                } else {
                                                    obj3 = obj2;
                                                }
                                                c37881kM.A0L = obj3;
                                                C18P.A17(c1ye);
                                            } catch (Exception e3) {
                                                c37881kM.A0L = obj2;
                                                throw e3;
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c37881kM.A0L != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.msys.errorhandler.errorhandler.fragmenterrorhandler.FragmentErrorHandlerImplementation", "onCreate");
                                        FragmentErrorHandlerImplementation fragmentErrorHandlerImplementation = c37881kM.A06;
                                        C0M4 c0m44 = fragmentErrorHandlerImplementation.A03.A00;
                                        c0m44.get();
                                        Context context3 = fragmentErrorHandlerImplementation.A00;
                                        FbUserSession fbUserSession2 = fragmentErrorHandlerImplementation.A02;
                                        C37741k8 c37741k8 = new C37741k8(fbUserSession2, context3);
                                        LifecycleOwner lifecycleOwner = fragmentErrorHandlerImplementation.A01;
                                        c37741k8.A00(lifecycleOwner);
                                        c0m44.get();
                                        C37741k8 c37741k82 = new C37741k8(fbUserSession2, context3);
                                        c37741k82.A01.A00(null, "INBOX").observe(lifecycleOwner, new ECN(new C61792r9(c37741k82, 12), 1));
                                        C18P.A18(c1ye);
                                    }
                                    c1ye.A00();
                                    interfaceC875945w = c37851kJ.A01;
                                    if (interfaceC875945w == null) {
                                        interfaceC875945w.Cjl(new OnCreate(bundle));
                                        return;
                                    }
                                    str = "publisher";
                                } catch (Exception e4) {
                                    c37881kM.A0J = C1Y5.A03;
                                    throw e4;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        } else {
                            obj = c37881kM.A0J;
                            obj2 = C1Y5.A03;
                            if (obj != obj2) {
                            }
                            if (c37881kM.A0L == null) {
                            }
                            if (c37881kM.A0L != obj2) {
                            }
                            c1ye.A00();
                            interfaceC875945w = c37851kJ.A01;
                            if (interfaceC875945w == null) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (!zA0F) {
                            throw th;
                        }
                        i = 820237276;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } catch (Throwable th3) {
                    c1ye.A00();
                    throw th3;
                }
            }
            str = "lifecycleInterface";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bom(Bundle bundle, View view, Fragment fragment) {
        if (this.f235$t == 0) {
            C24750yX.A0G(view, 1);
            C37891kN c37891kN = ((C37851kJ) this.A00).A00;
            if (c37891kN == null) {
                C24750yX.A0O("lifecycleInterface");
                throw C0RU.createAndThrow();
            }
            C37881kM c37881kM = c37891kN.A00.A00;
            C18N.A19();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onViewCreated");
            c1ye.A00();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void Bon(Fragment fragment) {
        if (this.f235$t == 0) {
            C37891kN c37891kN = ((C37851kJ) this.A00).A00;
            if (c37891kN == null) {
                C24750yX.A0O("lifecycleInterface");
                throw C0RU.createAndThrow();
            }
            C37881kM c37881kM = c37891kN.A00.A00;
            C18N.A19();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onDestroyView");
            c1ye.A00();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void BrU(Bundle bundle) {
        if (this.f235$t == 0) {
            InterfaceC875945w interfaceC875945w = ((C37851kJ) this.A00).A01;
            if (interfaceC875945w == null) {
                C24750yX.A0O("publisher");
                throw C0RU.createAndThrow();
            }
            interfaceC875945w.Cjl(OnBeforeCreate.A00);
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        String str;
        if (this.f235$t == 0) {
            C37851kJ c37851kJ = (C37851kJ) this.A00;
            C37891kN c37891kN = c37851kJ.A00;
            if (c37891kN == null) {
                str = "lifecycleInterface";
            } else {
                C37881kM c37881kM = c37891kN.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c37881kM.A0c;
                c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onDestroy");
                try {
                    if (C37881kM.A06(c37881kM)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onDestroy");
                        try {
                            try {
                                InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                                ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                                try {
                                    C21O c21o = (C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002);
                                    c21o.A0G = RegularImmutableSet.A05;
                                    C123605ro c123605ro = (C123605ro) c21o.A04.get();
                                    C0SN c0sn = c123605ro.A00;
                                    synchronized (c0sn) {
                                        c0sn.clear();
                                    }
                                    SparseArray sparseArray = ((C123615rp) C273418w.A0D(c123605ro.A02)).A00;
                                    synchronized (sparseArray) {
                                        sparseArray.clear();
                                    }
                                    if (c21o.A0E) {
                                        C0M4 c0m4 = c21o.A08.A00;
                                        C48152Ae c48152Ae = (C48152Ae) c0m4.get();
                                        ((C476427v) C273418w.A0D(c48152Ae.A01)).A02(c48152Ae);
                                        ((C48152Ae) c0m4.get()).A00 = null;
                                    }
                                    C0SN c0sn2 = c21o.A02;
                                    synchronized (c0sn2) {
                                        c0sn2.clear();
                                    }
                                    C0SN c0sn3 = c21o.A01;
                                    synchronized (c0sn3) {
                                        c0sn3.clear();
                                    }
                                    if (C18N.A1X(C1CO.A08(), 36322598551899282L)) {
                                        ((C21S) c21o.A06.get()).A00(c21o.A00, null, true);
                                    }
                                    if (reqContextA04 != null) {
                                        reqContextA04.close();
                                    }
                                } finally {
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                    c1ye.A00();
                    InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                    if (interfaceC875945w != null) {
                        interfaceC875945w.Cjl(OnDestroy.A00);
                        return;
                    }
                    str = "publisher";
                } catch (Throwable th) {
                    c1ye.A00();
                    throw th;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CJL(Fragment fragment) {
        String str;
        if (this.f235$t != 0) {
            C44701xn c44701xn = (C44701xn) this.A00;
            if (c44701xn.A00 != 0) {
                C44701xn.A00(c44701xn.A01, c44701xn, 0);
                return;
            }
            return;
        }
        C37851kJ c37851kJ = (C37851kJ) this.A00;
        C37891kN c37891kN = c37851kJ.A00;
        if (c37891kN == null) {
            str = "lifecycleInterface";
        } else {
            C37881kM c37881kM = c37891kN.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onPause");
            try {
                try {
                    if (C37881kM.A06(c37881kM)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onPause");
                        try {
                            InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                            ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                            try {
                                C21O c21o = (C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002);
                                if (c21o.A0E) {
                                    C0M4 c0m4 = c21o.A08.A00;
                                    C48152Ae c48152Ae = (C48152Ae) c0m4.get();
                                    ((C476427v) C273418w.A0D(c48152Ae.A01)).A02(c48152Ae);
                                    ((C48152Ae) c0m4.get()).A00 = null;
                                }
                                if (C18N.A1X(C1CO.A08(), 36322598551899282L)) {
                                    ((C21S) c21o.A06.get()).A00(c21o.A00, null, true);
                                }
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                C18P.A18(c1ye);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(reqContextA04, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C37881kM.A05(c37881kM)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.notify.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation", "onPause");
                        InboxLifecycleClearNotificationImplementation inboxLifecycleClearNotificationImplementation = c37881kM.A0A;
                        C21Z c21z = (C21Z) C273418w.A0D(inboxLifecycleClearNotificationImplementation.A01);
                        FbUserSession fbUserSession = inboxLifecycleClearNotificationImplementation.A00;
                        ScheduledFuture scheduledFuture = c21z.A00;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                            ((C45E) AbstractC272018e.A08(null, c21z.A01.A00.A00, 66317)).AFJ(fbUserSession, "InboxFragmentOnPause");
                            c21z.A00 = null;
                        }
                    }
                    if (C37881kM.A04(c37881kM)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.notify.permissions.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation", "onPause");
                    }
                    c1ye.A00();
                    InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                    if (interfaceC875945w != null) {
                        interfaceC875945w.Cjl(OnPause.A00);
                        return;
                    }
                    str = "publisher";
                } finally {
                    C18P.A18(c1ye);
                }
            } catch (Throwable th3) {
                c1ye.A00();
                throw th3;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        long j;
        int i;
        String str;
        Runnable runnable;
        boolean zBooleanValue;
        Object obj;
        if (this.f235$t == 0) {
            C37851kJ c37851kJ = (C37851kJ) this.A00;
            C37891kN c37891kN = c37851kJ.A00;
            if (c37891kN == null) {
                str = "lifecycleInterface";
            } else {
                C37881kM c37881kM = c37891kN.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c37881kM.A0c;
                c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onResume");
                try {
                    try {
                        if (C37881kM.A01(c37881kM)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.accountlogin.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation", "onResume");
                            try {
                                SSOAutoLoginInboxLifecycleImplementation sSOAutoLoginInboxLifecycleImplementation = c37881kM.A00;
                                Context context = c37881kM.A0Y;
                                C24750yX.A0G(context, 0);
                                C0M4 c0m4 = sSOAutoLoginInboxLifecycleImplementation.A05.A00;
                                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                C28051Cd c28051Cd = SSOAutoLoginInboxLifecycleImplementation.A0A;
                                String strBGH = fbSharedPreferencesA0R.BGH(c28051Cd);
                                String strLocaleSafe = "";
                                if (strBGH == null) {
                                    strBGH = "";
                                }
                                if (!AbstractC18130li.A0Q(strBGH)) {
                                    List listA0N = AbstractC18130li.A0N(strBGH, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                    if (!listA0N.isEmpty() && listA0N.size() == 2) {
                                        Uri uriA04 = null;
                                        try {
                                            uriA04 = C0C4.A04(AbstractC10760Rg.A0Z(C18N.A0w(listA0N, 0).equals("groupthreadfbid") ? "fb-messenger://groupthreadfbid/" : "fb-messenger://user/", C18N.A0w(listA0N, 1)));
                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                        }
                                        AbstractC10200Or.A09(context, new Intent("android.intent.action.VIEW", uriA04));
                                        C48c c48cA0U = C18P.A0U(c0m4);
                                        c48cA0U.Co4(c28051Cd);
                                        c48cA0U.commit();
                                    }
                                    C18P.A18(c1ye);
                                }
                                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
                                C28051Cd c28051Cd2 = SSOAutoLoginInboxLifecycleImplementation.A0F;
                                String strBGH2 = fbSharedPreferencesA0R2.BGH(c28051Cd2);
                                if (strBGH2 == null) {
                                    strBGH2 = "";
                                }
                                if (!AbstractC18130li.A0Q(strBGH2)) {
                                    List listA0N2 = AbstractC18130li.A0N(strBGH2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                    if (!listA0N2.isEmpty()) {
                                        int size = listA0N2.size();
                                        if (size == 1) {
                                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fb-messenger://share/?link=%s&restricted_access=%s&is_group=%s&author_name=%s", listA0N2.get(0), ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT, "");
                                        } else if (size == 2) {
                                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fb-messenger://share/?link=%s&restricted_access=%s&is_group=%s&author_name=%s", listA0N2.get(0), listA0N2.get(1), ConstantsKt.CAMERA_ID_BACK, "");
                                        } else if (size == 3) {
                                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fb-messenger://share/?link=%s&restricted_access=%s&is_group=%s&author_name=%s", listA0N2.get(0), listA0N2.get(1), ConstantsKt.CAMERA_ID_FRONT, listA0N2.get(2));
                                        }
                                        Uri uriA042 = null;
                                        try {
                                            uriA042 = C0C4.A04(strLocaleSafe);
                                        } catch (SecurityException | UnsupportedOperationException unused2) {
                                        }
                                        AbstractC10200Or.A09(context, new Intent("android.intent.action.VIEW", uriA042));
                                        C48c c48cA0U2 = C18P.A0U(c0m4);
                                        c48cA0U2.Co4(c28051Cd2);
                                        c48cA0U2.commit();
                                    }
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (C37881kM.A06(c37881kM)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onResume");
                            InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                            ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                            try {
                                C21O c21o = (C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002);
                                if (c21o.A0E) {
                                    C0M4 c0m42 = c21o.A08.A00;
                                    ((C48152Ae) c0m42.get()).A00 = c21o.A0B;
                                    C48152Ae c48152Ae = (C48152Ae) c0m42.get();
                                    ((C476427v) C273418w.A0D(c48152Ae.A01)).A01(c48152Ae);
                                }
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                C18P.A18(c1ye);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(reqContextA04, th);
                                    throw th2;
                                }
                            }
                        }
                        if (c37881kM.A0I == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A02("messaging.chatheads.core.inboxlifecycle.InboxLifecycleImplementation");
                            try {
                                try {
                                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.chatheads.plugins.core.ChatheadsCoreKillSwitch");
                                    if (boolBZU != null) {
                                        zBooleanValue = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        Boolean boolA00 = AbstractC48172Ag.A00(i2);
                                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC48172Ag.A01(c1ye, atomicIntegerA15, i2);
                                    }
                                    if (zBooleanValue) {
                                        c37881kM.A02 = new InboxLifecycleImplementation();
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    c37881kM.A0I = obj;
                                    C18P.A17(c1ye);
                                } catch (Exception e2) {
                                    c37881kM.A0I = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c37881kM.A0I != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.chatheads.core.inboxlifecycle.InboxLifecycleImplementation", "onResume");
                            C48192Aj c48192Aj = (C48192Aj) C273418w.A0D(c37881kM.A02.A00);
                            if (C48192Aj.A03(c48192Aj) && (runnable = c48192Aj.A00) != null) {
                                runnable.run();
                            }
                            c48192Aj.A00 = null;
                            C18P.A18(c1ye);
                        }
                        if (C37881kM.A08(c37881kM)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadwarning.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation", "onResume");
                            ThreadWarningInboxLifecycleImplementation threadWarningInboxLifecycleImplementation = c37881kM.A0F;
                            if (threadWarningInboxLifecycleImplementation.A00) {
                                ThreadWarningInboxLifecycleImplementation.A00(threadWarningInboxLifecycleImplementation.A01, threadWarningInboxLifecycleImplementation.A02, threadWarningInboxLifecycleImplementation);
                            }
                            C18P.A18(c1ye);
                        }
                        c1ye.A00();
                        InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                        if (interfaceC875945w != null) {
                            interfaceC875945w.Cjl(OnResume.A00);
                            return;
                        }
                        str = "publisher";
                    } catch (Throwable th4) {
                        th = th4;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } catch (Throwable th5) {
                    c1ye.A00();
                    throw th5;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CRM(Bundle bundle, Fragment fragment) {
        if (this.f235$t == 0) {
            C24750yX.A0G(bundle, 1);
            InterfaceC875945w interfaceC875945w = ((C37851kJ) this.A00).A01;
            if (interfaceC875945w == null) {
                C24750yX.A0O("publisher");
                throw C0RU.createAndThrow();
            }
            interfaceC875945w.Cjl(new OnSaveInstanceState(bundle));
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        String str;
        if (this.f235$t == 0) {
            C37851kJ c37851kJ = (C37851kJ) this.A00;
            C37891kN c37891kN = c37851kJ.A00;
            if (c37891kN == null) {
                str = "lifecycleInterface";
            } else {
                C37881kM c37881kM = c37891kN.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c37881kM.A0c;
                c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onStart");
                try {
                    if (C37881kM.A01(c37881kM)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.accountlogin.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation", "onStart");
                        try {
                            try {
                                SSOAutoLoginInboxLifecycleImplementation sSOAutoLoginInboxLifecycleImplementation = c37881kM.A00;
                                AccountSSOAutoLoginCardFragment accountSSOAutoLoginCardFragment = sSOAutoLoginInboxLifecycleImplementation.A00;
                                if (accountSSOAutoLoginCardFragment != null && SSOAutoLoginInboxLifecycleImplementation.A01(sSOAutoLoginInboxLifecycleImplementation, SSOAutoLoginInboxLifecycleImplementation.A0D)) {
                                    accountSSOAutoLoginCardFragment.A0z();
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                    c1ye.A00();
                    InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                    if (interfaceC875945w != null) {
                        interfaceC875945w.Cjl(OnStart.A00);
                        return;
                    }
                    str = "publisher";
                } catch (Throwable th) {
                    c1ye.A00();
                    throw th;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        String str;
        if (this.f235$t == 0) {
            C37851kJ c37851kJ = (C37851kJ) this.A00;
            C37891kN c37891kN = c37851kJ.A00;
            if (c37891kN == null) {
                str = "lifecycleInterface";
            } else {
                C37881kM c37881kM = c37891kN.A00.A00;
                C18N.A19();
                C1YE c1ye = c37881kM.A0c;
                c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onStop");
                c1ye.A00();
                InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                if (interfaceC875945w != null) {
                    interfaceC875945w.Cjl(OnStop.A00);
                    return;
                }
                str = "publisher";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
