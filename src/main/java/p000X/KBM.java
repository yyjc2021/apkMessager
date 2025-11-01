package p000X;

import android.net.Uri;
import java.util.Arrays;
import java.util.PriorityQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KBM implements InterfaceC44553KyZ {
    public int A00;
    public int A01;
    public long[] A02;
    public int[] A03;
    public final PriorityQueue A04;
    public final InterfaceC44553KyZ[] A05;

    public KBM(InterfaceC44553KyZ[] interfaceC44553KyZArr, int i) {
        InterfaceC44553KyZ[] interfaceC44553KyZArr2 = (InterfaceC44553KyZ[]) interfaceC44553KyZArr.clone();
        this.A05 = interfaceC44553KyZArr2;
        PriorityQueue priorityQueue = new PriorityQueue(4, i == 1 ? new C43199Kah() : new C43200Kai());
        this.A04 = priorityQueue;
        this.A02 = new long[16];
        this.A01 = 0;
        int length = interfaceC44553KyZArr2.length;
        this.A03 = new int[length];
        this.A00 = -1;
        priorityQueue.clear();
        for (int i2 = 0; i2 < length; i2++) {
            InterfaceC44553KyZ interfaceC44553KyZ = this.A05[i2];
            J7U j7u = new J7U();
            j7u.A01 = -1;
            j7u.A04 = interfaceC44553KyZ;
            j7u.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (j7u.A00()) {
                this.A04.add(j7u);
            }
        }
    }

    @Override // p000X.InterfaceC44553KyZ
    public InterfaceC44572Kys AsJ(int i) {
        if (i < 0 || i > getCount()) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, getCount(), "index ", " out of range max is "));
        }
        int[] iArr = this.A03;
        Arrays.fill(iArr, 0);
        int i2 = this.A01;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            long j = this.A02[i4];
            int i5 = (int) j;
            int i6 = (int) (j >> 32);
            if (i3 + i5 > i) {
                return this.A05[i6].AsJ(iArr[i6] + (i - i3));
            }
            i3 += i5;
            iArr[i6] = iArr[i6] + i5;
        }
        while (true) {
            PriorityQueue priorityQueue = this.A04;
            J7U j7u = (J7U) priorityQueue.poll();
            if (j7u == null) {
                return null;
            }
            int i7 = j7u.A00;
            if (i7 == this.A00) {
                int i8 = this.A01 - 1;
                long[] jArr = this.A02;
                jArr[i8] = jArr[i8] + 1;
            } else {
                this.A00 = i7;
                long[] jArr2 = this.A02;
                int length = jArr2.length;
                int i9 = this.A01;
                if (length == i9) {
                    long[] jArr3 = new long[i9 * 2];
                    System.arraycopy(jArr2, 0, jArr3, 0, i9);
                    this.A02 = jArr3;
                    jArr2 = jArr3;
                }
                int i10 = this.A01;
                this.A01 = i10 + 1;
                jArr2[i10] = 1 | (this.A00 << 32);
            }
            if (i3 == i) {
                InterfaceC44572Kys interfaceC44572Kys = j7u.A03;
                if (!j7u.A00()) {
                    return interfaceC44572Kys;
                }
                priorityQueue.add(j7u);
                return interfaceC44572Kys;
            }
            if (j7u.A00()) {
                priorityQueue.add(j7u);
            }
            i3++;
        }
    }

    @Override // p000X.InterfaceC44553KyZ
    public InterfaceC44572Kys AsO(Uri uri) {
        for (InterfaceC44553KyZ interfaceC44553KyZ : this.A05) {
            InterfaceC44572Kys interfaceC44572KysAsO = interfaceC44553KyZ.AsO(uri);
            if (interfaceC44572KysAsO != null) {
                return interfaceC44572KysAsO;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC44553KyZ
    public void close() {
        for (InterfaceC44553KyZ interfaceC44553KyZ : this.A05) {
            interfaceC44553KyZ.close();
        }
    }

    @Override // p000X.InterfaceC44553KyZ
    public int getCount() {
        int count = 0;
        for (InterfaceC44553KyZ interfaceC44553KyZ : this.A05) {
            count += interfaceC44553KyZ.getCount();
        }
        return count;
    }
}
