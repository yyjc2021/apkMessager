package p000X;

/* renamed from: X.0dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14320dP {
    public static final C14330dQ A00() {
        long[] jArr = new long[7];
        if (AbstractC17930lJ.A02("/proc/self/io", jArr, C14330dQ.A07)) {
            return new C14330dQ(jArr[0], jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6]);
        }
        return null;
    }
}
