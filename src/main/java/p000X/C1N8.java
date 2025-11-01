package p000X;

import java.lang.ref.ReferenceQueue;
import java.util.HashSet;

/* renamed from: X.1N8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1N8 {
    public static final C1N9 A00 = new C1N9(new ReferenceQueue());

    public static void A00(C44Z c44z, Object obj) {
        final C1N9 c1n9 = A00;
        C1NA c1na = new C1NA(c44z, obj, c1n9.A01);
        synchronized (c1n9) {
            if (!c1n9.A02.add(c1na)) {
                throw AnonymousClass001.A0P(null);
            }
            if (c1n9.A00) {
                return;
            }
            c1n9.A00 = true;
            new Thread() { // from class: X.1NB
                public static final String __redex_internal_original_name = "DestructorManagerImpl$1";

                {
                    super("PhantomDestructor");
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
                
                    if (r4.A02.isEmpty() == false) goto L20;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
                
                    r4.A00 = false;
                    r4.notifyAll();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
                
                    monitor-exit(r4);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
                
                    monitor-enter(r4);
                 */
                /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x001a A[EDGE_INSN: B:41:0x001a->B:8:0x001a BREAK  A[LOOP:1: B:35:0x0003->B:43:?], SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:6:0x000e -> B:7:0x0018). Please report as a decompilation issue!!! */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    C1NA c1na2;
                    C1N9 c1n92 = c1n9;
                    while (true) {
                        boolean zIsEmpty = false;
                        while (true) {
                            try {
                                c1na2 = (C1NA) c1n92.A01.remove();
                            } catch (InterruptedException unused) {
                            }
                            if (c1na2 != null) {
                                break;
                            }
                            c1na2.A00.targetDestructed();
                            synchronized (c1n92) {
                                HashSet hashSet = c1n92.A02;
                                if (!hashSet.remove(c1na2)) {
                                    throw AnonymousClass001.A0P(null);
                                }
                                zIsEmpty = hashSet.isEmpty();
                            }
                            if (zIsEmpty) {
                                c1na2 = (C1NA) c1n92.A01.remove(15000L);
                                if (c1na2 != null) {
                                }
                            }
                        }
                    }
                }
            }.start();
        }
    }
}
