package p000X;

import com.facebook.forker.Process;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Lc */
/* loaded from: classes2.dex */
public final class C70463Lc {
    public int A02 = 0;
    public int A04 = 0;
    public int A03 = 0;
    public int A01 = 0;
    public int A00 = 0;
    public int A07 = 0;
    public int A06 = 0;
    public int A05 = 0;

    public C70463Lc() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C70463Lc A00(C2Q9 c2q9, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        switch (c2q9.A03) {
            case Process.SD_BLACK_HOLE /* -3 */:
                i4 = c2q9.A00;
                i8 = 0;
                i2 = 0;
                i3 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                break;
            case -2:
                i6 = c2q9.A00;
                i8 = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i7 = 0;
                break;
            case -1:
                i2 = c2q9.A00;
                i8 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                break;
            case 0:
                i7 = c2q9.A00;
                i8 = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                break;
            case 1:
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 1;
                break;
            case 2:
                i5 = 1;
                i8 = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i6 = 0;
                i7 = 0;
                break;
            case 3:
                i3 = 1;
                i8 = 0;
                i2 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                break;
            default:
                i8 = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                break;
        }
        C70463Lc c70463Lc = new C70463Lc();
        c70463Lc.A02 = i;
        c70463Lc.A04 = i8;
        c70463Lc.A03 = i2;
        c70463Lc.A01 = i3;
        c70463Lc.A00 = i4;
        c70463Lc.A07 = i5;
        c70463Lc.A06 = i6;
        c70463Lc.A05 = i7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c70463Lc;
    }

    public C70463Lc A01(C70463Lc c70463Lc) {
        int i = this.A02 + c70463Lc.A02;
        int i2 = this.A04 + c70463Lc.A04;
        int i3 = this.A03 + c70463Lc.A03;
        int i4 = this.A01 + c70463Lc.A01;
        int i5 = this.A00 + c70463Lc.A00;
        int i6 = this.A07 + c70463Lc.A07;
        int i7 = this.A06 + c70463Lc.A06;
        int i8 = c70463Lc.A05 + this.A05;
        C70463Lc c70463Lc2 = new C70463Lc();
        c70463Lc2.A02 = i;
        c70463Lc2.A04 = i2;
        c70463Lc2.A03 = i3;
        c70463Lc2.A01 = i4;
        c70463Lc2.A00 = i5;
        c70463Lc2.A07 = i6;
        c70463Lc2.A06 = i7;
        c70463Lc2.A05 = i8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c70463Lc2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C70463Lc c70463Lc = (C70463Lc) obj;
                if (this.A02 != c70463Lc.A02 || this.A04 != c70463Lc.A04 || this.A03 != c70463Lc.A03 || this.A01 != c70463Lc.A01 || this.A00 != c70463Lc.A00 || this.A07 != c70463Lc.A07 || this.A06 != c70463Lc.A06 || this.A05 != c70463Lc.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((this.A02 * 31) + this.A04) * 31) + this.A03) * 31) + this.A01) * 31) + this.A00) * 31) + this.A07) * 31) + this.A06) * 31) + this.A05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChangeSetStats{mEffectiveChangesCount=");
        sbA0k.append(this.A02);
        sbA0k.append(", mInsertSingleCount=");
        sbA0k.append(this.A04);
        sbA0k.append(", mInsertRangeCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", mDeleteSingleCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", mDeleteRangeCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", mUpdateSingleCount=");
        sbA0k.append(this.A07);
        sbA0k.append(", mUpdateRangeCount=");
        sbA0k.append(this.A06);
        sbA0k.append(", mMoveCount=");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0f(sbA0k);
    }
}
