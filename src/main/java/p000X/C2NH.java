package p000X;

import com.facebook.messenger.platform_logger.MPLTracker;

/* renamed from: X.2NH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2NH implements Runnable {
    public static final String __redex_internal_original_name = "MPLTailFetchTracker$onDidLoadMore$1";
    public final /* synthetic */ C1OI A00;

    public C2NH(C1OI c1oi) {
        this.A00 = c1oi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1OI c1oi = this.A00;
        long jNow = ((C0Js) c1oi.A03.A00.get()).now();
        if (c1oi.A0b()) {
            Integer num = ((AbstractC63092tJ) c1oi).A02;
            if (num == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iIntValue = num.intValue();
            Integer num2 = ((AbstractC63092tJ) c1oi).A01;
            if (num2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MPLTracker.recordPoint(iIntValue, num2.intValue(), "did_load_more", jNow);
        }
    }
}
