package p000X;

/* renamed from: X.PvQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52902PvQ {
    public static int A00(int i) {
        int i2;
        int i3;
        if (!AnonymousClass001.A1P(i & (-2097152), -2097152) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return 384;
                }
                throw AbstractC50863Ofy.A0f();
            }
        } else if (i2 != 3) {
            return 576;
        }
        return 1152;
    }
}
