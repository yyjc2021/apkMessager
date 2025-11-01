package p000X;

import java.util.Iterator;

/* renamed from: X.RVh */
/* loaded from: classes10.dex */
public final class RunnableC54975RVh implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$13";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ QXJ A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;

    public RunnableC54975RVh(C50921Oh3 c50921Oh3, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        this.A00 = c50921Oh3;
        this.A04 = c6jp;
        this.A03 = c6jq;
        this.A01 = qxj;
        this.A02 = c53860QhX;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A04;
            interfaceC56032Rue.CKY(this.A01, this.A02, this.A03, c6jp, this.A05);
        }
    }
}
