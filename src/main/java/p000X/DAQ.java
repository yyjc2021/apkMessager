package p000X;

/* loaded from: classes6.dex */
public final class DAQ {
    public static String A00;
    public static boolean A01;
    public static boolean A02;
    public static boolean A03;
    public static final DAQ A05 = new DAQ();
    public static final C273418w A04 = AbstractC165607oQ.A0L();

    public static final void A00(int i) {
        C273418w.A0C(A04).markerStart(i, true);
    }

    public static final void A01(String str, int i) {
        C273418w.A0C(A04).markerPoint(i, str);
    }

    public static final void A02(String str, String str2, int i) {
        C273418w.A0C(A04).markerAnnotate(i, str, str2);
    }

    public final void A03(Integer num) {
        C24750yX.A0G(num, 0);
        C273418w.A0C(A04).markerEnd(283786096, AbstractC26262CaX.A00(num));
    }

    public final void A04(Integer num, String str) {
        C24750yX.A0G(num, 0);
        if (num == C0RG.A01 && str != null) {
            A02("failure_reason", str, 283782488);
        }
        C273418w.A0C(A04).markerEnd(283782488, AbstractC26262CaX.A00(num));
    }

    public final void A05(Integer num, String str) {
        C24750yX.A0G(num, 0);
        if (C24750yX.areEqual(str, A00)) {
            C273418w.A0C(A04).markerEnd(283779930, AbstractC26262CaX.A00(num));
            A00 = null;
        }
    }
}
