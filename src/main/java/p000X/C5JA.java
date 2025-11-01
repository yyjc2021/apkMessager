package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.fbpushtokencommon.ZRParams;
import com.facebook.push.registration.FacebookPushServerRegistrar$LocalBroadcastReceiver;
import com.instagram.common.notifications.push.intf.PushChannelType;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5JA */
/* loaded from: classes4.dex */
public final class C5JA extends AbstractC44847L8h implements CallerContextable {
    public static final String __redex_internal_original_name = "FacebookPushServerRegistrar";
    public final C1P4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final Context A0B;
    public final Context A0C;
    public final C0M4 A0D;

    public C5JA() {
        this.A0C = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = new C271918d(65947);
        this.A0A = new C271818c(65733);
        this.A08 = new C271918d(131801);
        this.A02 = new C271818c(49267);
        this.A01 = new C271818c(66244);
        this.A04 = new C271818c(131160);
        this.A07 = new C271818c(65663);
        this.A09 = new C271818c(16640);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0B = contextA00;
        this.A0D = new C27801Bb(contextA00, 131204);
        this.A06 = new C271818c(49264);
        this.A05 = new C271818c(16397);
        this.A00 = (C1P4) C272118f.A01(66302);
    }

    public static PendingIntent A00(FbUserSession fbUserSession, EnumC32161Yh enumC32161Yh, C5JA c5ja) {
        C072409y c072409y = new C072409y();
        Context context = c5ja.A0C;
        Intent intentA0E = C18N.A0E(context, FacebookPushServerRegistrar$LocalBroadcastReceiver.class);
        intentA0E.setAction(ECE.A00(463));
        intentA0E.putExtra("serviceType", enumC32161Yh.name());
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(C18M.A00(7), C1CL.A02(fbUserSession));
        intentA0E.putExtra("viewerContextBundle", bundleA0G);
        c072409y.A0C(intentA0E);
        return c072409y.A02(context, -1, 134217728);
    }

    public static PushChannelType A01(EnumC32161Yh enumC32161Yh) {
        switch (enumC32161Yh) {
            case ADM:
                return PushChannelType.A02;
            case NNA:
                return PushChannelType.A09;
            case FCM:
                return PushChannelType.A04;
            case GCM:
            case GCM_V3:
                return PushChannelType.A05;
            case FBNS:
            case FBNS_LITE:
                return PushChannelType.A03;
            default:
                return PushChannelType.A0A;
        }
    }

    public static void A02(FbUserSession fbUserSession, EnumC32161Yh enumC32161Yh, C5JA c5ja, long j) {
        long jA0D = C18P.A0D(c5ja.A04) + j;
        try {
            PendingIntent pendingIntentA00 = A00(fbUserSession, enumC32161Yh, c5ja);
            if (pendingIntentA00 != null) {
                ((C104884vo) c5ja.A01.get()).A00(1, jA0D, pendingIntentA00);
            }
        } catch (SecurityException e) {
            C18960nH.A0Q(__redex_internal_original_name, e, "Exception while setting an alarm");
        }
    }

    private void A03(EnumC32161Yh enumC32161Yh, C32171Yi c32171Yi) {
        ZRParams zRParamsA01 = ((C5HH) this.A06.get()).A01(enumC32161Yh);
        if (zRParamsA01 != null) {
            C48c c48cA0V = C18P.A0V(c32171Yi.A01);
            c48cA0V.CkF(c32171Yi.A02.A0F, C24750yX.A03(AnonymousClass001.A15().put("zr_is_free_mode", zRParamsA01.A03).put("zr_carrier_id", zRParamsA01.A01).put("zr_eligibility_hash", zRParamsA01.A02).put("zr_balance_state", zRParamsA01.A00)));
            c48cA0V.commit();
        }
    }

