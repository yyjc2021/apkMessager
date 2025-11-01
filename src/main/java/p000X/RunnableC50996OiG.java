package p000X;

import java.util.Iterator;

/* renamed from: X.OiG */
/* loaded from: classes10.dex */
public final class RunnableC50996OiG implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$38";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC50996OiG(C50921Oh3 c50921Oh3, C53860QhX c53860QhX, String str, String str2, String str3, long j) {
        this.A01 = c50921Oh3;
        this.A00 = j;
        this.A05 = str;
        this.A02 = c53860QhX;
        this.A03 = str2;
        this.A04 = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            long j = this.A00;
            interfaceC56032Rue.C3Z(this.A02, this.A05, this.A03, this.A04, j);
        }
    }
}
