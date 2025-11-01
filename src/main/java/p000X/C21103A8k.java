package p000X;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.A8k, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21103A8k implements C8IZ {
    public final WindowLayoutComponent A00;
    public final ReentrantLock A03 = new ReentrantLock();
    public final Map A01 = C18N.A10();
    public final Map A02 = C18N.A10();

    @NeverInline
    public C21103A8k(WindowLayoutComponent windowLayoutComponent) {
        this.A00 = windowLayoutComponent;
    }

    @Override // p000X.C8IZ
    public void CmN(Context context, C0U1 c0u1, Executor executor) {
        C24750yX.A0G(context, 0);
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            Map map = this.A01;
            MulticastConsumer multicastConsumer = (MulticastConsumer) map.get(context);
            if (multicastConsumer != null) {
                multicastConsumer.A00(c0u1);
                this.A02.put(c0u1, context);
            } else {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer();
                multicastConsumer2.A00 = context;
                multicastConsumer2.A02 = new ReentrantLock();
                multicastConsumer2.A01 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(context, multicastConsumer2);
                this.A02.put(c0u1, context);
                multicastConsumer2.A00(c0u1);
                this.A00.addWindowLayoutInfoListener(context, multicastConsumer2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C8IZ
    public void DGw(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            Map map = this.A02;
            Context context = (Context) map.get(c0u1);
            if (context != null) {
                Map map2 = this.A01;
                MulticastConsumer multicastConsumer = (MulticastConsumer) map2.get(context);
                if (multicastConsumer != null) {
                    ReentrantLock reentrantLock2 = multicastConsumer.A02;
                    reentrantLock2.lock();
                    try {
                        multicastConsumer.A01.remove(c0u1);
                        reentrantLock2.unlock();
                        map.remove(c0u1);
                        if (multicastConsumer.A01.isEmpty()) {
                            map2.remove(context);
                            this.A00.removeWindowLayoutInfoListener(multicastConsumer);
                        }
                    } catch (Throwable th) {
                        reentrantLock2.unlock();
                        throw th;
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
