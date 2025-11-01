package p000X;

import androidx.media3.common.util.Util;
import java.util.Collections;
import java.util.List;

/* renamed from: X.R0m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54318R0m implements InterfaceC55899Rs1 {
    public long[] A00;
    public C53730QZt[] A01;

    @Override // p000X.InterfaceC55899Rs1
    public List AhT(long j) {
        C53730QZt c53730QZt;
        int iA07 = Util.A07(this.A00, j, false);
        return (iA07 == -1 || (c53730QZt = this.A01[iA07]) == null) ? Collections.emptyList() : Collections.singletonList(c53730QZt);
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        AbstractC116205dI.A05(C18O.A1S(i));
        long[] jArr = this.A00;
        AbstractC116205dI.A05(i < jArr.length);
        return jArr[i];
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        return this.A00.length;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        long[] jArr = this.A00;
        int iA06 = Util.A06(jArr, j, false);
        if (iA06 >= jArr.length) {
            return -1;
        }
        return iA06;
    }
}
