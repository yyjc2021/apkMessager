package p000X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.00d, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C00d {
    public static final Thread A03;
    public static final C053800e A01 = new C053800e();
    public static final ReferenceQueue A02 = new ReferenceQueue();
    public static final C053900f A00 = new C053900f();

    static {
        Thread thread = new Thread() { // from class: X.00h
            public static final String __redex_internal_original_name = "DestructorThread$1";

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        C053900f c053900f = C00d.A00;
                        C0M9 c0m9 = (C0M9) C00d.A02.remove();
                        c0m9.destruct();
                        if (c0m9.previous == null) {
                            C0M9 c0m92 = (C0M9) C00d.A01.A00.getAndSet(null);
                            while (c0m92 != null) {
                                C0M9 c0m93 = c0m92.next;
                                C0M9 c0m94 = C00d.A00.A00;
                                c0m92.next = c0m94.next;
                                c0m94.next = c0m92;
                                c0m92.next.previous = c0m92;
                                c0m92.previous = c0m94;
                                c0m92 = c0m93;
                            }
                        }
                        C0M9 c0m95 = c0m9.next;
                        c0m95.previous = c0m9.previous;
                        c0m9.previous.next = c0m95;
                    } catch (InterruptedException unused) {
                    }
                }
            }
        };
        A03 = thread;
        thread.start();
    }
}
