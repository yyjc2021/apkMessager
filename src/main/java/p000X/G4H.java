package p000X;

/* loaded from: classes7.dex */
public final class G4H {
    public C30769Ebg A00;
    public C40812JTn A01;
    public FDv A02;
    public L02 A03;
    public C118825ig A04;

    public static FDv A00(G4H g4h) {
        String strA0t;
        char cCharAt;
        FDv fDv = g4h.A02;
        if (fDv != null) {
            return fDv;
        }
        C30769Ebg c30769Ebg = g4h.A00;
        HT4 ht4A0J = C18N.A0J(c30769Ebg, C58462jc.class, 107944136, 408868837);
        if (ht4A0J == null || (strA0t = c30769Ebg.A0t(-415170268)) == null || (cCharAt = strA0t.charAt(0)) == 0) {
            return null;
        }
        FEO feoA01 = FDv.A01(g4h.A04.A00);
        FDv fDv2 = feoA01.A01;
        fDv2.A04 = null;
        fDv2.A03 = cCharAt;
        feoA01.A02.set(0);
        feoA01.A01.A09 = ht4A0J.A0t(3433509);
        feoA01.A02.set(2);
        String strA0t2 = ht4A0J.A0t(-995427962);
        FDv fDv3 = feoA01.A01;
        fDv3.A08 = strA0t2;
        feoA01.A02.set(1);
        fDv3.A06 = null;
        fDv3.A0A = null;
        fDv3.A01 = 0;
        fDv3.A07 = null;
        fDv3.A02 = 0;
        L02 l02 = g4h.A03;
        if (l02 != null) {
            l02.DFs(new H92(feoA01));
        }
        FDv fDvA00 = feoA01.A00();
        g4h.A02 = fDvA00;
        return fDvA00;
    }
}
