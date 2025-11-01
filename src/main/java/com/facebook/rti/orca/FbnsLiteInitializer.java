package com.facebook.rti.orca;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.push.fbns.ipc.FbnsAIDLRequest;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p000X.AbstractC07800Ch;
import p000X.AbstractC07930Cw;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C02M;
import p000X.C03Z;
import p000X.C063805w;
import p000X.C071709r;
import p000X.C07890Cs;
import p000X.C0DM;
import p000X.C0G3;
import p000X.C0G4;
import p000X.C0HU;
import p000X.C0M4;
import p000X.C0P4;
import p000X.C0P6;
import p000X.C0PV;
import p000X.C0Q7;
import p000X.C0Q9;
import p000X.C0QB;
import p000X.C0QD;
import p000X.C0QE;
import p000X.C0RG;
import p000X.C11S;
import p000X.C15Q;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C30851Pw;

/* loaded from: classes.dex */
public final class FbnsLiteInitializer {
    public FbnsLiteBroadcastReceiver A00;
    public int A01;
    public volatile boolean A08;
    public final C0G3 A04 = (C0G3) C272118f.A01(13);
    public final Context A02 = FbInjector.A00();
    public final C0M4 A05 = C272118f.A00(114698);
    public final C0M4 A03 = C272118f.A00(16414);
    public final C0P4 A07 = (C0P4) C272118f.A01(17);
    public final C0HU A06 = (C0HU) C272118f.A01(14);

    private void A03(FbUserSession fbUserSession) {
        Context context;
        String strA00;
        this.A08 = true;
        C0G3 c0g3 = this.A04;
        if (!c0g3.A03() || A00(fbUserSession) == null) {
            return;
        }
        if (C0G3.A01() && (strA00 = C0G4.A00((context = this.A02))) != null) {
            C0PV.A02(context, null, FbnsServiceDelegate.A05(strA00), "FbnsSuspendSwitch", strA00, "com.facebook.rti.intent.ACTION_FBNS_KILL_SWITCH_DISABLE_SERVICE", true);
        }
        if (!this.A07.A02(fbUserSession)) {
            A01();
            this.A08 = true;
            return;
        }
        if (c0g3.A04(fbUserSession)) {
            A01();
        } else {
            Context context2 = this.A02;
            ComponentName componentName = new ComponentName(context2, (Class<?>) FbnsLiteBroadcastReceiver.class);
            PackageManager packageManager = context2.getPackageManager();
            AnonymousClass066.A00(packageManager);
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
            componentName.getShortClassName();
            if (this.A00 == null && context2.getApplicationInfo().targetSdkVersion >= 24) {
                this.A00 = new FbnsLiteBroadcastReceiver();
                IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                if (context2.getApplicationInfo().targetSdkVersion >= 26) {
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                }
                C03Z.A00(this.A00, context2, intentFilter);
            }
        }
        this.A08 = false;
    }

    private void A01() {
        Context context = this.A02;
        ComponentName componentName = new ComponentName(context, (Class<?>) FbnsLiteBroadcastReceiver.class);
        PackageManager packageManager = context.getPackageManager();
        AnonymousClass066.A00(packageManager);
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
        componentName.getShortClassName();
        FbnsLiteBroadcastReceiver fbnsLiteBroadcastReceiver = this.A00;
        if (fbnsLiteBroadcastReceiver != null) {
            C071709r.A02.A07(fbnsLiteBroadcastReceiver, context);
            this.A00 = null;
        }
    }

