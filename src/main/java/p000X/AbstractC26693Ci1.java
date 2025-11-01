package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ci1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26693Ci1 {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.HighlightstabXsharelibrariesComposerSenderPreprocessorKillSwitch");
            try {
                try {
                    A01 = true;
                    A00 = i;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}
