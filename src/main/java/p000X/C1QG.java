package p000X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1QG, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1QG {
    public static final Thread A03;
    public static final C1QH A01 = new C1QH();
    public static final ReferenceQueue A02 = new ReferenceQueue();
    public static final C1QI A00 = new C1QI();

    static {
        Thread thread = new Thread() { // from class: X.1QK
            public static final String __redex_internal_original_name = "DestructorThread$1";

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        C1QI c1qi = C1QG.A00;
                        C4Bs c4Bs = (C4Bs) C1QG.A02.remove();
                        c4Bs.destruct();
                        if (c4Bs.A01 == null) {
                            C4Bs c4Bs2 = (C4Bs) C1QG.A01.A00.getAndSet(null);
                            while (c4Bs2 != null) {
                                C4Bs c4Bs3 = c4Bs2.A00;
                                C4Bs c4Bs4 = C1QG.A00.A00;
                                c4Bs2.A00 = c4Bs4.A00;
                                c4Bs4.A00 = c4Bs2;
                                c4Bs2.A00.A01 = c4Bs2;
                                c4Bs2.A01 = c4Bs4;
                                c4Bs2 = c4Bs3;
                            }
                        }
                        C4Bs c4Bs5 = c4Bs.A00;
                        c4Bs5.A01 = c4Bs.A01;
                        c4Bs.A01.A00 = c4Bs5;
                    } catch (InterruptedException unused) {
                    }
                }
            }
        };
        A03 = thread;
        thread.start();
    }
}
