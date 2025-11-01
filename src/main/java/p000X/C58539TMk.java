package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58539TMk {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public AbstractC57151Sh4 A05;
    public U75 A06;
    public List A07;
    public Map A08;
    public boolean A09;
    public boolean A0A;

    public C58539TMk(C58539TMk c58539TMk) {
        this.A05 = c58539TMk.A05;
        this.A06 = c58539TMk.A06;
        this.A00 = c58539TMk.A00;
        this.A01 = c58539TMk.A01;
        this.A02 = c58539TMk.A02;
        this.A03 = c58539TMk.A03;
        this.A04 = c58539TMk.A04;
        this.A07 = AnonymousClass001.A0v(c58539TMk.A07);
        this.A08 = new HashMap(c58539TMk.A08.size());
        Iterator itA12 = AnonymousClass001.A12(c58539TMk.A08);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            AbstractC58556TRv abstractC58556TRvA00 = A00((Class) entryA13.getKey());
            ((AbstractC58556TRv) entryA13.getValue()).A02(abstractC58556TRvA00);
            this.A08.put(entryA13.getKey(), abstractC58556TRvA00);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static AbstractC58556TRv A00(Class cls) {
        try {
            return (AbstractC58556TRv) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            if (e instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e);
            }
            if (e instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e);
            }
            if (e instanceof ReflectiveOperationException) {
                throw new IllegalArgumentException("Linkage exception", e);
            }
            throw new RuntimeException(e);
        }
    }

    public final AbstractC58556TRv A01(Class cls) {
        Map map = this.A08;
        AbstractC58556TRv abstractC58556TRv = (AbstractC58556TRv) map.get(cls);
        if (abstractC58556TRv != null) {
            return abstractC58556TRv;
        }
        AbstractC58556TRv abstractC58556TRvA00 = A00(cls);
        map.put(cls, abstractC58556TRvA00);
        return abstractC58556TRvA00;
    }

    public final void A02(AbstractC58556TRv abstractC58556TRv) {
        C1ZW.A02(abstractC58556TRv);
        Class<?> cls = abstractC58556TRv.getClass();
        if (cls.getSuperclass() != AbstractC58556TRv.class) {
            throw new IllegalArgumentException();
        }
        abstractC58556TRv.A02(A01(cls));
    }
}
