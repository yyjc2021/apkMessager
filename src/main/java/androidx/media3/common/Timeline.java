package androidx.media3.common;

import android.util.Pair;
import java.util.Arrays;
import p000X.AbstractC116205dI;
import p000X.AbstractC57752iI;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C132626Lp;
import p000X.C18N;
import p000X.C6LS;
import p000X.C6LW;
import p000X.C6M1;
import p000X.C6MV;
import p000X.C6MW;
import p000X.C6MX;
import p000X.C6MY;
import p000X.C6ND;
import p000X.C6NF;
import p000X.C7AS;

/* loaded from: classes4.dex */
public abstract class Timeline {
    public static final Timeline A00 = new Timeline() { // from class: X.6M1
        @Override // androidx.media3.common.Timeline
        public C6LS A0E(C6LS c6ls, int i, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public C6LW A0F(C6LW c6lw, int i, long j) {
            throw new IndexOutOfBoundsException();
        }
    };

    private int A08(boolean z) {
        Timeline timeline;
        int i;
        if (this instanceof C7AS) {
            timeline = ((C7AS) this).A00;
        } else {
            if (this instanceof C6MV) {
                C6MV c6mv = (C6MV) this;
                int i2 = c6mv.A00;
                if (i2 == 0) {
                    return -1;
                }
                if (z) {
                    int[] iArr = ((C132626Lp) c6mv.A03).A02;
                    int length = iArr.length;
                    i = length > 0 ? iArr[length - 1] : -1;
                } else {
                    i = i2 - 1;
                }
                do {
                    Timeline timeline2 = c6mv.A07[i];
                    if (!timeline2.A0D()) {
                        return c6mv.A06[i] + timeline2.A08(z);
                    }
                    if (z) {
                        C132626Lp c132626Lp = (C132626Lp) c6mv.A03;
                        int i3 = c132626Lp.A01[i] - 1;
                        if (i3 < 0) {
                            return -1;
                        }
                        i = c132626Lp.A02[i3];
                    } else {
                        if (i <= 0) {
                            return -1;
                        }
                        i--;
                    }
                } while (i != -1);
                return -1;
            }
            if (!(this instanceof C6NF)) {
                if (A0D()) {
                    return -1;
                }
                return A02() - 1;
            }
            timeline = ((C6NF) this).A00;
        }
        return timeline.A08(z);
    }

    public int A01() {
        Timeline timeline;
        if (this instanceof C6MY) {
            return ((C6MY) this).A09.A0P.size();
        }
        if (this instanceof C6MV) {
            return ((C6MV) this).A01;
        }
        if (this instanceof C7AS) {
            timeline = ((C7AS) this).A00;
        } else {
            if ((this instanceof C6MW) || (this instanceof C6MX)) {
                return 1;
            }
            if (!(this instanceof C6NF)) {
                return 0;
            }
            timeline = ((C6NF) this).A00;
        }
        return timeline.A01();
    }

    public int A02() {
        if (this instanceof C6MV) {
            return ((C6MV) this).A02;
        }
        if ((this instanceof C6MX) || (this instanceof C6MW)) {
            return 1;
        }
        if (this instanceof C6M1) {
            return 0;
        }
        if (this instanceof C6MY) {
            return 1;
        }
        return (this instanceof C7AS ? ((C7AS) this).A00 : ((C6NF) this).A00).A02();
    }

    public int A03(int i, int i2) {
        Timeline timeline;
        if (this instanceof C7AS) {
            timeline = ((C7AS) this).A00;
        } else {
            if (this instanceof C6MV) {
                C6MV c6mv = (C6MV) this;
                int[] iArr = c6mv.A06;
                int i3 = i + 1;
                int iBinarySearch = Arrays.binarySearch(iArr, i3);
                if (iBinarySearch >= 0) {
                    do {
                        iBinarySearch--;
                        if (iBinarySearch < 0) {
                            break;
                        }
                    } while (iArr[iBinarySearch] == i3);
                } else {
                    iBinarySearch = -(iBinarySearch + 2);
                }
                int i4 = iArr[iBinarySearch];
                Timeline[] timelineArr = c6mv.A07;
                int iA03 = timelineArr[iBinarySearch].A03(i - i4, i2 != 2 ? i2 : 0);
                if (iA03 != -1) {
                    return i4 + iA03;
                }
                if (iBinarySearch > 0) {
                    int i5 = iBinarySearch - 1;
                    while (true) {
                        if (i5 == -1) {
                            break;
                        }
                        Timeline timeline2 = timelineArr[i5];
                        if (timeline2.A0D()) {
                            if (i5 <= 0) {
                                break;
                            }
                            i5--;
                        } else if (i5 != -1) {
                            return iArr[i5] + timeline2.A08(false);
                        }
                    }
                }
                if (i2 == 2) {
                    return c6mv.A08(false);
                }
                return -1;
            }
            if (!(this instanceof C6NF)) {
                int iA07 = A07(false);
                if (i2 != 0) {
                    if (i == iA07) {
                        return A08(false);
                    }
                } else if (i == iA07) {
                    return -1;
                }
                return i - 1;
            }
            timeline = ((C6NF) this).A00;
        }
        return timeline.A03(i, i2);
    }

    public int A04(int i, int i2, boolean z) {
        Timeline timeline;
        if (this instanceof C7AS) {
            timeline = ((C7AS) this).A00;
        } else {
            if (this instanceof C6MV) {
                C6MV c6mv = (C6MV) this;
                int[] iArr = c6mv.A06;
                int i3 = i + 1;
                int iBinarySearch = Arrays.binarySearch(iArr, i3);
                if (iBinarySearch >= 0) {
                    do {
                        iBinarySearch--;
                        if (iBinarySearch < 0) {
                            break;
                        }
                    } while (iArr[iBinarySearch] == i3);
                } else {
                    iBinarySearch = -(iBinarySearch + 2);
                }
                int i4 = iArr[iBinarySearch];
                Timeline[] timelineArr = c6mv.A07;
                int iA04 = timelineArr[iBinarySearch].A04(i - i4, i2 != 2 ? i2 : 0, z);
                if (iA04 != -1) {
                    return i4 + iA04;
                }
                int iA00 = C6MV.A00(c6mv, iBinarySearch, z);
                while (true) {
                    if (iA00 == -1) {
                        break;
                    }
                    Timeline timeline2 = timelineArr[iA00];
                    if (timeline2.A0D()) {
                        iA00 = C6MV.A00(c6mv, iA00, z);
                    } else if (iA00 != -1) {
                        return iArr[iA00] + timeline2.A07(z);
                    }
                }
                if (i2 == 2) {
                    return c6mv.A07(z);
                }
                return -1;
            }
            if (!(this instanceof C6NF)) {
                if (i2 != 0) {
                    if (i2 == 1) {
                        return i;
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException();
                    }
                    if (i == A08(z)) {
                        return A07(z);
                    }
                } else if (i == A08(z)) {
                    return -1;
                }
                return i + 1;
            }
            timeline = ((C6NF) this).A00;
        }
        return timeline.A04(i, i2, z);
    }

    public final int A05(C6LS c6ls, C6LW c6lw, int i, int i2, boolean z) {
        int i3 = A0E(c6ls, i, false).A00;
        if (A0F(c6lw, i3, 0L).A01 != i) {
            return i + 1;
        }
        int iA04 = A04(i3, i2, z);
        if (iA04 != -1) {
            return A0F(c6lw, iA04, 0L).A00;
        }
        return -1;
    }

    public int A06(Object obj) {
        Timeline timeline;
        int iIntValue;
        int iA06;
        Object obj2;
        int iA01;
        if (!(this instanceof C6MY)) {
            if (this instanceof C7AS) {
                C7AS c7as = (C7AS) this;
                if (c7as instanceof C6ND) {
                    C6ND c6nd = (C6ND) c7as;
                    Timeline timeline2 = ((C7AS) c6nd).A00;
                    if (C6ND.A02.equals(obj) && (obj2 = c6nd.A00) != null) {
                        obj = obj2;
                    }
                    return timeline2.A06(obj);
                }
                timeline = c7as.A00;
            } else {
                if (this instanceof C6MX) {
                    return C6MX.A07.equals(obj) ? 0 : -1;
                }
                if (this instanceof C6MV) {
                    C6MV c6mv = (C6MV) this;
                    if (!(obj instanceof Pair)) {
                        return -1;
                    }
                    Pair pair = (Pair) obj;
                    Object obj3 = pair.first;
                    Object obj4 = pair.second;
                    Number number = (Number) c6mv.A04.get(obj3);
                    if (number == null || (iIntValue = number.intValue()) == -1 || (iA06 = c6mv.A07[iIntValue].A06(obj4)) == -1) {
                        return -1;
                    }
                    return c6mv.A05[iIntValue] + iA06;
                }
                if (this instanceof C6MW) {
                    return obj == C6ND.A02 ? 0 : -1;
                }
                if (this instanceof C6NF) {
                    timeline = ((C6NF) this).A00;
                }
            }
            return timeline.A06(obj);
        }
        C6MY c6my = (C6MY) this;
        if ((obj instanceof Integer) && (iA01 = AnonymousClass001.A01(obj) - c6my.A00) >= 0 && iA01 < c6my.A01()) {
            return iA01;
        }
        return -1;
    }

    public int A07(boolean z) {
        Timeline timeline;
        if (!(this instanceof C6MV)) {
            if (this instanceof C7AS) {
                timeline = ((C7AS) this).A00;
            } else {
                if (!(this instanceof C6NF)) {
                    return !A0D() ? 0 : -1;
                }
                timeline = ((C6NF) this).A00;
            }
            return timeline.A07(z);
        }
        C6MV c6mv = (C6MV) this;
        if (c6mv.A00 == 0) {
            return -1;
        }
        int iA00 = 0;
        if (z) {
            int[] iArr = ((C132626Lp) c6mv.A03).A02;
            iA00 = iArr.length > 0 ? iArr[0] : -1;
        }
        do {
            Timeline timeline2 = c6mv.A07[iA00];
            if (!timeline2.A0D()) {
                return c6mv.A06[iA00] + timeline2.A07(z);
            }
            iA00 = C6MV.A00(c6mv, iA00, z);
        } while (iA00 != -1);
        return -1;
    }

    public final Pair A09(C6LS c6ls, C6LW c6lw, int i, long j) {
        Pair pairA0A = A0A(c6ls, c6lw, i, j, 0L);
        if (pairA0A != null) {
            return pairA0A;
        }
        AbstractC116205dI.A01(pairA0A);
        throw C0RU.createAndThrow();
    }

    public final Pair A0A(C6LS c6ls, C6LW c6lw, int i, long j, long j2) {
        int iA02 = A02();
        if (i < 0 || i >= iA02) {
            AbstractC116205dI.A00(i, iA02);
        }
        A0F(c6lw, i, j2);
        if (j == -9223372036854775807L) {
            j = c6lw.A02;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = c6lw.A00;
        A0E(c6ls, i2, false);
        while (i2 < c6lw.A01 && c6ls.A02 != j) {
            int i3 = i2 + 1;
            if (A0E(c6ls, i3, false).A02 > j) {
                break;
            }
            i2 = i3;
        }
        A0E(c6ls, i2, true);
        long jMin = j - c6ls.A02;
        long j3 = c6ls.A01;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = c6ls.A05;
        if (obj != null) {
            return Pair.create(obj, Long.valueOf(jMax));
        }
        AbstractC116205dI.A01(obj);
        throw C0RU.createAndThrow();
    }

    public C6LS A0B(C6LS c6ls, Object obj) {
        if (!(this instanceof C6MV)) {
            return A0E(c6ls, A06(obj), true);
        }
        C6MV c6mv = (C6MV) this;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Number number = (Number) c6mv.A04.get(obj2);
        int iIntValue = number == null ? -1 : number.intValue();
        int i = c6mv.A06[iIntValue];
        c6mv.A07[iIntValue].A0B(c6ls, obj3);
        c6ls.A00 += i;
        c6ls.A05 = obj;
        return c6ls;
    }

    public Object A0C(int i) {
        Timeline timeline;
        if (this instanceof C7AS) {
            C7AS c7as = (C7AS) this;
            if (!(c7as instanceof C6ND)) {
                timeline = c7as.A00;
                return timeline.A0C(i);
            }
            C6ND c6nd = (C6ND) c7as;
            Object objA0C = ((C7AS) c6nd).A00.A0C(i);
            if (!AbstractC57752iI.A00(objA0C, c6nd.A00)) {
                return objA0C;
            }
            return C6ND.A02;
        }
        if (this instanceof C6MV) {
            C6MV c6mv = (C6MV) this;
            int[] iArr = c6mv.A05;
            int i2 = i + 1;
            int iBinarySearch = Arrays.binarySearch(iArr, i2);
            if (iBinarySearch >= 0) {
                do {
                    iBinarySearch--;
                    if (iBinarySearch < 0) {
                        break;
                    }
                } while (iArr[iBinarySearch] == i2);
            } else {
                iBinarySearch = -(iBinarySearch + 2);
            }
            return Pair.create(c6mv.A08[iBinarySearch], c6mv.A07[iBinarySearch].A0C(i - iArr[iBinarySearch]));
        }
        if (this instanceof C6MX) {
            if (i < 0 || i >= 1) {
                throw new IndexOutOfBoundsException();
            }
            return C6MX.A07;
        }
        if (!(this instanceof C6MW)) {
            if (this instanceof C6MY) {
                C6MY c6my = (C6MY) this;
                AbstractC116205dI.A00(i, c6my.A01());
                return Integer.valueOf(c6my.A00 + i);
            }
            if (!(this instanceof C6NF)) {
                throw new IndexOutOfBoundsException();
            }
            timeline = ((C6NF) this).A00;
            return timeline.A0C(i);
        }
        return C6ND.A02;
    }

    public final boolean A0D() {
        return A02() == 0;
    }

    public abstract C6LS A0E(C6LS c6ls, int i, boolean z);

    public abstract C6LW A0F(C6LW c6lw, int i, long j);

    public boolean equals(Object obj) {
        int iA08;
        if (this != obj) {
            if (obj instanceof Timeline) {
                Timeline timeline = (Timeline) obj;
                int iA02 = timeline.A02();
                int iA022 = A02();
                if (iA02 == iA022 && timeline.A01() == A01()) {
                    C6LW c6lw = new C6LW();
                    C6LS c6ls = new C6LS();
                    C6LW c6lw2 = new C6LW();
                    C6LS c6ls2 = new C6LS();
                    int i = 0;
                    while (true) {
                        if (i >= iA022) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= A01()) {
                                    int iA07 = A07(true);
                                    if (iA07 != timeline.A07(true) || (iA08 = A08(true)) != timeline.A08(true)) {
                                        return false;
                                    }
                                    while (iA07 != iA08) {
                                        int iA04 = A04(iA07, 0, true);
                                        if (iA04 == timeline.A04(iA07, 0, true)) {
                                            iA07 = iA04;
                                        }
                                    }
                                } else {
                                    if (!A0E(c6ls, i2, true).equals(timeline.A0E(c6ls2, i2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!A0F(c6lw, i, 0L).equals(timeline.A0F(c6lw2, i, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i;
        C6LW c6lw = new C6LW();
        C6LS c6ls = new C6LS();
        int iA02 = A02();
        int iA07 = 217 + iA02;
        int i2 = 0;
        while (true) {
            i = iA07 * 31;
            if (i2 >= iA02) {
                break;
            }
            iA07 = C18N.A07(AbstractC93744aC.A0B(c6lw, this, i2), i);
            i2++;
        }
        int iA01 = i + A01();
        for (int i3 = 0; i3 < A01(); i3++) {
            iA01 = C18N.A07(A0E(c6ls, i3, true), iA01 * 31);
        }
        int iA072 = A07(true);
        while (iA072 != -1) {
            iA01 = (iA01 * 31) + iA072;
            iA072 = A04(iA072, 0, true);
        }
        return iA01;
    }
}
