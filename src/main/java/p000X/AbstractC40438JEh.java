package p000X;

import java.util.HashMap;
import java.util.List;

/* renamed from: X.JEh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40438JEh {
    public static void A00(C118825ig c118825ig, Object obj, String str, List list) {
        JOA joaA00 = JOA.A00(list);
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825ig);
        Object objD62 = c36599HaAA04.A01(c118825ig, str).D62(AbstractC42032JuC.A01(c118825ig), joaA00, obj);
        AbstractC42032JuC.A01(c118825ig);
        AbstractC36436HSr.A1T(c118825ig);
        if (Thread.currentThread() != C42033JuD.A00.getLooper().getThread()) {
            C42033JuD.A07(new RunnableC43103KXz(c36599HaAA04, c118825ig, objD62, str));
            return;
        }
        C36598Ha9 c36598Ha9A01 = AbstractC42032JuC.A01(c118825ig);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(str, objD62);
        c36598Ha9A01.A01.A06(c118825ig, new RunnableC43064KWm(c36599HaAA04, c118825ig, mapA0w));
    }
}
