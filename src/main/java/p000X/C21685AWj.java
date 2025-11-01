package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.TimerTask;

/* renamed from: X.AWj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21685AWj extends TimerTask {
    public static final String __redex_internal_original_name = "MerlinDebugComponent$render$1$invoke$lambda$1$$inlined$timerTask$1";
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C9OW A01;

    @NeverInline
    public C21685AWj(C2JG c2jg, C9OW c9ow) {
        this.A00 = c2jg;
        this.A01 = c9ow;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C184658mL c184658mL;
        C2JG c2jg = this.A00;
        C184658mL c184658mL2 = (C184658mL) c2jg.A00();
        C184658mL c184658mLA06 = C9OW.A06(this.A01);
        if (c184658mL2 == null) {
            if (c184658mLA06 == null) {
                return;
            }
        } else if (c184658mLA06 == null) {
            c184658mL = null;
            c2jg.A03(c184658mL);
        } else if (C24750yX.areEqual(c184658mL2.A01, c184658mLA06.A01) && C24750yX.areEqual(c184658mL2.A07, c184658mLA06.A07) && C24750yX.areEqual(c184658mL2.A02, c184658mLA06.A02) && C24750yX.areEqual(c184658mL2.A06, c184658mLA06.A06) && C24750yX.areEqual(c184658mL2.A04, c184658mLA06.A04) && C24750yX.areEqual(c184658mL2.A03, c184658mLA06.A03) && C24750yX.areEqual(c184658mL2.A05, c184658mLA06.A05) && c184658mL2.A00 == c184658mLA06.A00) {
            return;
        }
        c184658mL = new C184658mL(c184658mLA06);
        c2jg.A03(c184658mL);
    }
}
