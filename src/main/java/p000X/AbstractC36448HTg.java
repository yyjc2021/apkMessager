package p000X;

import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.HTg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36448HTg {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public final ThreadLocal A01 = new ThreadLocal();

    public static void A02(EnumC105054wK enumC105054wK, C6IC c6ic) {
        c6ic.A0A(new C6IF(enumC105054wK));
    }

    public static void A03(EnumC105054wK enumC105054wK, C6IC c6ic, int i) {
        c6ic.A0A(new C6JU(enumC105054wK, i));
    }

    public void A04(InterfaceC21871Abq interfaceC21871Abq) {
        ThreadLocal threadLocal = this.A01;
        Queue arrayDeque = (Queue) threadLocal.get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            threadLocal.set(arrayDeque);
        }
        if (!arrayDeque.isEmpty()) {
            arrayDeque.add(interfaceC21871Abq);
            return;
        }
        arrayDeque.add(interfaceC21871Abq);
        while (!arrayDeque.isEmpty()) {
            try {
                A05((InterfaceC21871Abq) arrayDeque.peek());
            } finally {
                arrayDeque.remove();
            }
        }
    }

    public void A05(InterfaceC21871Abq interfaceC21871Abq) {
        A06(interfaceC21871Abq, interfaceC21871Abq.getClass());
    }

    public final void A06(InterfaceC21871Abq interfaceC21871Abq, Class cls) {
        Collection collection = (Collection) this.A00.get(cls);
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((Reference) it.next()).get() == null) {
                    it.remove();
                }
            }
            if (collection.isEmpty()) {
                return;
            }
            A07(interfaceC21871Abq, ImmutableList.copyOf(collection));
        }
    }

    public void A07(InterfaceC21871Abq interfaceC21871Abq, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HVH hvh = (HVH) AbstractC36438HSt.A0t(it);
            if (hvh != null && hvh.A04()) {
                hvh.A06(interfaceC21871Abq);
            }
        }
    }

    public void A08(HVH hvh) {
        Collection collection;
        if (hvh == null || (collection = (Collection) this.A00.get(hvh.A05())) == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == hvh) {
                reference.clear();
                it.remove();
                return;
            }
        }
    }

    public boolean A09(HVH hvh) {
        if (hvh != null) {
            Class clsA05 = hvh.A05();
            ConcurrentHashMap concurrentHashMap = this.A00;
            Queue concurrentLinkedQueue = (Queue) concurrentHashMap.get(clsA05);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                Queue queue = (Queue) concurrentHashMap.putIfAbsent(clsA05, concurrentLinkedQueue);
                if (queue != null) {
                    concurrentLinkedQueue = queue;
                }
            }
            Iterator it = concurrentLinkedQueue.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                if (reference.get() == hvh) {
                    z = true;
                } else if (reference.get() == null) {
                    it.remove();
                }
            }
            if (!z) {
                return concurrentLinkedQueue.add(new WeakReference(hvh));
            }
        }
        return false;
    }
}
