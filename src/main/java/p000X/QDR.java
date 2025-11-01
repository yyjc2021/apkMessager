package p000X;

/* loaded from: classes10.dex */
public abstract class QDR {
    public static final InterfaceC55756Ro0 A00;
    public static final InterfaceC55756Ro0 A01;
    public static final InterfaceC55756Ro0 A02;
    public static final boolean A03;

    static {
        boolean z;
        InterfaceC55756Ro0 interfaceC55756Ro0;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        A03 = z;
        if (z) {
            A00 = PR7.A01;
            A02 = PR8.A01;
            interfaceC55756Ro0 = C51990PQz.A01;
        } else {
            interfaceC55756Ro0 = null;
        }
        A01 = interfaceC55756Ro0;
    }
}
