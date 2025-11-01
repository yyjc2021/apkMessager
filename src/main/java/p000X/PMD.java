package p000X;

import android.util.Log;
import androidx.media3.common.util.Util;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class PMD extends AbstractC52556PpP {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public List A07;

    public int A00(long j) {
        PMB pmb;
        List list;
        C52612PqJ c52612PqJ;
        if (!(this instanceof PMB) || (list = (pmb = (PMB) this).A07) == null || (c52612PqJ = pmb.A00) == null) {
            return -1;
        }
        int i = (int) (j - pmb.A05);
        int i2 = ((PMD) pmb).A00;
        return i2 != list.size() ? i >= i2 ? ((C52873Put) AbstractC50864Ofz.A0y(list)).A00 + (i - i2) + 1 : pmb.A06(i).A00 : ((i + c52612PqJ.A01) - i2) + 1;
    }

    public long A01(long j) {
        int size;
        if (!(this instanceof PMB)) {
            size = ((PMA) this).A00.size();
        } else if (this.A07 != null) {
            size = this.A00;
        } else {
            if (j == -9223372036854775807L) {
                return -1L;
            }
            long j2 = (this.A02 * 1000000) / super.A01;
            size = (int) (AbstractC50864Ofz.A0M(j, j2) / j2);
        }
        return size;
    }

    public final long A02(long j) {
        List list = this.A07;
        long j2 = j - this.A05;
        return Util.A0D(list != null ? A06((int) j2).A04 - super.A00 : j2 * this.A02, super.A01);
    }

    public long A03(long j, long j2) {
        if (A01(j) == -1) {
            long j3 = this.A06;
            if (j3 != -9223372036854775807L) {
                return Math.max(this.A05, A04((j2 - this.A04) - j3, j));
            }
        }
        return this.A05;
    }

    public long A04(long j, long j2) {
        long j3;
        long j4 = this.A05;
        long jA01 = A01(j2);
        if (jA01 != 0) {
            if (this.A07 == null) {
                j3 = this.A05 + (j / ((this.A02 * 1000000) / super.A01));
                if (j3 >= j4) {
                    if (jA01 != -1) {
                        return Math.min(j3, (j4 + jA01) - 1);
                    }
                }
            } else {
                j3 = (jA01 + j4) - 1;
                long j5 = j4;
                while (j5 <= j3) {
                    long j6 = ((j3 - j5) / 2) + j5;
                    long jA02 = A02(j6);
                    if (jA02 < j) {
                        j5 = j6 + 1;
                    } else {
                        if (jA02 <= j) {
                            return j6;
                        }
                        j3 = j6 - 1;
                    }
                }
                if (j5 == j4) {
                    return j5;
                }
            }
            return j3;
        }
        return j4;
    }

    public final long A05(long j, long j2) {
        long j3;
        if (this.A07 != null) {
            j3 = A06((int) (j - this.A05)).A03;
        } else {
            long jA01 = A01(j2);
            if (jA01 != -1 && j == AbstractC50864Ofz.A0M(this.A05, jA01)) {
                return j2 - A02(j);
            }
            j3 = this.A02;
        }
        return (j3 * 1000000) / super.A01;
    }

    public C52873Put A06(int i) {
        int i2 = this.A00;
        List list = this.A07;
        if (i2 == list.size()) {
            if (i >= i2) {
                i = i2 - 1;
                Log.w("SegmentTemplate", "index was past bounds of the list, so clamping to final element");
            }
            return (C52873Put) list.get(i);
        }
        int iA05 = AbstractC22353AkE.A05(list, 1);
        int i3 = i + ((C52873Put) list.get(0)).A01;
        int i4 = 0;
        while (i4 <= iA05) {
            int i5 = (i4 + iA05) / 2;
            C52873Put c52873Put = (C52873Put) list.get(i5);
            int i6 = c52873Put.A01;
            int i7 = c52873Put.A02 + i6;
            if (i7 <= i3) {
                i4 = i5 + 1;
            } else {
                if (i7 <= i3 || i5 == 0 || i6 <= i3) {
                    if (i7 <= i3 || (i5 != 0 && i6 > i3)) {
                        throw new IndexOutOfBoundsException("Segment Index out of Segment Timeline bounds");
                    }
                    long j = c52873Put.A04;
                    long j2 = c52873Put.A03;
                    int i8 = c52873Put.A01;
                    int i9 = i3 - i8;
                    boolean z = c52873Put.A05;
                    int i10 = (c52873Put.A00 - (c52873Put.A02 - 1)) + i9;
                    C52873Put c52873Put2 = new C52873Put();
                    c52873Put2.A04 = j + (j2 * i9);
                    c52873Put2.A03 = j2;
                    c52873Put2.A02 = 1;
                    c52873Put2.A01 = i8;
                    c52873Put2.A05 = z;
                    c52873Put2.A00 = i10;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c52873Put2;
                }
                iA05 = i5 - 1;
            }
        }
        Log.w("SegmentTemplate", String.format("Search Fail; Index: %d, Start relative index: %d, End relative index: %d, Segment Timeline Size: %d", Integer.valueOf(i3), Integer.valueOf(list.size() > 0 ? ((C52873Put) list.get(0)).A01 : -1), Integer.valueOf(list.size() > 0 ? ((C52873Put) AbstractC50864Ofz.A0z(list)).A01 : -1), Integer.valueOf(list.size())));
        throw new IndexOutOfBoundsException("Segment Index out of Segment Timeline bounds");
    }
}
