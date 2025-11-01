package p000X;

/* renamed from: X.GHq */
/* loaded from: classes7.dex */
public final class C34312GHq {
    public final C273418w A00 = ECG.A0G();

    public static final void A00(C34312GHq c34312GHq, String str, String str2) {
        C35291fi c35291fiA08 = ECH.A08(c34312GHq.A00);
        if (C30476EPe.A00 == null) {
            synchronized (C30476EPe.class) {
                if (C30476EPe.A00 == null) {
                    C30476EPe.A00 = new C30476EPe(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30476EPe.A00, str);
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("bump_type", str2);
            abstractC62122riA0G.A03();
        }
    }
}
