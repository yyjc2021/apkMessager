package p000X;

import android.content.Context;
import android.opengl.EGL14;

/* loaded from: classes10.dex */
public final class QX0 {
    public static final Object A05 = AnonymousClass001.A0S();
    public Context A00;
    public QEF A01;
    public C8DN A02;
    public QH2 A03;
    public InterfaceC55681Rmi A04;

    public static C8DN A00(QX0 qx0) {
        QH2 qh2 = qx0.A03;
        C8DN c8dn = (C8DN) qh2.A00.get(QH2.A0D);
        if (c8dn != null) {
            return c8dn;
        }
        Object obj = qh2.A00.get(QH2.A06);
        AnonymousClass066.A00(obj);
        if (!AnonymousClass001.A1U(obj)) {
            return null;
        }
        if (qx0.A02 == null) {
            Object objA0t = AbstractC50864Ofz.A0t(qh2, QH2.A02, A05);
            Object obj2 = qh2.A00.get(QH2.A09);
            AnonymousClass066.A00(obj2);
            C8DN c8dnA02 = C8DM.A02(objA0t, AnonymousClass001.A01(obj2));
            qx0.A02 = c8dnA02;
            c8dnA02.A0B(EGL14.EGL_NO_CONTEXT, 1);
        }
        return qx0.A02;
    }
}
