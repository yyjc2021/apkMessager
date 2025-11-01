package p000X;

/* renamed from: X.GHl */
/* loaded from: classes7.dex */
public final class C34307GHl {
    public final C273418w A00 = ECG.A0G();

    public static final void A00(C34307GHl c34307GHl, String str) {
        C2R7 c2r7A0H = ECF.A0H(str);
        C35291fi c35291fiA08 = ECH.A08(c34307GHl.A00);
        if (EPO.A00 == null) {
            synchronized (EPO.class) {
                if (EPO.A00 == null) {
                    EPO.A00 = new EPO(c35291fiA08);
                }
            }
        }
        EPO.A00.A03(c2r7A0H);
    }
}
