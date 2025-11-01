package p000X;

import androidx.media3.common.util.Util;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RIR implements InterfaceC55891Rrs {
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final long[] A03;
    public final long[] A04;
    public final long A05;

    public RIR(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.A01 = iArr;
        this.A03 = jArr;
        this.A02 = jArr2;
        this.A04 = jArr3;
        int length = iArr.length;
        this.A00 = length;
        if (length > 0) {
            int i = length - 1;
            this.A05 = jArr2[i] + jArr3[i];
        }
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        long[] jArr = this.A04;
        int iA07 = Util.A07(jArr, j, true);
        long j2 = jArr[iA07];
        long[] jArr2 = this.A03;
        C53745QaB c53745QaB = new C53745QaB(j2, jArr2[iA07]);
        if (c53745QaB.A01 >= j || iA07 == this.A00 - 1) {
            return new C53740Qa6(c53745QaB, c53745QaB);
        }
        int i = iA07 + 1;
        return C53740Qa6.A00(c53745QaB, jArr[i], jArr2[i]);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChunkIndex(length=");
        sbA0k.append(this.A00);
        sbA0k.append(", sizes=");
        sbA0k.append(Arrays.toString(this.A01));
        sbA0k.append(", offsets=");
        sbA0k.append(Arrays.toString(this.A03));
        sbA0k.append(", timeUs=");
        sbA0k.append(Arrays.toString(this.A04));
        sbA0k.append(", durationsUs=");
        sbA0k.append(Arrays.toString(this.A02));
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
