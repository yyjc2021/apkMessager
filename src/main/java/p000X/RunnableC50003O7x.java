package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.O7x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50003O7x implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayFbLocationManager$1";
    public final /* synthetic */ C46175Lsk A00;

    public RunnableC50003O7x(C46175Lsk c46175Lsk) {
        this.A00 = c46175Lsk;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46175Lsk c46175Lsk = this.A00;
        synchronized (c46175Lsk) {
            if (c46175Lsk.A06) {
                L7H l7h = c46175Lsk.A04;
                Preconditions.checkNotNull(l7h);
                l7h.A07();
            } else {
                c46175Lsk.A0E("end_reason", "not currently running");
                c46175Lsk.A0G((short) 3);
            }
        }
    }
}
