package p000X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Deprecated;

/* renamed from: X.2pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60942pY {
    public Exception A00;
    public Object A01;
    public boolean A02;
    public final Object A03;
    public final ArrayList A04;

    public C60942pY(int i) {
    }

    private final void A00() {
        synchronized (this.A03) {
            if (!A08()) {
                throw AnonymousClass001.A0P("task has not completed");
            }
        }
    }

    public static final void A01(C60942pY c60942pY) {
        synchronized (c60942pY.A03) {
            if (c60942pY.A08()) {
                throw AnonymousClass001.A0P("task has already completed");
            }
        }
    }

    public static final void A02(final C60942pY c60942pY) {
        synchronized (c60942pY.A03) {
            if (c60942pY.A08()) {
                ArrayList arrayList = c60942pY.A04;
                Iterator it = arrayList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    Object next = it.next();
                    C24750yX.A0C(next);
                    final C60952pZ c60952pZ = (C60952pZ) next;
                    synchronized (c60952pZ.A02) {
                        if (c60952pZ.A00 != null || c60952pZ.A01 != null) {
                            c60952pZ.A03.execute(new Runnable() { // from class: X.2pb
                                public static final String __redex_internal_original_name = "OnCompletedListenerSender$onCompleted$2";

                                @Override // java.lang.Runnable
                                public void run() {
                                    WeakReference weakReference;
                                    C60952pZ c60952pZ2 = c60952pZ;
                                    Object obj = c60952pZ2.A02;
                                    C60942pY c60942pY2 = c60942pY;
                                    synchronized (obj) {
                                        InterfaceC75983eJ interfaceC75983eJ = c60952pZ2.A00;
                                        if (interfaceC75983eJ != null || ((weakReference = c60952pZ2.A01) != null && (interfaceC75983eJ = (InterfaceC75983eJ) weakReference.get()) != null)) {
                                            interfaceC75983eJ.Bwb(c60942pY2);
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
                arrayList.clear();
            }
        }
    }

    public Exception A03() {
        Exception exc;
        synchronized (this.A03) {
            A00();
            exc = this.A00;
        }
        return exc;
    }

    public Object A04() {
        Object obj;
        synchronized (this.A03) {
            A00();
            obj = this.A01;
        }
        return obj;
    }

    @Deprecated(message = "")
    public void A05(InterfaceC75983eJ interfaceC75983eJ) {
        A06(interfaceC75983eJ, JJF.A00);
    }

    public void A06(InterfaceC75983eJ interfaceC75983eJ, Executor executor) {
        C24750yX.A0G(executor, 0);
        C60952pZ c60952pZ = new C60952pZ(interfaceC75983eJ, executor);
        synchronized (this.A03) {
            this.A04.add(c60952pZ);
            A02(this);
        }
    }

    public final void A07(Object obj) {
        Object obj2 = this.A03;
        synchronized (obj2) {
            if (this.A02) {
                return;
            }
            A01(this);
            this.A02 = true;
            this.A01 = obj;
            obj2.notifyAll();
            A02(this);
        }
    }

    public boolean A08() {
        boolean z;
        synchronized (this.A03) {
            z = this.A02;
        }
        return z;
    }

    public boolean A09() {
        return A03() == null;
    }

    public C60942pY() {
        this.A03 = new Object();
        this.A04 = new ArrayList();
    }
}
