package p000X;

import android.app.ListActivity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.keyguard.KeyguardPendingIntentActivity;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata.ThreadSettingsMuteData;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata.RestrictThreadSettingsData;
import com.facebook.messenger.app.MessengerInstacrashLoopBugReportService;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.SecurityMessengerPayPreferences;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LAW implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f2678$t;
    public final Object A00;

    public LAW(Object obj, int i) {
        this.f2678$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA00;
        int i;
        switch (this.f2678$t) {
            case 0:
                iA00 = C0D8.A00(-201740631);
                ((C46828MRt) this.A00).A01 = null;
                i = 283975042;
                break;
            case 1:
                iA00 = C0D8.A00(-1835771641);
                if (!c0nl.isInitialStickyBroadcast()) {
                    C44876L9q c44876L9q = (C44876L9q) this.A00;
                    IntentFilter intentFilter = C44876L9q.A02;
                    c44876L9q.A00 = intent;
                }
                i = 1798380299;
                break;
            case 2:
                iA00 = C0D8.A00(998490839);
                KeyguardPendingIntentActivity.A1A((KeyguardPendingIntentActivity) this.A00);
                i = 1967024385;
                break;
            case 3:
                iA00 = C0D8.A00(178778701);
                ReqContext reqContextA04 = C03H.A04("AdaptiveNetworkInfoMap", 0);
                try {
                    C48370N0n c48370N0n = (C48370N0n) this.A00;
                    String strA0G = c48370N0n.A05.A0G();
                    if (strA0G == null || strA0G.isEmpty()) {
                        strA0G = "unknown_network";
                    }
                    c48370N0n.A02.A03(strA0G);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = 84112153;
                    break;
                } catch (Throwable th) {
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    C0D8.A01(-1875719894, iA00);
                    throw th;
                }
                break;
            case 4:
                iA00 = C0D8.A00(-1019576186);
                ThreadSettingsMuteData.A00((ThreadSettingsMuteData) this.A00);
                i = -431964419;
                break;
            case 5:
                iA00 = C0D8.A00(-616934931);
                C24750yX.A0G(intent, 1);
                Bundle extras = intent.getExtras();
                if (C24750yX.areEqual(extras != null ? extras.get(C18M.A00(1064)) : null, ECE.A00(370))) {
                    ((OTw) this.A00).DFw(AbstractC464322m.A04, C0RG.A1G, null);
                }
                i = 253789935;
                break;
            case 6:
                iA00 = C0D8.A00(-310850467);
                RestrictThreadSettingsData restrictThreadSettingsData = (RestrictThreadSettingsData) this.A00;
                restrictThreadSettingsData.A04.A00(RestrictThreadSettingsData.A00(restrictThreadSettingsData), null);
                i = -954663579;
                break;
            case 7:
                iA00 = C0D8.A00(-960274698);
                MessengerInstacrashLoopBugReportService messengerInstacrashLoopBugReportService = (MessengerInstacrashLoopBugReportService) this.A00;
                C28291Dn c28291Dn = messengerInstacrashLoopBugReportService.A00;
                Preconditions.checkNotNull(c28291Dn);
                c28291Dn.A01(messengerInstacrashLoopBugReportService.A02);
                messengerInstacrashLoopBugReportService.A01.AUo();
                i = 37832377;
                break;
            case 8:
                iA00 = C0D8.A00(-1049145627);
                LSp lSp = (LSp) this.A00;
                if (!AbstractC85763z2.A02(lSp.A04)) {
                    NjG njGA0i = AbstractC44812L6r.A0i();
                    FbUserSession fbUserSession = lSp.A00;
                    AnonymousClass066.A00(fbUserSession);
                    C2AH c2ahA01 = njGA0i.A01(fbUserSession);
                    lSp.A04 = c2ahA01;
                    C1E6.A0E(LFk.A00(lSp, 31), c2ahA01, lSp.A05);
                }
                i = -322896750;
                break;
            case 9:
                iA00 = C0D8.A00(1335364143);
                AbstractC48678NGv.A01(((NxS) this.A00).A04);
                i = 772790188;
                break;
            case 10:
                iA00 = C0D8.A00(-113490981);
                ((M2X) this.A00).A04.A00(intent.getBooleanExtra("extra_payment_account_enabled_status", true));
                i = -278708270;
                break;
            case 11:
                iA00 = C0D8.A00(338116727);
                PaymentsPreferenceActivity.A05(((PaymentMethodsMessengerPayPreferences) this.A00).A06.A00);
                i = -20307662;
                break;
            case 12:
                iA00 = C0D8.A00(-737893805);
                PaymentsPreferenceActivity paymentsPreferenceActivity = (PaymentsPreferenceActivity) this.A00;
                if (!paymentsPreferenceActivity.A0C.DLU() && paymentsPreferenceActivity.A0C.isConnected()) {
                    PaymentsPreferenceActivity.A05(paymentsPreferenceActivity);
                }
                i = 180259784;
                break;
            case 13:
                iA00 = C0D8.A00(-111531702);
                PaymentsPreferenceActivity.A05(((M2Z) this.A00).A04.A00);
                i = -1829820416;
                break;
            case 14:
                iA00 = C0D8.A00(-287030653);
                PaymentsPreferenceActivity.A05(((SecurityMessengerPayPreferences) this.A00).A04.A00);
                i = 1407856362;
                break;
            case 15:
                iA00 = C0D8.A00(-1224826963);
                M2Y m2y = (M2Y) this.A00;
                int preferenceCount = m2y.A00.getPreferenceCount();
                int i2 = 0;
                while (true) {
                    if (i2 < preferenceCount) {
                        if ((m2y.A00.getPreference(i2) instanceof C44992LId) && ((PaymentTransaction) ((C44992LId) m2y.A00.getPreference(i2)).A02).A0B.equals(String.valueOf(intent.getLongExtra("extra_transfer_id", 0L)))) {
                            PaymentsPreferenceActivity.A05(m2y.A04.A00);
                        } else {
                            i2++;
                        }
                    }
                }
                i = -463850491;
                break;
            case 16:
                iA00 = C0D8.A00(59527485);
                PaymentsPreferenceActivity.A05(((M2Y) this.A00).A04.A00);
                i = 1738274879;
                break;
            case 17:
                iA00 = C0D8.A00(-1993962516);
                C45148LTc c45148LTc = (C45148LTc) this.A00;
                c45148LTc.A05.AEA();
                C45148LTc.A03(c45148LTc);
                i = -548463129;
                break;
            case 18:
                iA00 = C0D8.A00(312033160);
                NOk nOk = (NOk) this.A00;
                Map map = NOk.A0M;
                nOk.A0J = true;
                C4EB c4eb = nOk.A05;
                if (c4eb != null) {
                    c4eb.DGl();
                }
                i = -1110952517;
                break;
            case 19:
                iA00 = C0D8.A00(2083905488);
                FBReliableMediaMonitor fBReliableMediaMonitor = (FBReliableMediaMonitor) this.A00;
                FBReliableMediaMonitor.A00(((FbNetworkManager) C273418w.A0D(fBReliableMediaMonitor.A03)).A0A(), fBReliableMediaMonitor);
                i = 1853429974;
                break;
            default:
                LIj lIj = (LIj) this.A00;
                LIj.A00(lIj);
                ((ListActivity) lIj.getContext()).getListView().invalidate();
                return;
        }
        C0D8.A01(i, iA00);
    }
}
