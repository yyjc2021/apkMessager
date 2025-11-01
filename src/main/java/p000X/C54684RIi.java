package p000X;

import android.util.Pair;
import androidx.media3.common.util.Util;
import com.facebook.forker.Process;

/* renamed from: X.RIi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54684RIi implements InterfaceC56199Ry0 {
    public long A00;
    public long[] A01;
    public long[] A02;

    public static Pair A00(long[] jArr, long[] jArr2, long j) {
        Long lValueOf;
        Long lValueOf2;
        int iA07 = Util.A07(jArr, j, true);
        long j2 = jArr[iA07];
        long j3 = jArr2[iA07];
        int i = iA07 + 1;
        if (i == jArr.length) {
            lValueOf = Long.valueOf(j2);
            lValueOf2 = Long.valueOf(j3);
        } else {
            long j4 = ((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r4 - j2)) * (jArr2[i] - j3))) + j3;
            lValueOf = Long.valueOf(j);
            lValueOf2 = Long.valueOf(j4);
        }
        return Pair.create(lValueOf, lValueOf2);
    }

    @Override // p000X.InterfaceC56199Ry0
    public int Aam() {
        return Process.WAIT_RESULT_STOPPED;
    }

    @Override // p000X.InterfaceC56199Ry0
    public long AiW() {
        return -1L;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        Pair pairA00 = A00(this.A02, this.A01, Util.A0C(AbstractC50866Og1.A0G(j, this.A00)));
        C53745QaB c53745QaB = new C53745QaB(Util.A0B(AnonymousClass001.A07(pairA00.first)), AnonymousClass001.A07(pairA00.second));
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC56199Ry0
    public long BJk(long j) {
        return Util.A0B(AnonymousClass001.A07(A00(this.A01, this.A02, j).second));
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
