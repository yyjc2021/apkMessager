package p000X;

import android.os.Handler;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Oiu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51036Oiu implements Runnable {
    public static final RunnableC51036Oiu A00 = new RunnableC51036Oiu();
    public static final String __redex_internal_original_name = "AnimationCoordinator$calculatePerformance$1";

    @Override // java.lang.Runnable
    public final void run() {
        float andSet = QVW.A05.getAndSet(0);
        float andSet2 = QVW.A04.getAndSet(0);
        float andSet3 = QVW.A03.getAndSet(0);
        float f = andSet + andSet2 + andSet3;
        if (f > 0.0f) {
            float f2 = andSet / f;
            float f3 = andSet3 / f;
            if (andSet2 / f > 0.25f || f3 > 0.1f) {
                Iterator itA10 = AnonymousClass001.A10(QVW.A02);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    QVW.A00((QHP) entryA13.getKey(), -AbstractC50864Ofz.A0F(entryA13));
                }
            } else if (f2 > 0.98f) {
                Iterator itA102 = AnonymousClass001.A10(QVW.A02);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    QVW.A00((QHP) entryA132.getKey(), AbstractC50864Ofz.A0F(entryA132));
                }
            }
            QVW.A02.clear();
        }
        ((Handler) QVW.A06.getValue()).postDelayed(QVW.A00, 2000L);
    }
}
