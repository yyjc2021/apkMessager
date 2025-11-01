package p000X;

import androidx.media3.common.Timeline;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.MultimapBuilder$ArrayListSupplier;
import com.google.common.collect.Multimaps$CustomListMultimap;
import com.google.common.collect.NaturalOrdering;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R05 implements InterfaceC55609RlW {
    public final InterfaceC111315Jt A00 = InterfaceC111315Jt.A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55609RlW
    public final InterfaceC132646Lr[] AM3(Timeline timeline, C132726Lz c132726Lz, C5Jz c5Jz, C133456Ow[] c133456OwArr) {
        int length;
        InterfaceC132646Lr c51461Oti;
        ImmutableList.Builder builder;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            length = c133456OwArr.length;
            if (i >= length) {
                break;
            }
            C133456Ow c133456Ow = c133456OwArr[i];
            if (c133456Ow == null || c133456Ow.A01.length <= 1) {
                builder = null;
            } else {
                builder = ImmutableList.builder();
                C52813Ptp c52813Ptp = new C52813Ptp();
                c52813Ptp.A01 = 0L;
                c52813Ptp.A00 = 0L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c52813Ptp);
            }
            arrayListA0t.add(builder);
            i++;
        }
        long[][] jArr = new long[length][];
        for (int i2 = 0; i2 < length; i2++) {
            C133456Ow c133456Ow2 = c133456OwArr[i2];
            if (c133456Ow2 == null) {
                jArr[i2] = new long[0];
            } else {
                jArr[i2] = new long[c133456Ow2.A01.length];
                int i3 = 0;
                while (true) {
                    int[] iArr = c133456Ow2.A01;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    long j = c133456Ow2.A00.A04[iArr[i3]].A05;
                    long[] jArr2 = jArr[i2];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i3] = j;
                    i3++;
                }
                Arrays.sort(jArr[i2]);
            }
        }
        int[] iArr2 = new int[length];
        long[] jArr3 = new long[length];
        for (int i4 = 0; i4 < length; i4++) {
            long[] jArr4 = jArr[i4];
            jArr3[i4] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        C51462Otj.A01(arrayListA0t, jArr3);
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        Preconditions.checkNotNull(naturalOrdering);
        TreeMap treeMap = new TreeMap(naturalOrdering);
        MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier();
        multimapBuilder$ArrayListSupplier.expectedValuesPerKey = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = new Multimaps$CustomListMultimap(multimapBuilder$ArrayListSupplier, treeMap);
        for (int i5 = 0; i5 < length; i5++) {
            long[] jArr5 = jArr[i5];
            if (jArr5.length > 1) {
                double[] dArr = new double[jArr5.length];
                int i6 = 0;
                while (true) {
                    long[] jArr6 = jArr[i5];
                    double dLog = 0.0d;
                    if (i6 >= jArr6.length) {
                        break;
                    }
                    long j2 = jArr6[i6];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i6] = dLog;
                    i6++;
                }
                int length2 = dArr.length - 1;
                double d = dArr[length2] - dArr[0];
                for (int i7 = 0; i7 < length2; i7++) {
                    multimaps$CustomListMultimap.Cjv(Double.valueOf(d == 0.0d ? 1.0d : (((dArr[i7] + dArr[i7 + 1]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i5));
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(multimaps$CustomListMultimap.values());
        for (int i8 = 0; i8 < immutableListCopyOf.size(); i8++) {
            int iA06 = AbstractC93754aD.A06(immutableListCopyOf, i8);
            int i9 = iArr2[iA06] + 1;
            iArr2[iA06] = i9;
            jArr3[iA06] = jArr[iA06][i9];
            C51462Otj.A01(arrayListA0t, jArr3);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (arrayListA0t.get(i10) != null) {
                jArr3[i10] = jArr3[i10] * 2;
            }
        }
        C51462Otj.A01(arrayListA0t, jArr3);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        for (int i11 = 0; i11 < arrayListA0t.size(); i11++) {
            ImmutableList.Builder builder3 = (ImmutableList.Builder) arrayListA0t.get(i11);
            builder2.add((Object) (builder3 == null ? ImmutableList.m410of() : builder3.build()));
        }
        ImmutableList immutableListBuild = builder2.build();
        InterfaceC132646Lr[] interfaceC132646LrArr = new InterfaceC132646Lr[length];
        for (int i12 = 0; i12 < length; i12++) {
            C133456Ow c133456Ow3 = c133456OwArr[i12];
            if (c133456Ow3 != null && c133456Ow3.A01.length != 0) {
                if (c133456Ow3.A01.length == 1) {
                    c51461Oti = new C51461Oti(c133456Ow3.A00, c133456Ow3.A01[0]);
                } else {
                    C6M3 c6m3 = c133456Ow3.A00;
                    int[] iArr3 = c133456Ow3.A01;
                    ImmutableCollection immutableCollection = (ImmutableCollection) immutableListBuild.get(i12);
                    InterfaceC111315Jt interfaceC111315Jt = this.A00;
                    C51462Otj c51462Otj = new C51462Otj(c6m3, iArr3);
                    c51462Otj.A0E = c5Jz;
                    c51462Otj.A09 = 10000000L;
                    c51462Otj.A08 = 25000000L;
                    c51462Otj.A0A = 25000000L;
                    c51462Otj.A04 = 1279;
                    c51462Otj.A03 = 719;
                    c51462Otj.A00 = 0.75f;
                    c51462Otj.A01 = 0.75f;
                    c51462Otj.A0F = ImmutableList.copyOf((Collection) immutableCollection);
                    c51462Otj.A0B = 2000L;
                    c51462Otj.A0C = interfaceC111315Jt;
                    c51462Otj.A02 = 1.0f;
                    c51462Otj.A05 = 0;
                    c51462Otj.A07 = -9223372036854775807L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51461Oti = c51462Otj;
                }
                interfaceC132646LrArr[i12] = c51461Oti;
            }
        }
        return interfaceC132646LrArr;
    }
}
