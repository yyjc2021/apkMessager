package p000X;

/* renamed from: X.Sv5, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57783Sv5 {
    public static boolean A00;

    public static final boolean A00() {
        Object c0ak;
        try {
            c0ak = TS2.A00();
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0Q("MLKitInitializer", thA00, "MlKitContext loading failed");
        }
        return ((c0ak instanceof C0AK) || c0ak == null) ? false : true;
    }
}
