package p000X;

/* renamed from: X.26D */
/* loaded from: classes2.dex */
public abstract class C26D {
    public static final C26u A00(C41681s6 c41681s6) {
        return A01(c41681s6, null, 0);
    }

    public static final C26u A01(C41681s6 c41681s6, String str, int i) {
        if (c41681s6 == null) {
            throw C18N.A0j();
        }
        C26T c26t = new C26T(str);
        C26u c26u = new C26u(c26t, c41681s6, 0, i);
        c26u.A00 = c26t;
        return c26u;
    }
}
