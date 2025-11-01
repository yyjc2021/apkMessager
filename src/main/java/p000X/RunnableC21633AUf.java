package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen.ScheduledBreaksBlockingScreenActivity;
import com.facebook.messaging.familycenter.scheduledbreaks.reminder.ScheduledBreaksReminderBottomSheetActivity;

/* renamed from: X.AUf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21633AUf implements Runnable {
    public static final String __redex_internal_original_name = "ScheduledBreaksManager$startScheduledBreakCheckTask$scheduledBreaksChecker$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C95204d1 A02;
    public final /* synthetic */ C0BN A03;

    public RunnableC21633AUf(Context context, C273418w c273418w, C95204d1 c95204d1, C0BN c0bn) {
        this.A02 = c95204d1;
        this.A03 = c0bn;
        this.A00 = context;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        Context context;
        C0M4 c0m4 = this.A01.A00;
        boolean zA06 = ((C25C) c0m4.get()).A06();
        C95204d1 c95204d1 = this.A02;
        if (!c95204d1.A06) {
            if (zA06) {
                Activity activityA0D = ((C1GO) C273418w.A0D(c95204d1.A01)).A0D();
                if (activityA0D == null) {
                    return;
                }
                c95204d1.A06 = true;
                if (!((C25B) AbstractC272018e.A05(81926)).D80(activityA0D, c95204d1.A00)) {
                    return;
                }
                intent = new Intent(activityA0D, (Class<?>) ScheduledBreaksBlockingScreenActivity.class);
                intent.setFlags(603979776);
                context = activityA0D;
            }
            AbstractC10200Or.A09(context, intent);
        }
        if (zA06) {
            return;
        }
        C95204d1.A00(c95204d1);
        C0BN c0bn = this.A03;
        if (c0bn.element || ((C25C) c0m4.get()).A03() > 600) {
            return;
        }
        c0bn.element = true;
        Context context2 = this.A00;
        C25C c25c = (C25C) c0m4.get();
        intent = new Intent(context2, (Class<?>) ScheduledBreaksReminderBottomSheetActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("INTENT_START_TIME_KEY", c25c.A05());
        intent.putExtra("INTENT_END_TIME_KEY", c25c.A04());
        long jA03 = c25c.A03();
        long j = jA03 / 60;
        if (jA03 % 60 >= 30) {
            j++;
        }
        intent.putExtra("INTENT_TIME_UNTIL_KEY", String.valueOf(j));
        context = context2;
        AbstractC10200Or.A09(context, intent);
    }
}
