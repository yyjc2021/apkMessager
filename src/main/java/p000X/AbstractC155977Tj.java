package p000X;

/* renamed from: X.7Tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC155977Tj {
    public static final long A00(long j, long j2, long j3) {
        if (j2 > 0) {
            long j4 = j - j2;
            if (j4 >= 0 && j4 <= 2000) {
                return j2;
            }
        }
        if (j3 <= 0) {
            return -1L;
        }
        long j5 = j - j3;
        if (j5 < 0 || j5 > 2000) {
            return -1L;
        }
        return j3;
    }
}
