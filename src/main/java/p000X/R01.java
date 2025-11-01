package p000X;

import com.google.common.collect.ImmutableList;
import java.util.AbstractList;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class R01 implements InterfaceC164677ma {
    public final ArrayList A00 = AnonymousClass001.A0t();

    public static long A00(AbstractList abstractList, int i) {
        return ((QJT) abstractList.get(i)).A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // p000X.InterfaceC164677ma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A5b(QJT qjt, long j) {
        boolean z;
        long j2 = qjt.A02;
        AbstractC116205dI.A05(AnonymousClass001.A1N((j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1))));
        if (j2 <= j) {
            long j3 = qjt.A01;
            z = j3 == -9223372036854775807L || j < j3;
        }
        ArrayList arrayList = this.A00;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= A00(arrayList, size)) {
                arrayList.add(size + 1, qjt);
                return z;
            }
            if (A00(arrayList, size) <= j) {
                z = false;
            }
        }
        arrayList.add(0, qjt);
        return z;
    }

    @Override // p000X.InterfaceC164677ma
    public void AOa(long j) {
        ArrayList arrayList;
        int size = 0;
        while (true) {
            arrayList = this.A00;
            if (size >= arrayList.size()) {
                size = arrayList.size();
                break;
            } else if (j < A00(arrayList, size)) {
                break;
            } else {
                size++;
            }
        }
        if (size != 0) {
            int i = size - 1;
            long j2 = ((QJT) arrayList.get(i)).A01;
            if (j2 == -9223372036854775807L || j2 >= j) {
                size = i;
            }
            arrayList.subList(0, size).clear();
        }
    }

    @Override // p000X.InterfaceC164677ma
    public ImmutableList AhU(long j) {
        ArrayList arrayList;
        int size = 0;
        while (true) {
            arrayList = this.A00;
            if (size >= arrayList.size()) {
                size = arrayList.size();
                break;
            }
            if (j < A00(arrayList, size)) {
                break;
            }
            size++;
        }
        if (size != 0) {
            QJT qjt = (QJT) arrayList.get(size - 1);
            long j2 = qjt.A01;
            if (j2 == -9223372036854775807L || j < j2) {
                return qjt.A03;
            }
        }
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC164677ma
    public long B1v(long j) {
        ArrayList arrayList = this.A00;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < A00(arrayList, 0)) {
            return A00(arrayList, 0);
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long jA00 = A00(arrayList, i);
            if (j < jA00) {
                long j2 = ((QJT) arrayList.get(i - 1)).A01;
                return (j2 == -9223372036854775807L || j2 <= j || j2 >= jA00) ? jA00 : j2;
            }
        }
        long j3 = ((QJT) AbstractC53412Zr.A05(arrayList)).A01;
        if (j3 == -9223372036854775807L || j >= j3) {
            return Long.MIN_VALUE;
        }
        return j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r1 <= r9) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r9 >= r1) goto L17;
     */
    @Override // p000X.InterfaceC164677ma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long B7E(long j) {
        QJT qjt;
        long jA00;
        ArrayList arrayList = this.A00;
        if (arrayList.isEmpty() || j < A00(arrayList, 0)) {
            return -9223372036854775807L;
        }
        int i = 1;
        while (true) {
            if (i < arrayList.size()) {
                jA00 = A00(arrayList, i);
                if (j == jA00) {
                    break;
                }
                if (j < jA00) {
                    qjt = (QJT) arrayList.get(i - 1);
                    jA00 = qjt.A01;
                    if (jA00 != -9223372036854775807L) {
                    }
                } else {
                    i++;
                }
            } else {
                qjt = (QJT) AbstractC53412Zr.A05(arrayList);
                jA00 = qjt.A01;
                if (jA00 != -9223372036854775807L) {
                }
            }
        }
        return qjt.A02;
    }

    @Override // p000X.InterfaceC164677ma
    public void clear() {
        this.A00.clear();
    }
}
