package p000X;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.8Ia */
/* loaded from: classes5.dex */
public final class C175718Ia implements C8IZ {
    public static final ReentrantLock A02 = new ReentrantLock();
    public static volatile C175718Ia A03;
    public InterfaceC22156Agk A00;
    public final CopyOnWriteArrayList A01 = new CopyOnWriteArrayList();

    public C175718Ia(InterfaceC22156Agk interfaceC22156Agk) {
        this.A00 = interfaceC22156Agk;
        InterfaceC22156Agk interfaceC22156Agk2 = this.A00;
        if (interfaceC22156Agk2 != null) {
            interfaceC22156Agk2.Cyt(new InterfaceC21924Aci() { // from class: X.8If
                @Override // p000X.InterfaceC21924Aci
                public void Cex(Activity activity, C1920993o c1920993o) {
                    Iterator it = this.A00.A01.iterator();
                    while (it.hasNext()) {
                        C207519t4 c207519t4 = (C207519t4) it.next();
                        if (C24750yX.areEqual(c207519t4.A01, activity)) {
                            C24750yX.A0G(c1920993o, 0);
                            c207519t4.A00 = c1920993o;
                            c207519t4.A03.execute(new AR7(c1920993o, c207519t4));
                        }
                    }
                }
            });
        }
    }

    @Override // p000X.C8IZ
    public void CmN(Context context, C0U1 c0u1, Executor executor) {
        Activity activity;
        Object next;
        C1920993o c1920993o;
        C24750yX.A0G(context, 0);
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            c0u1.accept(new C1920993o(C17700kr.A00));
            return;
        }
        ReentrantLock reentrantLock = A02;
        reentrantLock.lock();
        try {
            InterfaceC22156Agk interfaceC22156Agk = this.A00;
            if (interfaceC22156Agk == null) {
                c0u1.accept(new C1920993o(C17700kr.A00));
            } else {
                CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
                boolean z = false;
                if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (C24750yX.areEqual(((C207519t4) it.next()).A01, activity)) {
                            z = true;
                            break;
                        }
                    }
                }
                C207519t4 c207519t4 = new C207519t4(activity, c0u1, executor);
                copyOnWriteArrayList.add(c207519t4);
                if (z) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                            if (activity.equals(((C207519t4) next).A01)) {
                                break;
                            }
                        }
                    }
                    C207519t4 c207519t42 = (C207519t4) next;
                    if (c207519t42 != null && (c1920993o = c207519t42.A00) != null) {
                        c207519t4.A00 = c1920993o;
                        c207519t4.A03.execute(new AR7(c1920993o, c207519t4));
                    }
                } else {
                    interfaceC22156Agk.Cev(activity);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C8IZ
    public void DGw(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        synchronized (A02) {
            InterfaceC22156Agk interfaceC22156Agk = this.A00;
            if (interfaceC22156Agk != null) {
                ArrayList arrayList = new ArrayList();
                CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C207519t4 c207519t4 = (C207519t4) it.next();
                    if (c207519t4.A02 == c0u1) {
                        arrayList.add(c207519t4);
                    }
                }
                copyOnWriteArrayList.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((C207519t4) it2.next()).A01;
                    if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (C24750yX.areEqual(((C207519t4) it3.next()).A01, activity)) {
                                break;
                            }
                        }
                    }
                    interfaceC22156Agk.Cew(activity);
                }
            }
        }
    }
}
