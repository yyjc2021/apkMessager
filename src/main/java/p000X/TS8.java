package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TS8 {
    public static final Executor A07 = new ExecutorC59796Txo();
    public int A00;
    public List A01;
    public List A02;
    public Executor A03;
    public final Sf0 A04;
    public final InterfaceC89544Fr A05;
    public final List A06;

    public TS8(AbstractC57285SkJ abstractC57285SkJ, C4K7 c4k7) {
        C64762wY c64762wY = new C64762wY(c4k7);
        synchronized (AbstractC58289T8a.A01) {
            if (AbstractC58289T8a.A00 == null) {
                AbstractC58289T8a.A00 = Executors.newFixedThreadPool(2);
            }
        }
        Executor executor = AbstractC58289T8a.A00;
        Sf0 sf0 = new Sf0();
        sf0.A01 = executor;
        sf0.A00 = abstractC57285SkJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this(sf0, c64762wY);
    }

    public void A00(Runnable runnable, List list) {
        int i = this.A00 + 1;
        this.A00 = i;
        List list2 = this.A01;
        if (list != list2) {
            if (list == null) {
                int size = list2.size();
                this.A01 = null;
                this.A02 = Collections.emptyList();
                this.A05.CPA(0, size);
            } else if (list2 != null) {
                this.A04.A01.execute(new TwL(this, runnable, list2, list, i));
                return;
            } else {
                this.A01 = list;
                this.A02 = Collections.unmodifiableList(list);
                this.A05.C9c(0, list.size());
            }
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public TS8(Sf0 sf0, InterfaceC89544Fr interfaceC89544Fr) {
        this.A06 = new CopyOnWriteArrayList();
        this.A02 = Collections.emptyList();
        this.A05 = interfaceC89544Fr;
        this.A04 = sf0;
        this.A03 = A07;
    }
}
