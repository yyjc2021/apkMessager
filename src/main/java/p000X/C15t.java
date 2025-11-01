package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Map;

/* renamed from: X.15t, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15t {
    public AlarmManager A00;
    public Context A01;
    public C072109v A02;
    public C11L A03;
    public C11T A04;
    public RealtimeSinceBootClock A05;
    public C071709r A06;
    public C254711j A07;
    public AnonymousClass119 A08;
    public Map A09;
    public Map A0A;

    public void A00(String str) throws Throwable {
        PendingIntent pendingIntent = (PendingIntent) this.A0A.remove(str);
        if (pendingIntent != null) {
            this.A06.A04(this.A00, pendingIntent);
        }
        C11S c11sAQE = this.A04.AQE();
        c11sAQE.CkC(str, 120000L);
        c11sAQE.AGz();
    }
}
