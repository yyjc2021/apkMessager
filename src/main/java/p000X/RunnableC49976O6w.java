package p000X;

import android.content.Intent;
import android.os.PowerManager;
import java.util.List;

/* renamed from: X.O6w */
/* loaded from: classes9.dex */
public final class RunnableC49976O6w implements Runnable {
    public static final String __redex_internal_original_name = "SystemAlarmDispatcher$1";
    public final /* synthetic */ C48920NdM A00;

    public RunnableC49976O6w(final C48920NdM this$0) {
        this.A00 = this$0;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48920NdM c48920NdM = this.A00;
        List list = c48920NdM.A0A;
        synchronized (list) {
            c48920NdM.A01 = (Intent) list.get(0);
        }
        Intent intent = c48920NdM.A01;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = c48920NdM.A01.getIntExtra("KEY_START_ID", 0);
            C101804pE.A01();
            String str = C48920NdM.A0B;
            PowerManager.WakeLock wakeLockA00 = AbstractC48474N6r.A00(c48920NdM.A00, AbstractC10760Rg.A0G(intExtra, action, " (", ")"));
            try {
                C101804pE.A01();
                C0HT.A00(wakeLockA00);
                c48920NdM.A06.A03(c48920NdM.A01, c48920NdM, intExtra);
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
