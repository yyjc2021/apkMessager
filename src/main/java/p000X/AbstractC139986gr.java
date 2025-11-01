package p000X;

/* renamed from: X.6gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139986gr {
    public static long A00(C4N1 c4n1, long j) {
        Object objA02 = c4n1.A02("POSTNAV_DATA_TTL_MIILLI");
        return (objA02 == null && (objA02 = c4n1.A02("DATA_TTL_MIILLI")) == null) ? j : ((Number) objA02).longValue();
    }
}
