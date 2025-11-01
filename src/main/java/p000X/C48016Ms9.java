package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ms9 */
/* loaded from: classes9.dex */
public final class C48016Ms9 {
    public C4H2 A00;
    public C1YE A01;
    public Object A02;

    public static boolean A00(C48016Ms9 c48016Ms9) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c48016Ms9.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48016Ms9.A01;
            c1ye.A02("messaging.bubbles.bubblesstatelistener.threadlifecycle.ThreadLifecycleBubblesStateListener");
            try {
                try {
                    C4H2 c4h2 = c48016Ms9.A00;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.bubbles.plugins.bubblesstatelistener.BubblesBubblesstatelistenerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46721MNb.A00;
                        if (i2 != i || (bool = AbstractC46721MNb.A01) == null) {
                            if (AbstractC46721MNb.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.bubbles.bubblesstatelistener.BubblesBubblesstatelistenerKillSwitch");
                                try {
                                    try {
                                        AbstractC46721MNb.A01 = true;
                                        AbstractC46721MNb.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46721MNb.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        c48016Ms9.A02 = C1Y5.A02;
                    } else {
                        c48016Ms9.A02 = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c48016Ms9.A02 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48016Ms9.A02 != C1Y5.A03;
    }
}
