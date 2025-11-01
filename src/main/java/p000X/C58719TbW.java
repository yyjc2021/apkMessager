package p000X;

import androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy;

/* renamed from: X.TbW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58719TbW implements SubcomposeSlotReusePolicy {
    public C56375S3u A00;
    public SkQ A01;

    @Override // androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy
    public boolean A9R(Object obj, Object obj2) {
        SkQ skQ = this.A01;
        return C24750yX.areEqual(skQ.A00(obj), skQ.A00(obj2));
    }

    @Override // androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy
    public void BEP(C55007RWq c55007RWq) {
        C56375S3u c56375S3u = this.A00;
        c56375S3u.A07();
        C51394OsQ c51394OsQ = c55007RWq.A00;
        Object[] objArr = c51394OsQ.A06;
        long[] jArr = c51394OsQ.A05;
        int i = c51394OsQ.A03;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objA00 = this.A01.A00(obj);
            int iA06 = c56375S3u.A06(objA00, 0);
            if (iA06 == 7) {
                c55007RWq.remove(obj);
            } else {
                c56375S3u.A08(objA00, iA06 + 1);
            }
            i = i2;
        }
    }
}
