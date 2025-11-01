package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Mi */
/* loaded from: classes4.dex */
public final class C111915Mi extends AbstractList<C111865Md> implements RandomAccess {
    public int[] A00;
    public C111865Md[] A01;

    /* JADX WARN: Code restructure failed: missing block: B:97:0x008c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C111915Mi A00(C111865Md... c111865MdArr) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(c111865MdArr));
        Collections.sort(arrayListA0v);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < arrayListA0v.size(); i++) {
            AnonymousClass001.A1J(arrayListA0t, -1);
        }
        for (int i2 = 0; i2 < arrayListA0v.size(); i2++) {
            arrayListA0t.set(Collections.binarySearch(arrayListA0v, c111865MdArr[i2]), Integer.valueOf(i2));
        }
        if (((C111865Md) arrayListA0v.get(0)).A06() == 0) {
            throw AnonymousClass001.A0L("the empty byte string is not a supported option");
        }
        for (int i3 = 0; i3 < arrayListA0v.size(); i3++) {
            C111865Md c111865Md = (C111865Md) arrayListA0v.get(i3);
            int i4 = i3 + 1;
            while (i4 < arrayListA0v.size()) {
                C111865Md c111865Md2 = (C111865Md) arrayListA0v.get(i4);
                if (c111865Md2.A0D(c111865Md, c111865Md.A06())) {
                    if (c111865Md2.A06() == c111865Md.A06()) {
                        throw AnonymousClass002.A05(c111865Md2, "duplicate option: ", AnonymousClass001.A0k());
                    }
                    if (AnonymousClass001.A01(arrayListA0t.get(i4)) > AnonymousClass001.A01(arrayListA0t.get(i3))) {
                        arrayListA0v.remove(i4);
                        arrayListA0t.remove(i4);
                    } else {
                        i4++;
                    }
                }
            }
        }
        C5MX c5mx = new C5MX();
        A01(arrayListA0v, arrayListA0t, c5mx, 0, 0, arrayListA0v.size(), 0L);
        int i5 = (int) (c5mx.A00 / 4);
        int[] iArr = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            iArr[i6] = c5mx.readInt();
        }
        if (!c5mx.ASh()) {
            throw new AssertionError();
        }
        C111865Md[] c111865MdArr2 = (C111865Md[]) c111865MdArr.clone();
        C111915Mi c111915Mi = new C111915Mi();
        c111915Mi.A01 = c111865MdArr2;
        c111915Mi.A00 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c111915Mi;
    }

    public static void A01(List list, List list2, C5MX c5mx, int i, int i2, int i3, long j) {
        int iA06;
        int i4;
        C5MX c5mx2;
        int i5 = i2;
        if (i5 >= i3) {
            throw new AssertionError();
        }
        for (int i6 = i5; i6 < i3; i6++) {
            if (((C111865Md) list.get(i6)).A06() < i) {
                throw new AssertionError();
            }
        }
        C111865Md c111865Md = (C111865Md) list.get(i5);
        C111865Md c111865Md2 = (C111865Md) list.get(i3 - 1);
        if (i == c111865Md.A06()) {
            iA06 = AbstractC93754aD.A06(list2, i5);
            i5 = i2 + 1;
            c111865Md = (C111865Md) list.get(i5);
        } else {
            iA06 = -1;
        }
        if (c111865Md.A05(i) != c111865Md2.A05(i)) {
            int i7 = 1;
            for (int i8 = i5 + 1; i8 < i3; i8++) {
                if (((C111865Md) list.get(i8 - 1)).A05(i) != ((C111865Md) list.get(i8)).A05(i)) {
                    i7++;
                }
            }
            long j2 = j + ((int) (c5mx.A00 / 4)) + 2 + (i7 * 2);
            c5mx.DMP(i7);
            c5mx.DMP(iA06);
            for (int i9 = i5; i9 < i3; i9++) {
                byte bA05 = ((C111865Md) list.get(i9)).A05(i);
                if (i9 == i5 || bA05 != ((C111865Md) list.get(i9 - 1)).A05(i)) {
                    c5mx.DMP(bA05 & 255);
                }
            }
            c5mx2 = new C5MX();
            while (true) {
                int i10 = i5;
                if (i5 >= i3) {
                    break;
                }
                byte bA052 = ((C111865Md) list.get(i5)).A05(i);
                while (true) {
                    i5++;
                    if (i5 < i3) {
                        if (bA052 != ((C111865Md) list.get(i5)).A05(i)) {
                            break;
                        }
                    } else {
                        i5 = i3;
                        break;
                    }
                }
                if (i10 + 1 == i5 && i + 1 == ((C111865Md) list.get(i10)).A06()) {
                    c5mx.DMP(AbstractC93754aD.A06(list2, i10));
                } else {
                    c5mx.DMP((int) (-(((int) (c5mx2.A00 / 4)) + j2)));
                    A01(list, list2, c5mx2, i + 1, i10, i5, j2);
                }
            }
        } else {
            int iMin = Math.min(c111865Md.A06(), c111865Md2.A06());
            int i11 = 0;
            for (int i12 = i; i12 < iMin && c111865Md.A05(i12) == c111865Md2.A05(i12); i12++) {
                i11++;
            }
            long j3 = 1 + j + ((int) (c5mx.A00 / 4)) + 2 + i11;
            c5mx.DMP(-i11);
            c5mx.DMP(iA06);
            int i13 = i;
            while (true) {
                i4 = i + i11;
                if (i13 >= i4) {
                    break;
                }
                c5mx.DMP(c111865Md.A05(i13) & 255);
                i13++;
            }
            if (i5 + 1 == i3) {
                if (i4 != ((C111865Md) list.get(i5)).A06()) {
                    throw new AssertionError();
                }
                c5mx.DMP(AbstractC93754aD.A06(list2, i5));
                return;
            } else {
                c5mx2 = new C5MX();
                c5mx.DMP((int) (-(((int) (c5mx2.A00 / 4)) + j3)));
                A01(list, list2, c5mx2, i4, i5, i3, j3);
            }
        }
        c5mx.DM8(c5mx2, c5mx2.A00);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return this.A01[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01.length;
    }
}
