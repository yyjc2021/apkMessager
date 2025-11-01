package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.5LB */
/* loaded from: classes4.dex */
public class C5LB {
    public final C1CI A01 = (C1CI) C272118f.A01(16424);
    public final Executor A02 = (Executor) C272118f.A01(16426);
    public final ArrayListMultimap A00 = new ArrayListMultimap();

    @NeverInline
    public C5LB() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x001b, code lost:
    
        r3.remove(r6, r1);
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.5LB) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A00(C4AW c4aw, C5LB c5lb, Object obj) {
        synchronized (c5lb) {
            ArrayListMultimap arrayListMultimap = c5lb.A00;
            Iterator it = arrayListMultimap.AWR(obj).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C475727j c475727j = (C475727j) it.next();
                if (c475727j.A00 == c4aw) {
                    break;
                }
            }
        }
    }

    private void A01(C4AW c4aw, ListenableFuture listenableFuture, Object obj, Executor executor) {
        C475727j c475727j = new C475727j(c4aw, listenableFuture);
        synchronized (this) {
            this.A00.Cjv(obj, c475727j);
        }
        C1E6.A0E(c475727j.A00, c475727j.A01, executor);
    }

    public synchronized void A02() {
        while (true) {
            ArrayListMultimap arrayListMultimap = this.A00;
            if (!arrayListMultimap.isEmpty()) {
                A06(arrayListMultimap.keySet().iterator().next());
            }
        }
    }

    public void A03(final C4AW c4aw, ListenableFuture listenableFuture, final Object obj) {
        A01(new C4NK(c4aw, this, obj) { // from class: X.4Ql
            public final /* synthetic */ C5LB A00;

            {
                this.A00 = this;
            }

            @Override // p000X.C4NK, p000X.C4LW
            public void onSuccess(Object obj2) {
                ArrayListMultimap arrayListMultimap;
                Object obj3;
                ArrayList arrayListA02;
                C5LB c5lb = this.A00;
                synchronized (c5lb) {
                    arrayListMultimap = c5lb.A00;
                    obj3 = this.A01;
                    arrayListA02 = AbstractC29301Ir.A02(arrayListMultimap.AWR(obj3));
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA02.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C475727j c475727j = (C475727j) it.next();
                    if (c475727j.A00 != this) {
                        arrayListA0t.add(c475727j);
                    } else if (!BWW()) {
                        synchronized (c5lb) {
                            Iterator it2 = arrayListA0t.iterator();
                            while (it2.hasNext()) {
                                C475727j c475727j2 = (C475727j) it2.next();
                                c475727j2.A00(false);
                                arrayListMultimap.remove(obj3, c475727j2);
                            }
                        }
                        super.onSuccess(obj2);
                        return;
                    }
                }
                super.onSuccess(obj2);
            }
        }, listenableFuture, obj, this.A02);
    }

    public void A04(C4AW c4aw, ListenableFuture listenableFuture, Object obj) {
        this.A01.A01();
        A06(obj);
        A01(new C4NK(c4aw, this, obj), listenableFuture, obj, this.A02);
    }

    public void A05(C4AW c4aw, ListenableFuture listenableFuture, Object obj, Executor executor) {
        A06(obj);
        A01(new C4NK(c4aw, this, obj), listenableFuture, obj, executor);
    }

    public void A06(Object obj) {
        ArrayListMultimap arrayListMultimap;
        ArrayList arrayListA02;
        if (A09(obj)) {
            synchronized (this) {
                arrayListMultimap = this.A00;
                arrayListA02 = AbstractC29301Ir.A02(arrayListMultimap.AWR(obj));
            }
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                ((C475727j) it.next()).A00(false);
            }
            synchronized (this) {
                arrayListMultimap.CoB(obj);
            }
        }
    }

    public synchronized boolean A07() {
        return !this.A00.isEmpty();
    }

    public boolean A08(C4AW c4aw, Object obj, Callable callable) {
        this.A01.A01();
        if (A09(obj)) {
            return false;
        }
        Executor executor = this.A02;
        try {
            A01(new C4NK(c4aw, this, obj), (ListenableFuture) C0w1.A02("TasksManager", callable, 0).call(), obj, executor);
            return true;
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public synchronized boolean A09(Object obj) {
        return ((AbstractMapBasedMultimap) this.A00).A01.containsKey(obj);
    }
}
