package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8PQ */
/* loaded from: classes5.dex */
public final class C8PQ {
    public volatile String A02;
    public final CopyOnWriteArraySet A01 = new CopyOnWriteArraySet();
    public final C273418w A00 = C273518x.A00(16424);

    @NeverInline
    public static final void A00(final C8PQ c8pq, final String str) {
        if (C24750yX.areEqual(c8pq.A02, str)) {
            return;
        }
        c8pq.A02 = str;
        ((C1CI) c8pq.A00.A00.get()).A04(new Runnable() { // from class: X.8MV
            public static final String __redex_internal_original_name = "ActiveLocalCallIdState$dispatchUpdate$1";

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArraySet copyOnWriteArraySet = this.A00.A01;
                String str2 = str;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((C175208Ft) it.next()).A00(str2);
                }
            }
        });
    }

    @NeverInline
    public final void A01(final C175208Ft c175208Ft) {
        C24750yX.A0G(c175208Ft, 0);
        this.A01.add(c175208Ft);
        final String str = this.A02;
        if (str != null) {
            ((C1CI) this.A00.A00.get()).A04(new Runnable() { // from class: X.8GA
                public static final String __redex_internal_original_name = "ActiveLocalCallIdState$addListener$1$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c175208Ft.A00(str);
                }
            });
        }
    }
}
