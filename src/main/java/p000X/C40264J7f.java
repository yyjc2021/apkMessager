package p000X;

import android.content.Context;

/* renamed from: X.J7f */
/* loaded from: classes8.dex */
public final class C40264J7f {
    public Context A00;
    public InterfaceC44221Kt3 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public String A06;
    public String A07;
    public L0J A08;

    public void A00(String str) {
        L0J k9l;
        C28991He c28991HeA0N = C18O.A0N();
        C35291fi c35291fi = (C35291fi) this.A04.get();
        if (C37651HuQ.A00 == null) {
            synchronized (C37651HuQ.class) {
                if (C37651HuQ.A00 == null) {
                    C37651HuQ.A00 = new C37651HuQ(c35291fi);
                }
            }
        }
        C37651HuQ.A00.A03(new C2R7(str));
        C0M4 c0m4 = this.A02;
        C40691qE c40691qEA0t = AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c0m4)).A0B);
        String strA00 = C18M.A00(51);
        if (!c40691qEA0t.A06(strA00)) {
            this.A01.Buc();
            return;
        }
        if (AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c0m4)).A0B).A06("semi_free_messenger_received_interstitial")) {
            this.A07 = "semi_free_messenger_received_interstitial";
            k9l = new K9T(this, c28991HeA0N);
        } else {
            this.A07 = strA00;
            k9l = new K9L(this);
        }
        this.A08 = k9l;
        ((C41719JmP) this.A05.get()).A01(this.A00, this.A08, this.A07);
    }
}
