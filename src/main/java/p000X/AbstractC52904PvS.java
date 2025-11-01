package p000X;

import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.PvS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC52904PvS {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C54321R0p A00(InterfaceC55784RpY interfaceC55784RpY, byte[] bArr, int i, int i2) {
        long[] jArr;
        ImmutableList.Builder builder = ImmutableList.builder();
        interfaceC55784RpY.CgT(new C54214QyS(builder, 0), C53427QGw.A01, bArr, i, i2);
        ImmutableList immutableListBuild = builder.build();
        C54321R0p c54321R0p = new C54321R0p();
        if (immutableListBuild.size() == 1) {
            QJT qjt = (QJT) AbstractC53412Zr.A06(immutableListBuild);
            long j = qjt.A02;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            long j2 = qjt.A00;
            if (j2 == -9223372036854775807L) {
                c54321R0p.A00 = ImmutableList.m411of((Object) qjt.A03);
                jArr = new long[]{j};
            } else {
                c54321R0p.A00 = ImmutableList.m412of((Object) qjt.A03, (Object) ImmutableList.m410of());
                jArr = new long[]{j, j + j2};
            }
            c54321R0p.A01 = jArr;
        } else {
            long[] jArr2 = new long[immutableListBuild.size() * 2];
            c54321R0p.A01 = jArr2;
            Arrays.fill(jArr2, Long.MAX_VALUE);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(C54321R0p.A02, immutableListBuild);
            int i3 = 0;
            for (int i4 = 0; i4 < immutableListSortedCopyOf.size(); i4++) {
                QJT qjt2 = (QJT) immutableListSortedCopyOf.get(i4);
                long j3 = qjt2.A02;
                if (j3 == -9223372036854775807L) {
                    j3 = 0;
                }
                long j4 = qjt2.A00 + j3;
                if (i3 != 0) {
                    int i5 = i3 - 1;
                    long j5 = c54321R0p.A01[i5];
                    if (j5 >= j3) {
                        if (j5 != j3 || !((AbstractCollection) arrayListA0t.get(i5)).isEmpty()) {
                            AbstractC116545dq.A04("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                            c54321R0p.A01[i5] = j3;
                        }
                        arrayListA0t.set(i5, qjt2.A03);
                    } else {
                        c54321R0p.A01[i3] = j3;
                        arrayListA0t.add(qjt2.A03);
                        i3++;
                    }
                }
                if (qjt2.A00 != -9223372036854775807L) {
                    c54321R0p.A01[i3] = j4;
                    arrayListA0t.add(ImmutableList.m410of());
                    i3++;
                }
            }
            c54321R0p.A00 = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54321R0p;
    }
}
