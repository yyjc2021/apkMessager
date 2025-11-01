package p000X;

import android.os.Handler;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.OlP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51168OlP implements Runnable {
    public static final RunnableC51168OlP A00 = new RunnableC51168OlP();
    public static final String __redex_internal_original_name = "AnimationCoordinator$clearUnusedFrameLoaders$1";

    @Override // java.lang.Runnable
    public final void run() {
        Date date = new Date(System.currentTimeMillis() - 10000);
        ConcurrentHashMap concurrentHashMap = C53546QNl.A03;
        synchronized (concurrentHashMap) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(concurrentHashMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (((PnN) entryA13.getValue()).A01.compareTo(date) < 0) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
            Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                C50924Oh6 c50924Oh6 = ((PnN) entryA132.getValue()).A00;
                ConcurrentHashMap concurrentHashMap2 = c50924Oh6.A09;
                Iterator itA1D = AbstractC50864Ofz.A1D(concurrentHashMap2);
                while (itA1D.hasNext()) {
                    C2D2.A04(((QHQ) itA1D.next()).A01);
                }
                concurrentHashMap2.clear();
                c50924Oh6.A01 = -1;
                concurrentHashMap.remove(entryA132.getKey());
            }
        }
        ((Handler) QVW.A06.getValue()).postDelayed(QVW.A01, 10000L);
    }
}
