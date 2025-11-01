package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen.ScheduledBreaksBlockingScreenActivity;
import com.facebook.messaging.familycenter.scheduledbreaks.reminder.ScheduledBreaksReminderBottomSheetActivity;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;

/* renamed from: X.AUh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21635AUh implements Runnable {
    public static final String __redex_internal_original_name = "ScheduledBreaksMailboxLifecycleListener$startCheckForScheduledBreakService$scheduledBreaksChecker$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ ScheduledBreaksMailboxLifecycleListener A01;
    public final /* synthetic */ C0BN A02;
    public final /* synthetic */ C0BN A03;

    public RunnableC21635AUh(C273418w c273418w, ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener, C0BN c0bn, C0BN c0bn2) {
        this.A02 = c0bn;
        this.A01 = scheduledBreaksMailboxLifecycleListener;
        this.A03 = c0bn2;
        this.A00 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0BN c0bn = this.A02;
        if (!c0bn.element && ((C25C) C273418w.A0D(this.A00)).A06()) {
            Context context = this.A01.A00;
            C18O.A0M().A0B(context, new Intent(context, (Class<?>) ScheduledBreaksBlockingScreenActivity.class));
            c0bn.element = true;
        }
        C0M4 c0m4 = this.A00.A00;
        if (!((C25C) c0m4.get()).A06()) {
            c0bn.element = false;
        }
        C0BN c0bn2 = this.A03;
        if (c0bn2.element || ((C25C) c0m4.get()).A03() - 600 > 0) {
            return;
        }
        c0bn2.element = true;
        Context context2 = this.A01.A00;
        Intent intent = new Intent(context2, (Class<?>) ScheduledBreaksReminderBottomSheetActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("INTENT_START_TIME_KEY", ((C25C) c0m4.get()).A05());
        intent.putExtra("INTENT_END_TIME_KEY", ((C25C) c0m4.get()).A04());
        c0m4.get();
        long jA03 = ((C25C) c0m4.get()).A03();
        long j = jA03 / 60;
        if (jA03 % 60 >= 30) {
            j++;
        }
        intent.putExtra("INTENT_TIME_UNTIL_KEY", String.valueOf(j));
        C18O.A0M().A0B(context2, intent);
    }
}
