package p000X;

import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28521Fb {
    public final ReentrantLock A00 = new ReentrantLock();
    public volatile ArrayList A01 = new ArrayList();

    public void A00(String str, Runnable runnable) {
        if (this.A01 == null) {
            runnable.run();
            return;
        }
        ReentrantLock reentrantLock = this.A00;
        reentrantLock.lock();
        try {
            if (this.A01 == null) {
                runnable.run();
            } else {
                ArrayList arrayList = this.A01;
                if (arrayList == null) {
                    throw AnonymousClass001.A0O();
                }
                arrayList.add(new C1Fe(runnable, str));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
