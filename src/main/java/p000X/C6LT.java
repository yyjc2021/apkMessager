package p000X;

import java.util.Arrays;

/* renamed from: X.6LT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LT {
    public static final C6LT A01 = new C6LT(new C6LU[0]);
    public static final C6LU A02;
    public final C6LU[] A00;

    static {
        C6LU c6lu = new C6LU(new int[0], new long[0], new C6LV[0], new String[0], -1);
        int[] iArr = c6lu.A01;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c6lu.A02;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        A02 = new C6LU(iArrCopyOf, jArrCopyOf, (C6LV[]) Arrays.copyOf(c6lu.A04, 0), (String[]) Arrays.copyOf(c6lu.A05, 0), 0);
    }

    public C6LT(C6LU[] c6luArr) {
        this.A00 = c6luArr;
    }

    public C6LU A00(int i) {
        return i < 0 ? A02 : this.A00[i];
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && Arrays.equals(this.A00, ((C6LT) obj).A00));
    }

    public int hashCode() {
        return 961 + Arrays.hashCode(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdPlaybackState(adsId=");
        sbA0k.append((Object) null);
        sbA0k.append(", adResumePositionUs=");
        sbA0k.append(0L);
        sbA0k.append(", adGroups=[");
        return AnonymousClass001.A0e("])", sbA0k);
    }
}
