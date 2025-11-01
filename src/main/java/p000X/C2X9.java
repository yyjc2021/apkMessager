package p000X;

import com.facebook.msys.mci.SessionedNotificationCenter;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.2X9 */
/* loaded from: classes2.dex */
public final class C2X9 implements C46F {
    public SessionedNotificationCenter A00;
    public final C4BH A01;
    public final InterfaceC50553OYf A02;

    public C2X9() {
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(5L, TimeUnit.MINUTES);
        this.A02 = c31701Wa.A02();
        this.A01 = new C62412sB(this, 0);
    }

    public static final C0WC A00(C2X9 c2x9, long j) {
        C0WC c0vw;
        InterfaceC50553OYf interfaceC50553OYf = c2x9.A02;
        Long lValueOf = Long.valueOf(j);
        C0WC c0wc = (C0WC) interfaceC50553OYf.AsH(lValueOf);
        if (c0wc != null) {
            return c0wc;
        }
        synchronized (interfaceC50553OYf) {
            c0vw = (C0WC) interfaceC50553OYf.AsH(lValueOf);
            if (c0vw == null) {
                c0vw = new C0VW(new C5RG(j));
                interfaceC50553OYf.Cju(lValueOf, c0vw);
            }
        }
        return c0vw;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.32y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    public static final void A01(C2X9 c2x9, Map map) {
        Number number;
        ?? r6;
        long j;
        InterfaceC44357KvK interfaceC44357KvK;
        if (map != null) {
            Object obj = map.get("attachment_pk");
            if (!(obj instanceof Long) || (number = (Number) obj) == null) {
                return;
            }
            long jLongValue = number.longValue();
            C0WC c0wcA00 = A00(c2x9, jLongValue);
            InterfaceC44357KvK interfaceC44357KvK2 = (InterfaceC44357KvK) c0wcA00.getValue();
            if (interfaceC44357KvK2 instanceof C672732y) {
                interfaceC44357KvK = interfaceC44357KvK2;
            } else {
                if (interfaceC44357KvK2 instanceof C5RI) {
                    C5RI c5ri = (C5RI) interfaceC44357KvK2;
                    long j2 = c5ri.A02;
                    j = c5ri.A01;
                    C672732y c672732y = new C672732y();
                    r6.A00 = jLongValue;
                    r6.A02 = j2;
                    r6 = c672732y;
                } else {
                    j = 0;
                    Object obj2 = new Object();
                    r6.A00 = jLongValue;
                    r6.A02 = 0L;
                    r6 = obj2;
                }
                r6.A01 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44357KvK = r6;
            }
            c0wcA00.AH4(interfaceC44357KvK2, interfaceC44357KvK);
        }
    }
}
