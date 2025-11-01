package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.6LQ */
/* loaded from: classes4.dex */
public final class C6LQ {
    public boolean A00;
    public boolean A01;
    public final InterfaceC111315Jt A02;
    public final InterfaceC165097nK A03;
    public final InterfaceC161717hZ A04;
    public final CopyOnWriteArraySet A05;
    public final Object A06;
    public final ArrayDeque A07;
    public final ArrayDeque A08;

    public C6LQ(Looper looper, InterfaceC111315Jt interfaceC111315Jt, InterfaceC161717hZ interfaceC161717hZ, CopyOnWriteArraySet copyOnWriteArraySet, boolean z) {
        this.A02 = interfaceC111315Jt;
        this.A05 = copyOnWriteArraySet;
        this.A04 = interfaceC161717hZ;
        this.A06 = new Object();
        this.A07 = new ArrayDeque();
        this.A08 = new ArrayDeque();
        this.A03 = interfaceC111315Jt.AKX(new C189178vi(this, 0), looper);
        this.A00 = z;
    }

    public static void A00(C6LQ c6lq) {
        if (c6lq.A00) {
            AbstractC116205dI.A06(C18O.A1W(Thread.currentThread(), ((C6LR) c6lq.A03).A00.getLooper().getThread()));
        }
    }

    public void A01() {
        A00(this);
        ArrayDeque arrayDeque = this.A08;
        if (arrayDeque.isEmpty()) {
            return;
        }
        InterfaceC165097nK interfaceC165097nK = this.A03;
        Handler handler = ((C6LR) interfaceC165097nK).A00;
        if (!handler.hasMessages(1)) {
            C132736Ma c132736MaBmx = interfaceC165097nK.Bmx(1);
            Message message = c132736MaBmx.A00;
            if (message == null) {
                AbstractC116205dI.A01(message);
                throw C0RU.createAndThrow();
            }
            handler.sendMessageAtFrontOfQueue(message);
            C132736Ma.A00(c132736MaBmx);
        }
        ArrayDeque arrayDeque2 = this.A07;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public void A02() {
        if (this.A00) {
            A00(this);
        }
        synchronized (this.A06) {
            this.A01 = true;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.A05;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C6MI c6mi = (C6MI) it.next();
            InterfaceC161717hZ interfaceC161717hZ = this.A04;
            c6mi.A02 = true;
            if (c6mi.A01) {
                c6mi.A01 = false;
                interfaceC161717hZ.BUm(c6mi.A00.A00(), c6mi.A03);
            }
        }
        copyOnWriteArraySet.clear();
    }

    public void A03(final InterfaceC161707hY interfaceC161707hY, final int i) {
        if (this.A00) {
            A00(this);
        }
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.A05);
        this.A08.add(new Runnable() { // from class: X.6NI
            public static final String __redex_internal_original_name = "ListenerSet$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArraySet copyOnWriteArraySet2 = copyOnWriteArraySet;
                int i2 = i;
                InterfaceC161707hY interfaceC161707hY2 = interfaceC161707hY;
                Iterator it = copyOnWriteArraySet2.iterator();
                while (it.hasNext()) {
                    C6MI c6mi = (C6MI) it.next();
                    if (!c6mi.A02) {
                        if (i2 != -1) {
                            c6mi.A00.A01(i2);
                        }
                        c6mi.A01 = true;
                        interfaceC161707hY2.BUk(c6mi.A03);
                    }
                }
            }
        });
    }

    public void A04(Object obj) {
        synchronized (this.A06) {
            if (!this.A01) {
                this.A05.add(new C6MI(obj));
            }
        }
    }

    public C6LQ(Looper looper, InterfaceC111315Jt interfaceC111315Jt, InterfaceC161717hZ interfaceC161717hZ) {
        this(looper, interfaceC111315Jt, interfaceC161717hZ, new CopyOnWriteArraySet(), true);
    }
}