    public static void A02(Context context, Bundle bundle) {
        C11S c11sAQE = AbstractC07930Cw.A00(context, ((C07890Cs) AbstractC07800Ch.A00).A02(), C0RG.A01).AQE();
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            try {
                C0Q7 c0q7 = (C0Q7) Enum.valueOf(C0Q7.class, strA0h);
                c0q7.mWrapper.A01(bundle, c11sAQE, c0q7.name(), c0q7.mPrefKey);
            } catch (IllegalArgumentException e) {
                C18960nH.A0K("FbnsClient", "aidlBundleKey: %s not exist in FbnsAIDLConstants", e, strA0h);
            }
        }
        c11sAQE.AGz();
    }

    private void A06(FbUserSession fbUserSession, boolean z) {
        int i = this.A04.A04(fbUserSession) ? 101 : 1;
        Object objA05 = AbstractC272018e.A05(66263);
        String strA00 = A00(fbUserSession);
        C0M4 c0m4 = this.A05;
        ((C30851Pw) c0m4.get()).A03();
        boolean z2 = objA05 == TriState.YES;
        Context context = this.A02;
        String strA03 = ((C30851Pw) c0m4.get()).A03();
        int i2 = this.A01;
        if (z2 || !(!C0DM.A00(context).A02)) {
            i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        }
        Integer numValueOf = Integer.valueOf(i);
        Bundle bundle = new Bundle();
        if (z2) {
            C0Q7.A01.A00(bundle, strA00);
        } else {
            C0Q7.A01.A00(bundle, "");
        }
        C0Q7.A03.A00(bundle, strA03);
        C0Q7.A02.A00(bundle, Boolean.valueOf(z2));
        C0Q7.A04.A00(bundle, Integer.valueOf(i2));
        C0Q7.A08.A00(bundle, numValueOf);
        if (z) {
            A02(context, bundle);
            return;
        }
        C0Q9 c0q9 = new C0Q9(context);
        int i3 = C0QB.SET_ANALYTICS_CONFIG.mOperationType;
        FbnsAIDLRequest fbnsAIDLRequest = new FbnsAIDLRequest(bundle);
        fbnsAIDLRequest.A00 = i3;
        c0q9.A05.submit(new C0QD(new FbnsAIDLRequest[]{fbnsAIDLRequest}[0], c0q9));
    }

    public static void A07(FbnsLiteInitializer fbnsLiteInitializer) throws PackageManager.NameNotFoundException, SecurityException {
        Context context = fbnsLiteInitializer.A02;
        boolean z = fbnsLiteInitializer.A08;
        Bundle bundle = new Bundle();
        C0Q7.A01.A00(bundle, "");
        C0Q7.A02.A00(bundle, false);
        if (z) {
            A02(context, bundle);
        } else {
            C0Q9 c0q9 = new C0Q9(context);
            int i = C0QB.SET_ANALYTICS_CONFIG.mOperationType;
            FbnsAIDLRequest fbnsAIDLRequest = new FbnsAIDLRequest(bundle);
            fbnsAIDLRequest.A00 = i;
            c0q9.A05.submit(new C0QD(new FbnsAIDLRequest[]{fbnsAIDLRequest}[0], c0q9));
        }
        fbnsLiteInitializer.A01();
        C0P6 c0p6 = fbnsLiteInitializer.A07.A01;
        c0p6.A00();
        Context context2 = c0p6.A00;
        C0PV.A00(context2);
        C11S c11sAQE = ((C07890Cs) AbstractC07800Ch.A00).A02().A00(context2, AbstractC10760Rg.A0Z("rti.mqtt.", AbstractC07930Cw.A01(C0RG.A04))).AQE();
        c11sAQE.AFF();
        c11sAQE.AGz();
    }

    public void A08(final FbUserSession fbUserSession) {
        ((Executor) this.A03.get()).execute(new Runnable() { // from class: X.15R
            public static final String __redex_internal_original_name = "FbnsLiteInitializer$2";

            @Override // java.lang.Runnable
            public void run() {
                this.A04(fbUserSession);
            }
        });
    }

    public /* synthetic */ void A09(FbUserSession fbUserSession) {
        C02M.A07("%s.init.run", "FbnsLiteInitializer", 833231006);
        try {
            this.A06.A00(new C15Q() { // from class: X.0Py
                @Override // p000X.C15Q
                public void Csz(FbUserSession fbUserSession2) {
                    this.A00.A04(fbUserSession2);
                }
            });
            Context context = this.A02;
            this.A01 = C063805w.A00(context);
            A04(fbUserSession);
            C24750yX.A0G(context, 0);
            try {
                C0QE.A00 = true;
                SharedPreferences sharedPreferencesA00 = C0QE.A00(context);
                C24750yX.A0F(sharedPreferencesA00);
                sharedPreferencesA00.edit().putBoolean("mqtt_service_nonsticky", true).apply();
            } catch (Exception e) {
                C18960nH.A0H("StickinessController", "Error updating Mqtt sticky bit in SP", e);
            }
            C02M.A00(1928909208);
        } catch (Throwable th) {
            C02M.A00(385781458);
            throw th;
        }
    }

    public static final String A00(FbUserSession fbUserSession) {
        if (fbUserSession.BYy()) {
            return null;
        }
        return fbUserSession.Ax0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(FbUserSession fbUserSession) {
        A03(fbUserSession);
        A06(fbUserSession, this.A08);
    }
}
