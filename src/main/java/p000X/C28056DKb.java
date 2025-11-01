package p000X;

/* renamed from: X.DKb */
/* loaded from: classes6.dex */
public final class C28056DKb implements EA3 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    @Override // p000X.EA3
    public void BgN(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_order_history_thread_details_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            AbstractC22357AkI.A1A(c62112rgA0A, j2);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.EA3
    public void BhL(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_order_history_thread_details_see_more_button_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            AbstractC22357AkI.A1A(c62112rgA0A, j2);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.EA3
    public void BhW(long j, long j2, long j3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_order_history_thread_details_order_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            AbstractC22357AkI.A1A(c62112rgA0A, j2);
            c62112rgA0A.A6X("order_id", Long.valueOf(j3));
            c62112rgA0A.Beo();
        }
    }
}
