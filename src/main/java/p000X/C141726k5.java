package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.C0378x2b642b19;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet.SafetyInterventionBottomSheetFragment;

/* renamed from: X.6k5 */
/* loaded from: classes4.dex */
public final class C141726k5 {
    public static final Capabilities A0C = Capabilities.A02;
    public ThreadSummary A01;
    public C166577qU A02;
    public final C273418w A04;
    public final C273418w A06;
    public final C273418w A07;
    public final Context A09;
    public final C0X0 A0A;
    public final FbUserSession A0B;
    public final C273418w A05 = C273318u.A00(99693);
    public final C273418w A03 = C273318u.A00(66609);
    public long A00 = -1;
    public final AbstractC63362tn A08 = new EDF(this);

    public C141726k5(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        this.A09 = context;
        this.A0B = fbUserSession;
        this.A0A = c0x0;
        this.A07 = C273318u.A01(context, 99300);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 16751);
    }

    public static final void A00(C141726k5 c141726k5, Capabilities capabilities) {
        c141726k5.A03.A00.get();
        C166577qU c166577qU = new C166577qU(c141726k5.A0B, c141726k5.A09);
        c141726k5.A02 = c166577qU;
        long j = c141726k5.A00;
        ThreadSummary threadSummary = c141726k5.A01;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            C186298pl c186298pl = new C186298pl(j, threadKey.A15() ? threadSummary.A1Y : threadKey.A1T() ? Long.valueOf(threadKey.A0x()) : null, 4);
            C0X0 c0x0 = c141726k5.A0A;
            ThreadSummary threadSummary2 = c141726k5.A01;
            if (threadSummary2 != null) {
                EnumC28011By enumC28011By = threadSummary2.A0c;
                boolean z = false;
                if (enumC28011By != null && enumC28011By.A03()) {
                    z = true;
                }
                Capabilities capabilities2 = threadSummary2.A13;
                C7rO c7rO = C7rO.A01;
                ThreadKey threadKey2 = threadSummary2.A0i;
                C24750yX.A0C(threadKey2);
                int iA00 = C5OR.A00(threadKey2);
                C02M.A05("SafetyInterventionsApiManager.fetchInterventionsAndEvaluateForThread", 119017610);
                try {
                    String string = AbstractC066106z.A00().toString();
                    C24750yX.A0C(string);
                    C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) ((InterfaceC12540aG) ((C7s6) c166577qU.A07.A00.get()).A00.A00.get()), C1OD.A02, "safety_intervention_platform_triggered"), 208);
                    if (c56332fO.A00.isSampled()) {
                        c56332fO.A0C("client_session_id", string);
                        c56332fO.A0B("other_user_id", Long.valueOf(c186298pl.A00));
                        c56332fO.A08(c7rO, "safety_intervention_platform_trigger_source");
                        c56332fO.A0C("thread_id", String.valueOf((Long) c186298pl.A01));
                        c56332fO.A08(C7s6.A00(iA00), "thread_type");
                        c56332fO.Beo();
                    }
                    c166577qU.A00 = AbstractC42681u7.A02(null, null, new C0378x2b642b19(c0x0, c186298pl, capabilities2, capabilities, c166577qU, string, null, iA00, z), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                    C02M.A00(-474291768);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-416936222);
                    throw th;
                }
            }
        }
        C24750yX.A0O("threadSummary");
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        ((C23K) this.A06.A00.get()).A01(this.A08);
        this.A00 = -1L;
        C166577qU c166577qU = this.A02;
        if (c166577qU != null) {
            C0X0 c0x0 = this.A0A;
            InterfaceC880948m interfaceC880948m = c166577qU.A00;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c166577qU.A00 = null;
            Fragment fragmentA0a = c0x0 != null ? c0x0.A0a("SafetyInterventionBottomSheet") : null;
            if (fragmentA0a instanceof SafetyInterventionBottomSheetFragment) {
                ((C09Z) fragmentA0a).A10();
            }
        }
        this.A02 = null;
    }

    public final void A02(ThreadKey threadKey) {
        int i;
        C02M.A05("SafetyInterventionsLauncher.maybeLaunchSafetyInterventions", -1832113904);
        try {
            this.A05.A00.get();
            if (ThreadKey.A0q(threadKey) || ThreadKey.A0W(threadKey) || ThreadKey.A0o(threadKey)) {
                AbstractC42681u7.A02(null, null, new C186498q8(this, threadKey, (InterfaceC09350Kg) null, 5, 42), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                i = 816741276;
            } else {
                i = 197886950;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-185982247);
            throw th;
        }
    }
}