    @Override // p000X.AbstractC44847L8h
    public void A05(Bundle bundle, FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh, String str) {
        int iOrdinal = enumC32161Yh.ordinal();
        String strA0e = (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) ? AbstractC155687Op.A01 : (iOrdinal == 5 || iOrdinal == 6) ? AbstractC155687Op.A00 : C18O.A0e();
        ((C5HH) this.A06.get()).A02(fbUserSession, enumC32161Yh, EnumC44852L8n.ATTEMPT, __redex_internal_original_name, -1L);
        A02(fbUserSession, enumC32161Yh, this, 10800000L);
        C4G1 c4g1A00 = ((C32151Yg) this.A09.get()).A00(enumC32161Yh);
        C48c c48cA0V = C18P.A0V(this.A07);
        c48cA0V.CkB(c4g1A00.A0A, LocationComponentOptions.STALE_STATE_DELAY_MS);
        c48cA0V.commit();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.A0D.get()).newWakeLock(1, "register_wakelock");
        C0HQ.A02(wakeLockNewWakeLock, "register_wakelock");
        OG1 og1 = new OG1(bundle, wakeLockNewWakeLock, fbUserSession, interfaceC50466OUd, enumC32161Yh, this, strA0e, str);
        C0HT.A02(wakeLockNewWakeLock);
        wakeLockNewWakeLock.acquire(60000L);
        C0HQ.A01(wakeLockNewWakeLock, 60000L);
        C18N.A14(this.A05).execute(og1);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh) {
        Integer num;
        ZRParams zRParams;
        C0M4 c0m4 = this.A06;
        C32171Yi c32171YiA00 = ((C5HH) c0m4.get()).A00(enumC32161Yh);
        if (c32171YiA00.A0D()) {
            C0M4 c0m42 = c32171YiA00.A01;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
            C4G1 c4g1 = c32171YiA00.A02;
            String strBGI = fbSharedPreferencesA0Q.BGI(c4g1.A0D, "");
            c0m4.get();
            String str = ((FbUserSessionImpl) C1BN.A01()).A00;
            if ((AbstractC29281Ij.A0A(strBGI) && AbstractC29281Ij.A0A(str)) || strBGI.equals(str)) {
                if (C18P.A0D(this.A04) - C18O.A06(C18N.A0Q(c0m42), c4g1.A02) > 86400000 || c32171YiA00.A0B() || c32171YiA00.A0C() || c32171YiA00.A0E(fbUserSession)) {
                    num = C0RG.A01;
                } else {
                    if (((C5HH) c0m4.get()).A01(enumC32161Yh) != null) {
                        String strBGI2 = C18N.A0Q(c0m42).BGI(c4g1.A0F, "");
                        C24750yX.A0G(strBGI2, 0);
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(strBGI2);
                            zRParams = new ZRParams(jSONObjectA18.optBoolean("zr_is_free_mode"), AbstractC93734aB.A19("zr_carrier_id", jSONObjectA18), AbstractC93734aB.A19("zr_eligibility_hash", jSONObjectA18), AbstractC93734aB.A19("zr_balance_state", jSONObjectA18));
                        } catch (JSONException e) {
                            C18960nH.A0I("ZRParams", "Error while reading the ZR params json. Falling back to empty ZR params.", e);
                            zRParams = new ZRParams(false, "", "", "");
                        }
                        if (!r6.equals(zRParams)) {
                        }
                    }
                    num = C0RG.A00;
                }
            } else {
                num = C0RG.A0C;
            }
        } else {
            num = C0RG.A0N;
        }
        if (num.intValue() != 0) {
            A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh) {
        int i;
        int i2;
        C0M4 c0m4 = this.A06;
        C32171Yi c32171YiA00 = ((C5HH) c0m4.get()).A00(enumC32161Yh);
        C1P4 c1p4 = this.A00;
        if (c1p4 == null) {
            c32171YiA00.A08();
            A03(enumC32161Yh, c32171YiA00);
            A06(fbUserSession, interfaceC50466OUd, enumC32161Yh, (C5HH) c0m4.get());
            return;
        }
        c32171YiA00.A09();
        c32171YiA00.A08();
        A03(enumC32161Yh, c32171YiA00);
        EnumC32161Yh enumC32161Yh2 = EnumC32161Yh.FBNS;
        if (enumC32161Yh != enumC32161Yh2) {
            EnumC32161Yh enumC32161Yh3 = EnumC32161Yh.FBNS_LITE;
            i = R.id.jobscheduler_push_server_register_best_effort_service;
            if (enumC32161Yh == enumC32161Yh3) {
                i = R.id.jobscheduler_push_server_register_best_effort_fbns_service;
            }
        }
        C80853p2 c80853p2 = new C80853p2();
        String strName = enumC32161Yh.name();
        PersistableBundle persistableBundle = c80853p2.A00;
        persistableBundle.putString("serviceType", strName);
        persistableBundle.putInt("__VERSION_CODE", BuildConstants.A01());
        C1P4.A01(c1p4, c80853p2, i, 1, -1L, 2L, true);
        if (enumC32161Yh != enumC32161Yh2) {
            EnumC32161Yh enumC32161Yh4 = EnumC32161Yh.FBNS_LITE;
            i2 = R.id.jobscheduler_push_server_register_finish_notified_service;
            if (enumC32161Yh == enumC32161Yh4) {
                i2 = R.id.jobscheduler_push_server_register_finish_notified_fbns_service;
            }
        }
        C80853p2 c80853p22 = new C80853p2();
        PersistableBundle persistableBundle2 = c80853p22.A00;
        persistableBundle2.putString("serviceType", strName);
        persistableBundle2.putInt("__VERSION_CODE", BuildConstants.A01());
        C1P4.A01(c1p4, c80853p22, i2, 1, -1L, LocationComponentOptions.STALE_STATE_DELAY_MS, true);
    }

    public boolean A0A(EnumC32161Yh enumC32161Yh, String str, boolean z) {
        C1BN.A0B();
        C32171Yi c32171YiA00 = ((C5HH) this.A06.get()).A00(enumC32161Yh);
        String strA04 = c32171YiA00.A04();
        if (AbstractC29281Ij.A0A(strA04)) {
            return true;
        }
        ((C5J9) this.A02.get()).A02(AbstractC47341MgV.A00(C0RG.A01), strA04, enumC32161Yh.name());
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        OFU ofu = new OFU(enumC32161Yh, this, strA04, str, atomicBoolean);
        if (z) {
            C18N.A14(this.A05).execute(ofu);
        } else {
            ofu.run();
        }
        c32171YiA00.A09();
        return atomicBoolean.get();
    }
}
