package p000X;

/* renamed from: X.1tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC42551tt {
    public static final long A00(long j, String str, long j2) {
        try {
            String property = System.getProperty(str);
            if (property != null) {
                Long lA0h = AbstractC18180ln.A0h(property, 10);
                if (lA0h == null) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0y("System property '", str, "' has unrecognized value '", property, '\''));
                }
                long jLongValue = lA0h.longValue();
                if (1 <= jLongValue && jLongValue <= j2) {
                    return jLongValue;
                }
                StringBuilder sbA0n = AnonymousClass001.A0n("System property '");
                sbA0n.append(str);
                sbA0n.append("' should be in range ");
                sbA0n.append(1L);
                sbA0n.append("..");
                sbA0n.append(j2);
                sbA0n.append(", but is '");
                sbA0n.append(jLongValue);
                throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0n, '\''));
            }
        } catch (SecurityException unused) {
        }
        return j;
    }
}
