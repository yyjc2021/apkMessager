package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DAk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27855DAk {
    public static final C27855DAk A01 = new C27855DAk();
    public static final C273418w A00 = AbstractC165607oQ.A0L();

    public static final void A00(int i) {
        C273418w.A0C(A00).markerStart(i, true);
    }

    public static final void A01(int i, short s) {
        C273418w.A0C(A00).markerEnd(i, s);
    }

    @NeverInline
    public static final void A02(String str, int i) {
        C273418w.A0C(A00).markerPoint(i, str);
    }

    public static final void A03(String str, String str2, int i) {
        C273418w.A0C(A00).markerAnnotate(i, str, str2);
    }

    public final void A04(Integer num) {
        C24750yX.A0G(num, 0);
        AbstractC26261CaW.A00(num, 400886041);
    }

    public final void A05(String str, String str2) {
        C18P.A1I(str, str2);
        A00(400886041);
        A03("screen_name", str, 400886041);
        A03("mutating", str2, 400886041);
    }
}
