package p000X;

import android.net.NetworkInfo;

/* renamed from: X.1ig */
/* loaded from: classes2.dex */
public final class C36971ig {
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01;
    public final C1Ae A02;

    public C36971ig(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00.A00, 67040);
    }

    public final long A00() {
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (C18N.A1X(C1CO.A08(), 36310731573626153L)) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36592206550270573L;
        } else {
            NetworkInfo networkInfo = (NetworkInfo) C18O.A0d(((C124685tx) C273418w.A0D(this.A01)).A00.A00.A00, 131206);
            j = (networkInfo != null && networkInfo.isConnected() && networkInfo.isAvailable() && networkInfo.getType() == 1) ? 36592206543323750L : 36592206543258213L;
        }
        return C18N.A0B(interfaceC90164IoA08, j);
    }
}
