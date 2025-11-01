package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import p000X.A1K;
import p000X.C0U1;
import p000X.C1920993o;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class MulticastConsumer implements C0U1, Consumer {
    public Context A00;
    public Set A01;
    public ReentrantLock A02;
    public C1920993o A03;

    public final void A00(C0U1 c0u1) {
        ReentrantLock reentrantLock = this.A02;
        reentrantLock.lock();
        try {
            C1920993o c1920993o = this.A03;
            if (c1920993o != null) {
                c0u1.accept(c1920993o);
            }
            this.A01.add(c0u1);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C0U1
    public void accept(WindowLayoutInfo windowLayoutInfo) {
        C24750yX.A0G(windowLayoutInfo, 0);
        ReentrantLock reentrantLock = this.A02;
        reentrantLock.lock();
        try {
            C1920993o c1920993oA00 = A1K.A00.A00(this.A00, windowLayoutInfo);
            this.A03 = c1920993oA00;
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                ((C0U1) it.next()).accept(c1920993oA00);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
