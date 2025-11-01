package p000X;

/* renamed from: X.OAx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50059OAx implements Runnable {
    public static final String __redex_internal_original_name = "PeriodicEventHandler$1";
    public final /* synthetic */ C50Y A00;
    public final /* synthetic */ boolean A01;

    public RunnableC50059OAx(C50Y c50y, boolean z) {
        this.A00 = c50y;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A00.A01(this.A01 ? 3 : 9);
        } catch (RuntimeException e) {
            C18960nH.A0J("PeriodicEventHandler", "Exception happened within maybeLog", e);
        }
    }
}
