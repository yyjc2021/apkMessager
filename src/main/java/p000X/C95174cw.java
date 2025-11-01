package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.familycenter.dailytimelimit.blockingscreen.DailyTimeLimitBlockingScreenActivity;
import com.facebook.messaging.familycenter.dailytimelimit.reminder.DailyTimeLimitReminderBottomSheetActivity;
import com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen.ScheduledBreaksBlockingScreenActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Calendar;

/* renamed from: X.4cw */
/* loaded from: classes4.dex */
public final class C95174cw {
    public int A00;
    public Handler A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(C95174cw c95174cw) {
        C48c c48cA0A = C273418w.A0A(c95174cw.A05);
        c48cA0A.Ck8(C28061Ce.A01.A03(C4L3.A01, ((FbUserSessionImpl) c95174cw.A02).A02), Calendar.getInstance().get(7));
        c48cA0A.commit();
        Activity activityA0D = ((C1GO) C273418w.A0D(c95174cw.A03)).A0D();
        if (activityA0D == null || !((AnonymousClass259) AbstractC272018e.A05(66047)).D80(activityA0D, c95174cw.A02)) {
            return;
        }
        Intent flags = C18N.A0E(activityA0D, DailyTimeLimitBlockingScreenActivity.class).setFlags(603979776);
        C24750yX.A0C(flags);
        C18O.A0M().A0B(activityA0D, flags);
    }

    public static final void A01(C95174cw c95174cw) {
        Activity activityA0D = ((C1GO) C273418w.A0D(c95174cw.A03)).A0D();
        if (activityA0D != null) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c95174cw.A05);
            C28081Cg c28081Cg = C28061Ce.A01;
            C28061Ce c28061Ce = C4L3.A01;
            if (C18N.A05(fbSharedPreferencesA0B, c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) c95174cw.A02).A02)) == Calendar.getInstance().get(7)) {
                C48c c48cA0A = C273418w.A0A(c95174cw.A05);
                c48cA0A.Co4(c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) c95174cw.A02).A02));
                c48cA0A.commit();
                C18O.A0M().A0B(activityA0D, C18Q.A07("fb-messenger://threads"));
            }
        }
    }

    public static final void A02(C95174cw c95174cw, int i) {
        Activity activityA0D = ((C1GO) C273418w.A0D(c95174cw.A03)).A0D();
        if (activityA0D == null || (activityA0D instanceof ScheduledBreaksBlockingScreenActivity)) {
            return;
        }
        int i2 = Calendar.getInstance().get(7);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c95174cw.A05);
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = C4L3.A00;
        if (C18N.A05(fbSharedPreferencesA0B, c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) c95174cw.A02).A02)) != i2) {
            Intent intentA0E = C18N.A0E(activityA0D, DailyTimeLimitReminderBottomSheetActivity.class);
            intentA0E.putExtra(AbstractC22351AkC.A00(764), (i / 60) + 1);
            C18O.A0M().A0B(activityA0D, intentA0E);
            C48c c48cA0A = C273418w.A0A(c95174cw.A05);
            c48cA0A.Ck8(c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) c95174cw.A02).A02), i2);
            c48cA0A.commit();
        }
    }
}
