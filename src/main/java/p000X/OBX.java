package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.util.Calendar;

/* loaded from: classes9.dex */
public final class OBX implements Runnable {
    public static final String __redex_internal_original_name = "MediaBandwidthManager$initializeWithUserSession$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NNH A01;

    public OBX(FbUserSession fbUserSession, NNH nnh) {
        this.A01 = nnh;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NNH nnh = this.A01;
        C0OQ c0oq = new C0OQ(new C49815Nzs(this.A00, nnh));
        C09a.A00();
        Context context = nnh.A00;
        C23940wd.A04(context, c0oq);
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, (7 - calendar.get(7)) + 2);
        calendar.set(10, 1);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        C072409y c072409yA0d = ECI.A0d(context, AnonymousClass001.A08("com.facebook.orca.media.bandwidth.ACTION_PURGE_NETWORKS_IN_SHARED_PREFS"));
        c072409yA0d.A00 = AbstractC061404v.A00();
        c072409yA0d.A0B();
        c072409yA0d.A0A();
        c072409yA0d.A08 = new C83953vD(C273418w.A06(nnh.A04), AnonymousClass000.A00(186));
        PendingIntent pendingIntentA02 = c072409yA0d.A02(context, 1, 134217728);
        C104884vo c104884vo = nnh.A01;
        long timeInMillis = calendar.getTimeInMillis();
        Preconditions.checkArgument(C18O.A1T((timeInMillis > 0L ? 1 : (timeInMillis == 0L ? 0 : -1))), "The alarm trigger time must be > 0");
        ((AlarmManager) c104884vo.A01.get()).setInexactRepeating(0, timeInMillis, 604800000L, pendingIntentA02);
    }
}
