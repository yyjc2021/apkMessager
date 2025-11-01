package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Random;

/* loaded from: classes8.dex */
public final class JUZ {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;

    public static final PendingIntent A00(JUZ juz, ThreadKey threadKey) {
        Intent intentA05 = ((C122035or) C273418w.A0D(juz.A05)).A05(threadKey, EnumC28021Bz.A1o);
        intentA05.setFlags(67108864);
        intentA05.putExtra(C18M.A00(193), true);
        intentA05.putExtra("trigger", "live_location_notification_open_thread_view");
        int iNextInt = ((Random) C273418w.A0D(juz.A09)).nextInt();
        C072409y c072409y = new C072409y();
        c072409y.A08();
        c072409y.A09();
        Context context = juz.A00;
        c072409y.A0D(intentA05, context.getClassLoader());
        PendingIntent pendingIntentA01 = c072409y.A01(context, iNextInt, 268435456);
        C24750yX.A0C(pendingIntentA01);
        return pendingIntentA01;
    }
}
