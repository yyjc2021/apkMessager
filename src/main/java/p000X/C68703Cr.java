package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.3Cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C68703Cr {
    public ArrayList A00;
    public Queue A01;
    public Condition A02;
    public ReentrantLock A03;

    public void A00() {
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            Iterator it = AnonymousClass001.A0v(this.A00).iterator();
            while (it.hasNext()) {
                ((C1C8) it.next()).cancel(true);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void A01(final C1C8 c1c8) {
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            this.A00.add(c1c8);
            c1c8.addListener(new Runnable() { // from class: X.3XY
                public static final String __redex_internal_original_name = "FutureList$1";

                @Override // java.lang.Runnable
                public void run() {
                    C68703Cr c68703Cr = this;
                    C1C8 c1c82 = c1c8;
                    ReentrantLock reentrantLock2 = c68703Cr.A03;
                    reentrantLock2.lock();
                    try {
                        Preconditions.checkState(c68703Cr.A00.remove(c1c82));
                        c68703Cr.A01.add(c1c82);
                        c68703Cr.A02.signal();
                    } finally {
                        reentrantLock2.unlock();
                    }
                }
            }, C1E5.A01);
        } finally {
            reentrantLock.unlock();
        }
    }
}
