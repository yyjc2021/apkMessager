package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TuP */
/* loaded from: classes11.dex */
public final class RunnableC59634TuP implements Runnable {
    public static final String __redex_internal_original_name = "AsyncListDiffer$1$2";
    public final /* synthetic */ TwL A00;
    public final /* synthetic */ C2QH A01;

    public RunnableC59634TuP(TwL twL, C2QH c2qh) {
        this.A00 = twL;
        this.A01 = c2qh;
    }

    @Override // java.lang.Runnable
    public void run() {
        TwL twL = this.A00;
        TS8 ts8 = twL.A01;
        if (ts8.A00 == twL.A00) {
            List list = twL.A03;
            C2QH c2qh = this.A01;
            Runnable runnable = twL.A02;
            ts8.A01 = list;
            ts8.A02 = Collections.unmodifiableList(list);
            c2qh.A01(ts8.A05);
            Iterator it = ts8.A06.iterator();
            while (it.hasNext()) {
                it.next();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
