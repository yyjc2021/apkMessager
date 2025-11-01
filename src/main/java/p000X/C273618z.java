package p000X;

import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.18z */
/* loaded from: classes2.dex */
public class C273618z {
    public ArrayList A00;
    public boolean A01;
    public final String A02;

    public C273618z(String str) {
        this.A02 = str;
        this.A00 = new ArrayList();
        Systrace.A03(8L, str, 0);
    }

    private final void A00() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = this.A00;
            this.A00 = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            AbstractC68673Co abstractC68673Co = (AbstractC68673Co) next;
            abstractC68673Co.A00().execute(new Runnable() { // from class: X.1Yc
                public static final String __redex_internal_original_name = "AppInitLock$notifyListeners$2";

                public RunnableC32121Yc() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    abstractC68673Co.A01();
                }
            });
        }
    }

    public final void A01() {
        synchronized (this) {
            if (!this.A01) {
                Systrace.A05(8L, this.A02, 0);
            }
            this.A01 = true;
            notifyAll();
        }
        A00();
    }

    public synchronized void A02() {
        while (!this.A01) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
    }

    public final void A03(AbstractC68673Co abstractC68673Co) {
        boolean z;
        synchronized (this) {
            if (!this.A00.contains(abstractC68673Co)) {
                this.A00.add(abstractC68673Co);
            }
            z = this.A01;
        }
        if (z) {
            A00();
        }
    }

    public synchronized boolean A04() {
        return this.A01;
    }

    public C273618z() {
        this("App Init Lock Held");
    }
}
