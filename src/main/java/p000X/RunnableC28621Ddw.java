package p000X;

/* renamed from: X.Ddw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28621Ddw implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadNullStateCreator$setupScrollingLayout$1";
    public final /* synthetic */ C25694C4p A00;

    public RunnableC28621Ddw(C25694C4p c25694C4p) {
        this.A00 = c25694C4p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwE awE;
        C25694C4p c25694C4p = this.A00;
        if (!c25694C4p.A0K || (awE = ((AbstractC142366lK) c25694C4p).A05) == null) {
            return;
        }
        awE.post(new RunnableC28622Ddx(c25694C4p));
    }
}
