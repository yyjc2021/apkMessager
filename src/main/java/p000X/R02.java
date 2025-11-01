package p000X;

import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.CompoundOrdering;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.ReverseNaturalOrdering;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class R02 implements InterfaceC164677ma {
    public static final AbstractC40221pF A01 = new CompoundOrdering(new ByFunctionOrdering(new C51154Ol6(3), NaturalOrdering.A02), new ByFunctionOrdering(new C51154Ol6(4), ReverseNaturalOrdering.A00));
    public final List A00 = AnonymousClass001.A0t();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    @Override // p000X.InterfaceC164677ma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A5b(QJT qjt, long j) {
        boolean z;
        long j2 = qjt.A02;
        AbstractC116205dI.A05(AnonymousClass001.A1N((j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1))));
        AbstractC116205dI.A05(AnonymousClass001.A1N((qjt.A00 > (-9223372036854775807L) ? 1 : (qjt.A00 == (-9223372036854775807L) ? 0 : -1))));
        if (j2 <= j) {
            z = j < qjt.A01;
        }
        List list = this.A00;
        for (int iA05 = AbstractC22353AkE.A05(list, 1); iA05 >= 0; iA05--) {
            if (j2 >= ((QJT) list.get(iA05)).A02) {
                list.add(iA05 + 1, qjt);
                return z;
            }
        }
        list.add(0, qjt);
        return z;
    }

    @Override // p000X.InterfaceC164677ma
    public void AOa(long j) {
        int i = 0;
        while (true) {
            List list = this.A00;
            if (i >= list.size()) {
                return;
            }
            long j2 = ((QJT) list.get(i)).A02;
            if (j > j2 && j > ((QJT) list.get(i)).A01) {
                list.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164677ma
    public ImmutableList AhU(long j) {
        List list = this.A00;
        if (!list.isEmpty()) {
            if (j >= ((QJT) list.get(0)).A02) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i = 0; i < list.size(); i++) {
                    QJT qjt = (QJT) list.get(i);
                    if (j >= qjt.A02 && j < qjt.A01) {
                        arrayListA0t.add(qjt);
                    }
                    if (j < qjt.A02) {
                        break;
                    }
                }
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(A01, arrayListA0t);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i2 = 0; i2 < immutableListSortedCopyOf.size(); i2++) {
                    builder.addAll(((QJT) immutableListSortedCopyOf.get(i2)).A03);
                }
                return builder.build();
            }
        }
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC164677ma
    public long B1v(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            List list = this.A00;
            if (i >= list.size()) {
                break;
            }
            long j2 = ((QJT) list.get(i)).A02;
            long j3 = ((QJT) list.get(i)).A01;
            if (j < j2) {
                jMin = jMin == -9223372036854775807L ? j2 : Math.min(jMin, j2);
            } else {
                if (j < j3) {
                    jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
                }
                i++;
            }
        }
        if (jMin == -9223372036854775807L) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p000X.InterfaceC164677ma
    public long B7E(long j) {
        List list = this.A00;
        if (!list.isEmpty()) {
            if (j >= ((QJT) list.get(0)).A02) {
                long jMax = ((QJT) list.get(0)).A02;
                for (int i = 0; i < list.size(); i++) {
                    long j2 = ((QJT) list.get(i)).A02;
                    long j3 = ((QJT) list.get(i)).A01;
                    if (j3 <= j) {
                        jMax = Math.max(jMax, j3);
                    } else {
                        if (j2 > j) {
                            return jMax;
                        }
                        jMax = Math.max(jMax, j2);
                    }
                }
                return jMax;
            }
        }
        return -9223372036854775807L;
    }

    @Override // p000X.InterfaceC164677ma
    public void clear() {
        this.A00.clear();
    }
}
