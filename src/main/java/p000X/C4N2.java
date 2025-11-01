package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4N2 */
/* loaded from: classes3.dex */
public abstract class C4N2 implements InterfaceC164817mo {
    public final C1279360w A00;
    public final C4N1 A01;
    public final C1281761v A02;
    public final C4CM A03;

    public C4N2(C1279360w c1279360w, C1281761v c1281761v, C4CM c4cm) {
        synchronized (c1279360w) {
            c1279360w.A02.add(this);
        }
        this.A00 = c1279360w;
        this.A03 = c4cm;
        this.A02 = c1281761v;
        this.A01 = c1279360w.A01;
    }

    public static void A00(C4N2 c4n2) {
        int iIntValue;
        ArrayList arrayList;
        C118935ir c118935ir = C118935ir.A03;
        String strA03 = c4n2.A01.A03();
        synchronized (c118935ir.A02) {
            iIntValue = ((Integer) c118935ir.A00.getOrDefault(strA03, 0)).intValue();
        }
        if (iIntValue <= 0) {
            List list = c4n2.A02.A00;
            if (list == null || list.isEmpty()) {
                C1279360w c1279360w = c4n2.A00;
                synchronized (c1279360w) {
                    arrayList = new ArrayList(c1279360w.A02);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC164817mo interfaceC164817mo = (InterfaceC164817mo) it.next();
                    if (interfaceC164817mo instanceof C4N2) {
                        ((C4N2) interfaceC164817mo).A05();
                    }
                }
            }
        }
    }

    public abstract void A05();

    @Override // p000X.InterfaceC164817mo
    public C1279360w AiV() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164817mo
    public final void destroy() {
        C4CM c4cm = this.A03;
        if (c4cm.BZf()) {
            A00(this);
        } else {
            c4cm.Chr(new Runnable() { // from class: X.6es
                public static final String __redex_internal_original_name = "CleanupInternalData$1";

                public RunnableC138856es() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C4N2.A00(this.A00);
                }
            }, "CleanupDelegateData_destroyData");
        }
    }
}
