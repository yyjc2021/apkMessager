package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.05u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C063605u {
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public String A0A;
    public boolean A0C;
    public final int[] A0F = new int[3];
    public final int[] A0G = new int[3];
    public final int[] A0D = new int[3];
    public final int[] A0E = new int[3];
    public int A02 = -1;
    public ArrayList A0B = new ArrayList();

    public static void A00(C063605u c063605u, Throwable th) {
        c063605u.A0A = null;
        c063605u.A08 = 0;
        c063605u.A00 = 0;
        c063605u.A0C = false;
        c063605u.A05 = 0;
        c063605u.A04 = 0;
        c063605u.A03 = 0;
        c063605u.A06 = 0;
        c063605u.A02 = -1;
        Arrays.fill(c063605u.A0D, 0);
        int[] iArr = c063605u.A0E;
        Arrays.fill(iArr, 0);
        Arrays.fill(c063605u.A0F, 0);
        Arrays.fill(iArr, 0);
        c063605u.A09 = 0;
        c063605u.A07 = 0;
        c063605u.A01 = 0;
        c063605u.A0B.clear();
        c063605u.A0C = false;
        c063605u.A0A = th.getMessage();
    }

    public void A01(int i, int i2) {
        int[] iArr = this.A0F;
        int[] iArr2 = this.A0G;
        int iBinarySearch = Arrays.binarySearch(iArr2, i2);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        if (iBinarySearch > 0) {
            System.arraycopy(iArr2, 1, iArr2, 0, iBinarySearch);
            System.arraycopy(iArr, 1, iArr, 0, iBinarySearch);
        } else if (iBinarySearch < 0) {
            return;
        }
        iArr2[iBinarySearch] = i2;
        iArr[iBinarySearch] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0057 A[EDGE_INSN: B:35:0x0057->B:23:0x0057 BREAK  A[LOOP:0: B:15:0x003f->B:21:0x0051], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C063605u c063605u) {
        int i;
        int i2;
        Iterator it;
        int i3 = c063605u.A08;
        if (i3 <= 0) {
            i3 = this.A08;
        }
        this.A08 = i3;
        int i4 = c063605u.A00;
        if (i4 <= 0) {
            i4 = this.A00;
        }
        this.A00 = i4;
        this.A0C &= c063605u.A0C;
        this.A05 += c063605u.A05;
        this.A04 += c063605u.A04;
        this.A03 += c063605u.A03;
        this.A06 += c063605u.A06;
        int i5 = this.A02;
        if (i5 >= 0) {
            int i6 = c063605u.A02;
            if (i6 >= 0) {
                i = i5 + i6;
            }
            i2 = 0;
            while (true) {
                int[] iArr = c063605u.A0F;
                if (i2 < 3) {
                    break;
                }
                int i7 = iArr[i2];
                int i8 = c063605u.A0G[i2];
                if (i7 != 0 && i8 != 0) {
                    A01(i7, i8);
                }
                i2++;
            }
            this.A09 = Math.max(this.A09, c063605u.A09);
            this.A07 += c063605u.A07;
            this.A01 += c063605u.A01;
            ArrayList arrayList = new ArrayList(this.A0B);
            it = c063605u.A0B.iterator();
            while (it.hasNext()) {
                AnonymousClass060 anonymousClass060 = (AnonymousClass060) it.next();
                Iterator it2 = this.A0B.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList.add(anonymousClass060);
                        break;
                    }
                    AnonymousClass060 anonymousClass0602 = (AnonymousClass060) it2.next();
                    if (anonymousClass060.A01 == anonymousClass0602.A01) {
                        anonymousClass0602.A02 += anonymousClass060.A02;
                        anonymousClass0602.A03 += anonymousClass060.A03;
                        anonymousClass0602.A00 += anonymousClass060.A00;
                        anonymousClass0602.A04 = Math.max(anonymousClass0602.A04, anonymousClass060.A04);
                        break;
                    }
                }
            }
            this.A0B = arrayList;
        }
        i = c063605u.A02;
        this.A02 = i;
        i2 = 0;
        while (true) {
            int[] iArr2 = c063605u.A0F;
            if (i2 < 3) {
            }
            i2++;
        }
        this.A09 = Math.max(this.A09, c063605u.A09);
        this.A07 += c063605u.A07;
        this.A01 += c063605u.A01;
        ArrayList arrayList2 = new ArrayList(this.A0B);
        it = c063605u.A0B.iterator();
        while (it.hasNext()) {
        }
        this.A0B = arrayList2;
    }
}
