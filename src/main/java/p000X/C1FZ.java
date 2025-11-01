package p000X;

import java.util.concurrent.Future;

/* renamed from: X.1FZ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1FZ {
    public static Object A00(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    AnonymousClass001.A16();
                }
                throw th;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
        return obj;
    }
}
