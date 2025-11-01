package p000X;

/* renamed from: X.5Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC110895Ib {
    public static final int A00(EnumC110885Ia enumC110885Ia, Long l, Long l2) {
        String string = enumC110885Ia.toString();
        if (l != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(l);
            string = sb.toString();
        }
        if (l2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(l2);
            string = sb2.toString();
        }
        return string.hashCode();
    }
}
