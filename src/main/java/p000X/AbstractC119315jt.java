package p000X;

/* renamed from: X.5jt */
/* loaded from: classes4.dex */
public abstract class AbstractC119315jt {
    public static final InterfaceC22154Age A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    static {
        InterfaceC22154Age interfaceC22154Age;
        boolean property = 0;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
        }
        if (property != 0) {
            property = Boolean.parseBoolean(property);
            if (property != 0) {
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C17K c17k = AbstractC42631u1.A00;
                if (!(c17k instanceof InterfaceC22154Age)) {
                    c17k = RunnableC119325ju.A00;
                }
                interfaceC22154Age = (InterfaceC22154Age) c17k;
            }
            A00 = interfaceC22154Age;
        }
        interfaceC22154Age = RunnableC119325ju.A00;
        A00 = interfaceC22154Age;
    }
}
