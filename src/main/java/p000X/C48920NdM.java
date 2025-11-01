package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.NdM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48920NdM implements OSg {
    public static final String A0B = C101804pE.A00("SystemAlarmDispatcher");
    public Context A00;
    public Intent A01;
    public C102684qn A02;
    public OZY A03;
    public InterfaceC161897hr A04;
    public C101914pP A05;
    public C48921NdN A06;
    public ORD A07;
    public N03 A08;
    public InterfaceC161337gx A09;
    public List A0A;

    public static void A00() {
        if (AbstractC36437HSs.A15() != Thread.currentThread()) {
            throw AnonymousClass001.A0P("Needs to be invoked on the main thread.");
        }
    }

    public static void A01(C48920NdM c48920NdM) {
        A00();
        PowerManager.WakeLock wakeLockA00 = AbstractC48474N6r.A00(c48920NdM.A00, "ProcessCommand");
        try {
            C0HT.A00(wakeLockA00);
            InterfaceC161337gx interfaceC161337gx = c48920NdM.A05.A06;
            ((C102044pc) interfaceC161337gx).A01.execute(new RunnableC49976O6w(c48920NdM));
        } finally {
            C0HT.A01(wakeLockA00);
        }
    }

    public void A02(final Intent intent, final int startId) {
        C101804pE.A01();
        String str = A0B;
        A00();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C101804pE.A01();
            Log.w(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            A00();
            List list = this.A0A;
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AnonymousClass001.A1W("ACTION_CONSTRAINTS_CHANGED", (Intent) it.next())) {
                        return;
                    }
                }
            }
        }
        intent.putExtra("KEY_START_ID", startId);
        List list2 = this.A0A;
        synchronized (list2) {
            boolean zIsEmpty = list2.isEmpty();
            list2.add(intent);
            if (zIsEmpty) {
                A01(this);
            }
        }
    }

    @Override // p000X.OSg
    public void C3u(C103674t1 id, boolean needsReschedule) {
        Executor executor = ((C102044pc) this.A09).A02;
        Intent intentA0E = C18N.A0E(this.A00, SystemAlarmService.class);
        intentA0E.setAction("ACTION_EXECUTION_COMPLETED");
        intentA0E.putExtra("KEY_NEEDS_RESCHEDULE", needsReschedule);
        C48921NdN.A02(intentA0E, id);
        OGF.A00(intentA0E, this, executor, 0);
    }
}
