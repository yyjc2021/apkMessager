package p000X;

/* renamed from: X.0kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17780kz {
    public static final double A00(C06q c06q, C06q c06q2, double d) {
        long jConvert = c06q2.timeUnit.convert(1L, c06q.timeUnit);
        return jConvert > 0 ? d * jConvert : d / c06q.timeUnit.convert(1L, c06q2.timeUnit);
    }
}
