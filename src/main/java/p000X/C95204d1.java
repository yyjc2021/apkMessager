package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen.ScheduledBreaksBlockingScreenActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.4d1 */
/* loaded from: classes4.dex */
public final class C95204d1 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ScheduledFuture A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(C95204d1 c95204d1) {
        Activity activityA0D = ((C1GO) c95204d1.A01.A00.get()).A0D();
        if (!(activityA0D instanceof ScheduledBreaksBlockingScreenActivity) || activityA0D == null) {
            return;
        }
        c95204d1.A06 = false;
        C18O.A0M().A0B(activityA0D, C18Q.A07("fb-messenger://threads"));
        if (c95204d1.A07) {
            ScheduledFuture scheduledFuture = c95204d1.A05;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c95204d1.A05 = null;
        }
    }

    public void A01(String str) {
        C95214d3 c95214d3;
        ((C110365Fe) this.A02.A00.get()).A01(C0RG.A00, str != null ? C18O.A0c(str) : null);
        C110365Fe c110365Fe = (C110365Fe) this.A02.A00.get();
        Integer num = C0RG.A0N;
        C24750yX.A0G(num, 0);
        C48c c48cEdit = ((FbSharedPreferences) c110365Fe.A00.A00.get()).edit();
        c48cEdit.Co4(c110365Fe.A00(num));
        c48cEdit.commit();
        this.A07 = true;
        if (str == null && (c95214d3 = ((C110375Ff) this.A03.A00.get()).A00) != null) {
            c95214d3.A0E("msg_fc_scheduled_breaks");
        }
        A00(this);
    }
}
