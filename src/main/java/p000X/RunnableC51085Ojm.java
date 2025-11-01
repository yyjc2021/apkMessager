package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ojm */
/* loaded from: classes10.dex */
public final class RunnableC51085Ojm implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$16";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C6PD A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ boolean A05;

    public RunnableC51085Ojm(C50921Oh3 c50921Oh3, C6PD c6pd, String str, List list, long j, boolean z) {
        this.A01 = c50921Oh3;
        this.A02 = c6pd;
        this.A00 = j;
        this.A03 = str;
        this.A04 = list;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6PD c6pd = this.A02;
            long j = this.A00;
            String str = this.A03;
            List arrayList = this.A04;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            interfaceC56032Rue.C1s(c6pd, str, arrayList, j, this.A05);
        }
    }
}
