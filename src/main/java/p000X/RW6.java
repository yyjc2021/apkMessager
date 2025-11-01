package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class RW6 implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$37";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ C6PD A03;
    public final /* synthetic */ C6PD A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public RW6(C50921Oh3 c50921Oh3, C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
        this.A01 = c50921Oh3;
        this.A03 = c6pd;
        this.A04 = c6pd2;
        this.A00 = j;
        this.A06 = str;
        this.A07 = list;
        this.A05 = str2;
        this.A02 = c53860QhX;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6PD c6pd = this.A03;
            C6PD c6pd2 = this.A04;
            long j = this.A00;
            String str = this.A06;
            List list = this.A07;
            interfaceC56032Rue.Cb2(this.A02, c6pd, c6pd2, str, this.A05, list, j);
        }
    }
}
