package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.5wp */
/* loaded from: classes4.dex */
public final class C126245wp {
    public final C273418w A01 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    public final C273418w A00 = C273518x.A00(131160);

    public final void A00(long j) {
        if (j <= 0) {
            throw AnonymousClass001.A0L("Should only be called for One-to-one threads!");
        }
        String strValueOf = String.valueOf(j);
        C0M4 c0m4 = this.A01.A00;
        C100884nR c100884nR = (C100884nR) c0m4.get();
        Integer num = C0RG.A0C;
        long jA00 = C273418w.A00(this.A00) - c100884nR.A04(C7V0.A00(num), strValueOf);
        C100884nR c100884nR2 = (C100884nR) c0m4.get();
        String strA00 = C7V0.A00(num);
        if (jA00 <= LocationComponentOptions.STALE_STATE_DELAY_MS) {
            c100884nR2.A06(strA00, strValueOf);
            return;
        }
        C48c c48cEdit = c100884nR2.A01.edit();
        c48cEdit.Ck8(C100884nR.A00(strA00, strValueOf), 1);
        AbstractC93754aD.A1A(c100884nR2.A00, c48cEdit, C100884nR.A01(strA00, strValueOf));
        C100884nR.A02(c100884nR2);
    }
}
