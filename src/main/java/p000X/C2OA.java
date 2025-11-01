package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2OA, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2OA {
    public static final C4D0 A00(C20F c20f) {
        AtomicReference atomicReference;
        C42451tj c42451tj;
        C42651u4 c42651u4;
        C2OB c2ob;
        C4D0 c4d0;
        do {
            atomicReference = c20f.A05;
            Object obj = atomicReference.get();
            if ((obj instanceof C4D0) && (c4d0 = (C4D0) obj) != null) {
                return c4d0;
            }
            c42451tj = new C42451tj(null);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            c42651u4 = ((C42651u4) AbstractC42631u1.A00).A01;
            c2ob = new C2OB(c20f, c42451tj.plus(c42651u4));
        } while (!C1GT.A00(atomicReference, null, c2ob));
        AbstractC42681u7.A02(null, c42651u4, new C61712r0(c2ob, null, 0), c2ob, 2);
        c42451tj.BUu(new C61882rI(0, c20f, c2ob));
        return c2ob;
    }
}
