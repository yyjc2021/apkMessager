package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.KZq */
/* loaded from: classes8.dex */
public final class RunnableC43146KZq implements Runnable {
    public static final String __redex_internal_original_name = "NTAsyncActionController$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C42010Jtj A02;
    public final /* synthetic */ L02 A03;
    public final /* synthetic */ C118825ig A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ List A06;

    public RunnableC43146KZq(C42010Jtj c42010Jtj, L02 l02, C118825ig c118825ig, List list, List list2, int i, int i2) {
        this.A02 = c42010Jtj;
        this.A04 = c118825ig;
        this.A06 = list;
        this.A05 = list2;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = l02;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        try {
            C118825ig c118825ig = this.A04;
            List list = this.A06;
            if (!C0DB.A01(list)) {
                ArrayList arrayListA0r = C18O.A0r(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA0r.add(C36597Ha8.A04(AbstractC36435HSq.A14(it), c118825ig));
                }
                C42010Jtj.A03(c118825ig, arrayListA0r);
            }
            List list2 = this.A05;
            C42010Jtj c42010Jtj = this.A02;
            LinkedList linkedList = c42010Jtj.A0B;
            AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43068KWq(c118825ig, list2, linkedList));
            ArrayList arrayList = c42010Jtj.A02;
            if (arrayList.isEmpty()) {
                return;
            }
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            int i = this.A01;
            while (true) {
                i++;
                if (i >= iIntValue) {
                    return;
                }
                C58462jc c58462jc = (C58462jc) c42010Jtj.A01.get(i);
                if (c58462jc != null) {
                    AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43068KWq(c118825ig, c58462jc.A0c(2091818132, I8R.class, -962909262), linkedList));
                }
            }
        } catch (Exception e) {
            C42010Jtj.A02(this.A02, this.A03, e, this.A00);
            throw e;
        }
    }
}
