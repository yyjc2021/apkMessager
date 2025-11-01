package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class THU {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public TH6 A06;
    public TsZ A07;
    public boolean A08;
    public int[] A09;
    public Object[] A0A;
    public int A0B;
    public int A0C;
    public boolean A0D;

    private final Object A00(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) != 0) {
            return this.A0A[iArr[i2 + 4] + Integer.bitCount(i3 >> 30)];
        }
        return null;
    }

    public final int A01() {
        return this.A00;
    }

    public final int A02() {
        return this.A01;
    }

    public final int A03() {
        return this.A00;
    }

    public final int A04() {
        int i = this.A01;
        if (i < this.A00) {
            return this.A09[i * 5];
        }
        return 0;
    }

    public final int A05() {
        return this.A02 - AbstractC56226RyZ.A06(this.A04 * 5, this.A09);
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        int i = this.A04;
        if (i >= 0) {
            return this.A09[(i * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int A08() {
        return this.A0B - this.A02;
    }

    public final int A09() {
        return this.A03;
    }

    public final int A0A() {
        if (this.A0C != 0) {
            AbstractC11020Sm.A0H("Cannot skip while in an empty region");
            throw C0RU.createAndThrow();
        }
        int[] iArr = this.A09;
        int i = this.A01;
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        int i4 = (1073741824 & i3) == 0 ? i3 & 67108863 : 1;
        this.A01 = i + iArr[i2 + 3];
        return i4;
    }

    public final int A0B(int i) {
        return this.A09[i * 5];
    }

    public final int A0C(int i) {
        return this.A09[(i * 5) + 3];
    }

    public final int A0D(int i) {
        return this.A09[(i * 5) + 1] & 67108863;
    }

    public final int A0E(int i) {
        return this.A09[(i * 5) + 2];
    }

    public final C57296Skj A0F(int i) {
        ArrayList arrayList = this.A07.A05;
        int iA00 = AbstractC57374SmE.A00(arrayList, i, this.A03);
        if (iA00 >= 0) {
            return (C57296Skj) arrayList.get(iA00);
        }
        C57296Skj c57296Skj = new C57296Skj();
        c57296Skj.A00 = i;
        arrayList.add(-(iA00 + 1), c57296Skj);
        return c57296Skj;
    }

    public final Object A0G() {
        int i = this.A01;
        if (i >= this.A00) {
            return AbstractC93734aB.A10();
        }
        int[] iArr = this.A09;
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) == 0) {
            return C10950Sf.A00;
        }
        Object[] objArr = this.A0A;
        int length = iArr.length;
        if (i2 < length) {
            length = Integer.bitCount(i3 >> 29) + iArr[i2 + 4];
        }
        return objArr[length];
    }

    public final Object A0H() {
        int i = this.A01;
        if (i < this.A00) {
            return A00(this.A09, i);
        }
        return null;
    }

    public final Object A0I() {
        int i;
        if (this.A0C > 0 || (i = this.A02) >= this.A0B) {
            this.A0D = false;
            return C10950Sf.A00;
        }
        this.A0D = true;
        Object[] objArr = this.A0A;
        this.A02 = i + 1;
        return objArr[i];
    }

    public final Object A0J(int i) {
        int[] iArr = this.A09;
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) == 0) {
            return C10950Sf.A00;
        }
        Object[] objArr = this.A0A;
        int length = iArr.length;
        if (i2 < length) {
            length = Integer.bitCount(i3 >> 29) + iArr[i2 + 4];
        }
        return objArr[length];
    }

    public final Object A0K(int i) {
        return A00(this.A09, i);
    }

    public final Object A0L(int i) {
        int[] iArr = this.A09;
        int i2 = i * 5;
        if (AbstractC56225RyY.A0G(i2, iArr) != 0) {
            return this.A0A[iArr[i2 + 4]];
        }
        return null;
    }

    public final Object A0M(int i, int i2) {
        int[] iArr = this.A09;
        int i3 = i + 1;
        int iA06 = AbstractC56226RyZ.A06(i * 5, iArr) + i2;
        return iA06 < (i3 < this.A03 ? iArr[(i3 * 5) + 4] : this.A05) ? this.A0A[iA06] : C10950Sf.A00;
    }

    public final ArrayList A0N() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A0C <= 0) {
            int i = this.A01;
            while (i < this.A00) {
                int[] iArr = this.A09;
                int i2 = i * 5;
                int i3 = iArr[i2];
                Object objA00 = A00(iArr, i);
                int i4 = 1;
                if (AbstractC56225RyY.A0G(i2, iArr) == 0) {
                    i4 = iArr[(i * 5) + 1] & 67108863;
                }
                arrayListA0t.add(new TFp(objA00, i3, i, i4));
                i += iArr[(i * 5) + 3];
            }
        }
        return arrayListA0t;
    }

    public final void A0O() {
        this.A0C++;
    }

    public final void A0P() {
        this.A08 = true;
        TsZ tsZ = this.A07;
        int i = tsZ.A01;
        if (i <= 0) {
            AbstractC11020Sm.A0H("Unexpected reader close()");
            throw C0RU.createAndThrow();
        }
        tsZ.A01 = i - 1;
        this.A0A = C18N.A1Z();
    }

    public final void A0Q() {
        int i = this.A0C;
        if (i <= 0) {
            throw AnonymousClass001.A0L("Unbalanced begin/end empty");
        }
        this.A0C = i - 1;
    }

    public final void A0R() {
        if (this.A0C == 0) {
            if (this.A01 != this.A00) {
                AbstractC11020Sm.A0H("endGroup() not called at the end of a group");
                throw C0RU.createAndThrow();
            }
            int[] iArr = this.A09;
            int i = iArr[(this.A04 * 5) + 2];
            this.A04 = i;
            this.A00 = i < 0 ? this.A03 : iArr[(i * 5) + 3] + i;
            int iA02 = this.A06.A02();
            if (iA02 < 0) {
                this.A02 = 0;
                this.A0B = 0;
            } else {
                this.A02 = iA02;
                this.A0B = i >= this.A03 - 1 ? this.A05 : iArr[((i + 1) * 5) + 4];
            }
        }
    }

    public final void A0S() {
        if (this.A0C != 0) {
            AbstractC11020Sm.A0H("Cannot skip the enclosing group while in an empty region");
            throw C0RU.createAndThrow();
        }
        this.A01 = this.A00;
        this.A02 = 0;
        this.A0B = 0;
    }

    public final void A0T() {
        if (this.A0C <= 0) {
            int i = this.A04;
            int i2 = this.A01;
            int[] iArr = this.A09;
            if (iArr[(i2 * 5) + 2] != i) {
                throw AnonymousClass001.A0L("Invalid slot table detected");
            }
            TH6 th6 = this.A06;
            int i3 = this.A02;
            int i4 = this.A0B;
            if (i3 == 0 && i4 == 0) {
                i3 = -1;
            }
            th6.A04(i3);
            this.A04 = i2;
            int i5 = i2 * 5;
            this.A00 = iArr[i5 + 3] + i2;
            int i6 = i2 + 1;
            this.A01 = i6;
            this.A02 = AbstractC56226RyZ.A06(i5, iArr);
            this.A0B = i2 >= this.A03 - 1 ? this.A05 : iArr[(i6 * 5) + 4];
        }
    }

    public final void A0U() {
        if (this.A0C <= 0) {
            if (AbstractC56225RyY.A0G(this.A01 * 5, this.A09) == 0) {
                throw AnonymousClass001.A0L("Expected a node group");
            }
            A0T();
        }
    }

    public final void A0V(int i) {
        if (this.A0C != 0) {
            AbstractC11020Sm.A0H("Cannot reposition while in an empty region");
            throw C0RU.createAndThrow();
        }
        this.A01 = i;
        int i2 = this.A03;
        int i3 = i < i2 ? this.A09[(i * 5) + 2] : -1;
        if (i3 != this.A04) {
            this.A04 = i3;
            if (i3 >= 0) {
                i2 = i3 + this.A09[(i3 * 5) + 3];
            }
            this.A00 = i2;
            this.A02 = 0;
            this.A0B = 0;
        }
    }

    public final void A0W(int i) {
        int i2 = this.A09[(i * 5) + 3] + i;
        int i3 = this.A01;
        if (i3 < i || i3 > i2) {
            AbstractC11020Sm.A0H(AbstractC10760Rg.A0C(i, i3, "Index ", " is not a parent of "));
            throw C0RU.createAndThrow();
        }
        this.A04 = i;
        this.A00 = i2;
        this.A02 = 0;
        this.A0B = 0;
    }

    public final boolean A0X() {
        return this.A08;
    }

    public final boolean A0Y() {
        return this.A0D;
    }

    public final boolean A0Z() {
        int i = this.A01;
        return i < this.A00 && (this.A09[(i * 5) + 1] & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0;
    }

    public final boolean A0a() {
        return this.A0C > 0;
    }

    public final boolean A0b() {
        return A0a() || this.A01 == this.A00;
    }

    public final boolean A0c() {
        return AbstractC56225RyY.A0G(this.A01 * 5, this.A09) != 0;
    }

    public final boolean A0d(int i) {
        return (this.A09[(i * 5) + 1] & 67108864) != 0;
    }

    public final boolean A0e(int i) {
        return (this.A09[(i * 5) + 1] & 134217728) != 0;
    }

    public final boolean A0f(int i) {
        return (this.A09[(i * 5) + 1] & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0;
    }

    public final boolean A0g(int i) {
        return AbstractC56225RyY.A0G(i * 5, this.A09) != 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0z("SlotReader(current=", AbstractC93724aA.A00(53), ", parent=", ", end=", ')', this.A01, A04(), this.A04, this.A00);
    }
}
