package p000X;

/* renamed from: X.Rbr */
/* loaded from: classes10.dex */
public final class C55178Rbr extends RuntimeException {
    public static void A00(QjH qjH, String str, Throwable th) {
        C55178Rbr c55178Rbr = new C55178Rbr(str, th);
        QEF qef = qjH.A04;
        C51779P2k c51779P2k = new C51779P2k(31000, c55178Rbr);
        C51665OxI c51665OxI = qef.A00;
        InterfaceC55628Rlq interfaceC55628Rlq = c51665OxI.A02;
        if (interfaceC55628Rlq != null) {
            interfaceC55628Rlq.CE1(c51779P2k);
        }
        C51665OxI.A01(c51665OxI, c51779P2k);
    }
}
