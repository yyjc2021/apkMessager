package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.2X6 */
/* loaded from: classes2.dex */
public final class C2X6 implements LifecycleEventObserver {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public final SharedPreferences A04;
    public final C2F5 A05;
    public final Context A06;
    public final Executor A07;

    public C2X6(Context context, C2F5 c2f5, Executor executor) {
        C24750yX.A0G(c2f5, 2);
        C24750yX.A0G(executor, 3);
        this.A06 = context;
        this.A05 = c2f5;
        this.A07 = executor;
        SharedPreferences sharedPreferences = context.getSharedPreferences("media_bank_storage_management_preferences", 0);
        C24750yX.A0C(sharedPreferences);
        this.A04 = sharedPreferences;
        this.A00 = -1L;
    }

    public static final void A00(C2X6 c2x6) {
        C2F5 c2f5 = c2x6.A05;
        boolean z = c2x6.A02;
        long j = c2x6.A00;
        Object obj = c2f5.A05.get();
        C24750yX.A0C(obj);
        C99394kc c99394kc = (C99394kc) AbstractC29061Hl.A06((AnonymousClass473) obj, 66374);
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        C24750yX.A0G(c99394kc, 2);
        if (z && c99394kc.A02) {
            C3IK c3ik = new C3IK(c2f5, qPLInstance, c99394kc.A01, j);
            long jCurrentTimeMillis = System.currentTimeMillis() - c2x6.A04.getLong("timestamp_last_mediabank_directory_traversal_ms", 0L);
            if (jCurrentTimeMillis >= c99394kc.A00 * 60000) {
                C70143Jm c70143Jm = c3ik.A03;
                long j2 = jCurrentTimeMillis / 60000;
                if (c70143Jm.A00 != -1) {
                    C18960nH.A0E("[MP] EvictionPolicyLoggerImpl", "logEvictionStart called before previous log was finished.");
                } else {
                    C08020Dh c08020Dh = AbstractC08010Dg.A00;
                    C24750yX.A0G(c08020Dh, 0);
                    int iA03 = c08020Dh.A03();
                    c70143Jm.A00 = iA03;
                    QuickPerformanceLogger quickPerformanceLogger = c70143Jm.A02;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerStart(c70143Jm.A01, iA03);
                    }
                    C70143Jm.A00(c70143Jm, Long.valueOf(j2), "time_since_last_eviction");
                }
                c70143Jm.A02("perform_mailbox_action_start");
                Executor executor = c2x6.A07;
                C3Ho c3Ho = new C3Ho(c2x6, c70143Jm, c3ik);
                C2F5 c2f52 = c3ik.A04;
                C3Hp c3Hp = new C3Hp(c3Ho, c3ik, executor);
                Object obj2 = c2f52.A05.get();
                C24750yX.A0C(obj2);
                C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06((AnonymousClass473) obj2, 16585);
                ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
                C24750yX.A0G(c4gj, 0);
                C22C c22c = new C22C(c4gj);
                C64182vV c64182vV = new C64182vV(c3Hp, 0);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c64182vV);
                if (interfaceExecutorC879147rA0P.CtE(new C56234Ryi(c22c, mailboxFutureImplA06, 3))) {
                    return;
                }
                mailboxFutureImplA06.cancel(false);
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        if (event.ordinal() == 3) {
            if (this.A03) {
                A00(this);
                return;
            }
            C2F5 c2f5 = this.A05;
            C99334kV c99334kV = new C99334kV(this);
            Object obj = c2f5.A05.get();
            C24750yX.A0C(obj);
            C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06((AnonymousClass473) obj, 16585);
            ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
            C24750yX.A0G(c4gj, 0);
            C99364kY c99364kY = new C99364kY(c4gj);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c99364kY.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new C56234Ryi(c99364kY, mailboxFutureImpl, 2))) {
                mailboxFutureImpl.cancel(false);
            }
            mailboxFutureImpl.addResultCallback(new C62232rt(c99334kV, 1));
        }
    }
}
