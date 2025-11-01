package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4vo */
/* loaded from: classes4.dex */
public final class C104884vo {
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02 = new C271818c(65727);

    @NeverInline
    public C104884vo() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 131197);
    }

    public void A00(int i, long j, PendingIntent pendingIntent) {
        ((AlarmManager) this.A01.get()).set(i, j, pendingIntent);
    }

    public void A01(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            C18N.A0I(this.A02).DBI("fb_alarm_manager", "cancel() called with a null PendingIntent");
        } else {
            ((AlarmManager) this.A01.get()).cancel(pendingIntent);
        }
    }
}
