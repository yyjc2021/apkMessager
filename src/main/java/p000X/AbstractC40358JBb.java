package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JBb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40358JBb {
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final K3S A00(HTZ htz) {
        InterfaceC44543KyP interfaceC44543KyPA0A;
        if (!AnonymousClass001.A1P(htz.A05, 16737)) {
            throw AnonymousClass001.A0L(String.valueOf("Bottom sheet container config model must be of type bk.data.screen.containerconfig.bottomsheet.Fb"));
        }
        HTZ htzB0l = htz.B0l(46);
        if (htzB0l != null) {
            HTZ htzB0l2 = htzB0l.B0l(42);
            htzB0l.getString(35);
            if (htzB0l2 != null) {
                htzB0l2.getString(40);
                htzB0l2.getString(38);
                htzB0l2.getString(35);
                interfaceC44543KyPA0A = htzB0l2.A0A();
            } else {
                interfaceC44543KyPA0A = null;
                if (htzB0l != null) {
                }
            }
            HTZ.A01(htzB0l, 49);
            htzB0l.getBoolean(50, false);
            htzB0l.getBoolean(51, false);
        }
        JPS jps = new JPS();
        jps.A01 = interfaceC44543KyPA0A;
        jps.A00 = htzB0l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z = htz.getBoolean(57, false);
        htz.getString(140);
        HTZ.A01(htz, 54);
        boolean z2 = htz.getBoolean(55, false);
        htz.getBoolean(56, false);
        htz.getString(61);
        Object objA01 = HTZ.A01(htz, 62);
        Object obj = objA01 instanceof Long ? objA01 : null;
        boolean z3 = htz.getBoolean(63, false);
        HTZ.A01(htz, 65);
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(66);
        K3S k3s = new K3S();
        k3s.A00 = jps;
        k3s.A01 = interfaceC44543KyPAnO;
        if ((z || z2 || z3) && obj == null) {
            throw AnonymousClass001.A0P("Must provide an FDS Override ID to use disable dragging, dismiss on tap outside or hide top handle");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k3s;
    }
}
