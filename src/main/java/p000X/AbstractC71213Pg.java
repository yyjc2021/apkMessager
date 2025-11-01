package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC71213Pg implements InterfaceC880148d {
    public static final InterfaceC90024Hx A00 = new InterfaceC90024Hx() { // from class: X.3Pc
    };

    public static void A00(InterfaceC49092El interfaceC49092El, StringBuilder sb, int i) {
        sb.append(interfaceC49092El.getName());
        sb.append(" (policy: ");
        sb.append(interfaceC49092El.B6X());
        sb.append(" , ver: ");
        sb.append(interfaceC49092El.BN1());
        sb.append(" , ver_timestamp: ");
        sb.append(interfaceC49092El.BF0());
        sb.append(" , sample_rate: ");
        sb.append(i);
        sb.append(" , ");
        sb.append(interfaceC49092El.B8V().A00());
        sb.append(")");
    }

    @NeverInline
    public static boolean A01(String str, StringBuilder sb, Object[] objArr) {
        if (objArr == null) {
            return false;
        }
        sb.append(str);
        AbstractC29281Ij.A08(A00, ", ", sb, objArr);
        return true;
    }
}
