package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.delayedworker.DelayedWorkerExecutionTimeManager;
import com.facebook.delayedworker.DelayedWorkerService;
import com.facebook.delayedworker.DelayedWorkerServiceReceiver;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4vn */
/* loaded from: classes4.dex */
public final class C104874vn {
    public final Context A00;
    public final C104884vo A01;
    public final C0M4 A02;
    public final InterfaceC17960lN A03;

    public C104874vn() {
        Context contextA00 = FbInjector.A00();
        C271818c c271818cA00 = C271818c.A00(49599);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C104884vo c104884vo = (C104884vo) C272118f.A01(66244);
        this.A00 = contextA00;
        this.A02 = c271818cA00;
        this.A03 = interfaceC17960lN;
        this.A01 = c104884vo;
    }

    private Intent A00(Class cls, boolean z) {
        Intent intent = new Intent(this.A00, (Class<?>) DelayedWorkerServiceReceiver.class);
        String name = cls.getName();
        Uri.Builder builder = new Uri.Builder();
        builder.authority(DelayedWorkerService.A02).appendQueryParameter("class", name);
        if (z) {
            builder.appendQueryParameter("last", Boolean.toString(true));
        }
        intent.setData(builder.build());
        intent.setAction(C104894vt.A00("FOR_DELAYED_WORKER_SERVICE"));
        return intent;
    }

    public void A01(Class cls, long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L("Delay can't be a negative number");
        }
        long jConvert = TimeUnit.MILLISECONDS.convert(j, TimeUnit.SECONDS);
        long jNow = this.A03.now();
        C0M4 c0m4 = this.A02;
        DelayedWorkerExecutionTimeManager delayedWorkerExecutionTimeManager = (DelayedWorkerExecutionTimeManager) c0m4.get();
        C28051Cd c28051Cd = DelayedWorkerExecutionTimeManager.A02;
        String name = cls.getName();
        long jAxM = ((FbSharedPreferences) delayedWorkerExecutionTimeManager.A00.get()).AxM((C28051Cd) c28051Cd.A06(name), 0L);
        if (jNow - jAxM > jConvert) {
            DelayedWorkerExecutionTimeManager delayedWorkerExecutionTimeManager2 = (DelayedWorkerExecutionTimeManager) c0m4.get();
            C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, name);
            C48c c48cA0V = C18P.A0V(delayedWorkerExecutionTimeManager2.A00);
            c48cA0V.CkB(c28051CdA0S, jNow);
            c48cA0V.commit();
            if (jAxM > 0) {
                this.A00.sendBroadcast(A00(cls, false));
            }
        }
        long j2 = jNow + jConvert;
        Intent intentA00 = A00(cls, true);
        C072409y c072409y = new C072409y();
        c072409y.A0C(intentA00);
        PendingIntent pendingIntentA02 = c072409y.A02(this.A00, 0, 0);
        if (pendingIntentA02 != null) {
            int i = Build.VERSION.SDK_INT;
            C104884vo c104884vo = this.A01;
            if (i >= 31) {
                c104884vo.A00(1, j2, pendingIntentA02);
                return;
            }
            AbstractC97384h9.A00((AlarmManager) c104884vo.A01.get(), pendingIntentA02, c104884vo.A00, (C0NH) c104884vo.A02.get(), 1, j2);
        }
    }
}
