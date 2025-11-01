package p000X;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.417, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass417 {
    public Queue A00;
    public boolean A01;
    public final Object A02 = new Object();

    public final void A00(C4Z4 c4z4) {
        synchronized (this.A02) {
            Queue arrayDeque = this.A00;
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.A00 = arrayDeque;
            }
            arrayDeque.add(c4z4);
        }
    }

    public final void A01(AnonymousClass416 anonymousClass416) {
        C4Z4 c4z4;
        Object obj = this.A02;
        synchronized (obj) {
            if (this.A00 == null || this.A01) {
                return;
            }
            this.A01 = true;
            while (true) {
                synchronized (obj) {
                    c4z4 = (C4Z4) this.A00.poll();
                    if (c4z4 == null) {
                        this.A01 = false;
                        return;
                    }
                }
                c4z4.DO4(anonymousClass416);
            }
        }
    }
}
