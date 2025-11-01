package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.3K7, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3K7 {
    public static final ArrayList A00(C672332t c672332t) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC38141kx abstractC38141kx = c672332t.A00;
        if (abstractC38141kx != null && abstractC38141kx.A0U()) {
            Iterator it = abstractC38141kx.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                String strA0L = ((AbstractC38141kx) it.next()).A0L();
                C24750yX.A0C(strA0L);
                arrayListA0t.add(strA0L);
            }
        }
        return arrayListA0t;
    }

    public static final ArrayList A01(AbstractC38141kx abstractC38141kx) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (abstractC38141kx != null && abstractC38141kx.A0U()) {
            Iterator it = abstractC38141kx.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it.next();
                NL4 nl4 = NL4.A00;
                C24750yX.A0F(abstractC38141kx2);
                C47892Mq2 c47892Mq2A01 = nl4.A01(abstractC38141kx2);
                if (c47892Mq2A01 != null) {
                    arrayListA0t.add(c47892Mq2A01);
                }
            }
        }
        return arrayListA0t;
    }
}
