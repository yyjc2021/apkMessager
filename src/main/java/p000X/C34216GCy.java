package p000X;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.GCy */
/* loaded from: classes7.dex */
public final class C34216GCy {
    public String A00;
    public ScheduledFuture A01;
    public final C273418w A05 = C273518x.A00(16426);
    public final C273418w A04 = AbstractC165607oQ.A0L();
    public final C273418w A02 = AbstractC93734aB.A0W();
    public final C273418w A03 = C273518x.A00(68411);
    public final Runnable A06 = new HA4(this);

    public final void A00(String str) {
        ECI.A1M(this.A02);
        String str2 = this.A00;
        if (str.equals(str2)) {
            return;
        }
        if (str2 != null) {
            C273418w.A0C(this.A04).markerEnd(5505121, (short) 4);
            ScheduledFuture scheduledFuture = this.A01;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A01 = null;
            }
        }
        C0M4 c0m4 = this.A04.A00;
        C18N.A0W(c0m4).markerStart(5505121, "section", str);
        C0M4 c0m42 = this.A03.A00;
        C1cU c1cU = (C1cU) c0m42.get();
        Integer num = C0RG.A01;
        if (c1cU.A03(num) != 0) {
            C18N.A0W(c0m4).markerAnnotate(5505121, "time_since_cold_startup", String.valueOf(((C1cU) c0m42.get()).A03(num)));
        }
        C1cU c1cU2 = (C1cU) c0m42.get();
        Integer num2 = C0RG.A0C;
        if (c1cU2.A03(num2) != 0) {
            C18N.A0W(c0m4).markerAnnotate(5505121, "time_since_lukewarm_startup", String.valueOf(((C1cU) c0m42.get()).A03(num2)));
        }
        C1cU c1cU3 = (C1cU) c0m42.get();
        Integer num3 = C0RG.A0N;
        if (c1cU3.A03(num3) != 0) {
            C18N.A0W(c0m4).markerAnnotate(5505121, "time_since_warm_startup", String.valueOf(((C1cU) c0m42.get()).A03(num3)));
        }
        this.A01 = AbstractC93754aD.A0z(this.A05).schedule(this.A06, 30L, TimeUnit.SECONDS);
        this.A00 = str;
    }

    public final void A01(String str) {
        ECI.A1M(this.A02);
        if (str.equals(this.A00)) {
            C273418w.A0C(this.A04).markerEnd(5505121, (short) 4);
            ScheduledFuture scheduledFuture = this.A01;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A01 = null;
            }
            this.A00 = null;
        }
    }
}
