package p000X;

import android.util.SparseArray;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* renamed from: X.27v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C476427v {
    public final SparseArray A00 = new SparseArray();
    public final C476527w A01 = new C476527w();
    public final ThreadLocal A03 = new ThreadLocal();
    public final ThreadLocal A02 = new ThreadLocal();

    public static final void A00(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            C24750yX.A0C(obj);
            Reference reference = (Reference) obj;
            if (reference.get() != null) {
                arrayList.set(i, reference);
                i++;
            }
        }
        int size2 = arrayList.size() - 1;
        if (i > size2) {
            return;
        }
        while (true) {
            arrayList.remove(size2);
            if (size2 == i) {
                return;
            } else {
                size2--;
            }
        }
    }

    public void A01(Object obj) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof InterfaceC90424Jx)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Subscriber ");
            sbA0k.append(obj);
            throw new ClassCastException(AnonymousClass001.A0e(" must be annotated with @BusSubscriber, it's also possible that a recent conversion to Kotlin in the module was done incorrectly and you must add the generated methods manually", sbA0k));
        }
        InterfaceC90424Jx interfaceC90424Jx = (InterfaceC90424Jx) obj;
        C476527w c476527w = this.A01;
        synchronized (c476527w) {
            c476527w.A00 = 0;
            interfaceC90424Jx.AVq(c476527w);
            for (int i : c476527w.A01) {
                SparseArray sparseArray = this.A00;
                synchronized (sparseArray) {
                    ArrayList arrayList = (ArrayList) sparseArray.get(i);
                    if (arrayList == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new WeakReference(interfaceC90424Jx));
                        sparseArray.put(i, arrayList2);
                    } else {
                        A00(arrayList);
                        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                            arrayList.add(new WeakReference(interfaceC90424Jx));
                        } else {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((Reference) it.next()).get() == interfaceC90424Jx) {
                                    break;
                                }
                            }
                            arrayList.add(new WeakReference(interfaceC90424Jx));
                        }
                    }
                }
            }
        }
    }

    public void A02(Object obj) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof InterfaceC90424Jx)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Subscriber ");
            sbA0k.append(obj);
            throw new ClassCastException(AnonymousClass001.A0e(" must be annotated with @BusSubscriber, it's also possible that a recent conversion to Kotlin in the module was done incorrectly and you must add the generated methods manually", sbA0k));
        }
        InterfaceC90424Jx interfaceC90424Jx = (InterfaceC90424Jx) obj;
        C476527w c476527w = this.A01;
        synchronized (c476527w) {
            c476527w.A00 = 0;
            interfaceC90424Jx.AVq(c476527w);
            for (int i : c476527w.A01) {
                SparseArray sparseArray = this.A00;
                synchronized (sparseArray) {
                    ArrayList arrayList = (ArrayList) sparseArray.get(i);
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            Object next = it.next();
                            C24750yX.A0C(next);
                            Reference reference = (Reference) next;
                            if (reference.get() == interfaceC90424Jx) {
                                reference.clear();
                            }
                        }
                        A00(arrayList);
                        if (arrayList.isEmpty()) {
                            sparseArray.remove(i);
                        }
                    }
                }
            }
        }
    }

    public final void A03(Object obj) {
        ThreadLocal threadLocal;
        if (!(obj instanceof C4GI)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Event ");
            sbA0k.append(obj);
            throw new ClassCastException(AnonymousClass001.A0e(" must be annotated with @BusEvent, it's also possible that a recent conversion to Kotlin in the module was done incorrectly and you must add the generated methods manually", sbA0k));
        }
        C4GI c4gi = (C4GI) obj;
        Boolean bool = true;
        ThreadLocal threadLocal2 = this.A03;
        if (bool.equals(threadLocal2.get())) {
            ThreadLocal threadLocal3 = this.A02;
            Queue arrayDeque = (Queue) threadLocal3.get();
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                threadLocal3.set(arrayDeque);
            }
            arrayDeque.add(c4gi);
            return;
        }
        threadLocal2.set(bool);
        if (c4gi == null) {
            throw AnonymousClass001.A0O();
        }
        do {
            int iAVp = c4gi.AVp();
            SparseArray sparseArray = this.A00;
            synchronized (sparseArray) {
                ArrayList arrayList = (ArrayList) sparseArray.get(iAVp);
                if (arrayList != null) {
                    A00(arrayList);
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    Iterator it = arrayList.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        C24750yX.A0C(next);
                        InterfaceC90424Jx interfaceC90424Jx = (InterfaceC90424Jx) ((WeakReference) next).get();
                        if (interfaceC90424Jx != null) {
                            arrayList2.add(interfaceC90424Jx);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    C24750yX.A0C(it2);
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        C24750yX.A0C(next2);
                        ((InterfaceC90424Jx) next2).AVr(c4gi);
                    }
                }
            }
            threadLocal = this.A02;
            Queue queue = (Queue) threadLocal.get();
            if (queue == null) {
                break;
            } else {
                c4gi = (C4GI) queue.poll();
            }
        } while (c4gi != null);
        threadLocal.set(null);
        threadLocal2.set(false);
    }
}
