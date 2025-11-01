package p000X;

/* renamed from: X.Fg9 */
/* loaded from: classes7.dex */
public final class C32965Fg9 {
    public C273418w A00;
    public String A01;

    public final void A00() {
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "graph_phone_book_session_end");
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, String.valueOf(this.A01));
                c62112rgA0A.Beo();
            }
            this.A01 = null;
        }
    }

    public final void A01(int i) {
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1371));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, String.valueOf(this.A01));
                C62112rg.A07(c62112rgA0A, "action", i);
                c62112rgA0A.Beo();
            }
        }
    }
}
