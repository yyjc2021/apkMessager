package p000X;

/* renamed from: X.JkE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41598JkE {
    public MX4 A00;
    public MX4 A01;

    public static final MX4 A00(C41598JkE c41598JkE) {
        MX4 mx4;
        MX4 mx42 = c41598JkE.A00;
        if (mx42 == null || (mx4 = c41598JkE.A01) == null) {
            return null;
        }
        Throwable th = mx42.A01;
        Throwable th2 = th;
        if (th == null) {
            th2 = null;
        }
        Throwable th3 = mx4.A01;
        Throwable th4 = th3 != null ? th3 : null;
        if (th != null || th3 != null) {
            if (th4 != null) {
                th2 = th4;
            }
            return N6Z.A01(th2);
        }
        Object obj = mx42.A00;
        C24750yX.A0F(obj);
        MX4 mx43 = c41598JkE.A01;
        C24750yX.A0F(mx43);
        Object obj2 = mx43.A00;
        C24750yX.A0F(obj2);
        return N6Z.A00(AbstractC165617oR.A0y((String) obj, (String) obj2));
    }
}
