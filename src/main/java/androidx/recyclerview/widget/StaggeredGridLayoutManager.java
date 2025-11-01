package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36435HSq;
import p000X.AbstractC44221ww;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC54952cf;
import p000X.AbstractC882949k;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C11760Vo;
import p000X.C1w9;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C46R;
import p000X.C48760NRu;
import p000X.C49J;
import p000X.C4K7;
import p000X.C4O7;
import p000X.C4O8;
import p000X.C51541Ov7;
import p000X.C53941QjP;
import p000X.C54002QlP;
import p000X.ECF;
import p000X.InterfaceC90654Kx;
import p000X.QOP;
import p000X.QOY;
import p000X.RLM;

/* loaded from: classes10.dex */
public class StaggeredGridLayoutManager extends AbstractC882949k implements InterfaceC90654Kx {
    public int A00;
    public int A02;
    public int A05;
    public AbstractC44221ww A07;
    public AbstractC44221ww A08;
    public SavedState A0A;
    public boolean A0B;
    public boolean A0C;
    public C54002QlP[] A0G;
    public BitSet A0H;
    public int[] A0J;
    public final QOY A0L;
    public int A06 = -1;
    public boolean A0D = false;
    public boolean A0E = false;
    public int A03 = -1;
    public int A04 = Integer.MIN_VALUE;
    public C53941QjP A09 = new C53941QjP();
    public int A01 = 2;
    public final Rect A0K = AbstractC36435HSq.A0Y();
    public final QOP A0M = new QOP(this);
    public boolean A0I = false;
    public boolean A0F = true;
    public final Runnable A0N = new RLM(this);

    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C48760NRu(27);
        public int A00;
        public int A01;
        public int A02;
        public int A03;
        public List A04;
        public boolean A05;
        public boolean A06;
        public boolean A07;
        public int[] A08;
        public int[] A09;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A03);
            parcel.writeInt(this.A02);
            if (this.A02 > 0) {
                parcel.writeIntArray(this.A09);
            }
            parcel.writeInt(this.A01);
            if (this.A01 > 0) {
                parcel.writeIntArray(this.A08);
            }
            parcel.writeInt(this.A07 ? 1 : 0);
            parcel.writeInt(this.A05 ? 1 : 0);
            parcel.writeInt(this.A06 ? 1 : 0);
            parcel.writeList(this.A04);
        }
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.A02 = i2;
        A1q(i);
        this.A0L = new QOY();
        this.A07 = AbstractC44221ww.A00(this, this.A02);
        this.A08 = AbstractC44221ww.A00(this, 1 - this.A02);
    }

    private int A05() {
        if (A0V() != 0) {
            return AbstractC882949k.A04(A0g(0));
        }
        return 0;
    }

    private int A0B() {
        int iA0V = A0V();
        if (iA0V == 0) {
            return 0;
        }
        return AbstractC882949k.A04(A0g(iA0V - 1));
    }

    private int A0C(int i) {
        int iA05 = this.A0G[0].A05(i);
        for (int i2 = 1; i2 < this.A06; i2++) {
            int iA052 = this.A0G[i2].A05(i);
            if (iA052 > iA05) {
                iA05 = iA052;
            }
        }
        return iA05;
    }

    private int A0D(int i) {
        int iA06 = this.A0G[0].A06(i);
        for (int i2 = 1; i2 < this.A06; i2++) {
            int iA062 = this.A0G[i2].A06(i);
            if (iA062 < iA06) {
                iA06 = iA062;
            }
        }
        return iA06;
    }

    public static int A0E(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:451:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A0F(QOY qoy, C43591vq c43591vq, C43651vw c43651vw) {
        int i;
        boolean z;
        int iA0C;
        int iA03;
        boolean z2;
        int i2;
        int i3;
        C54002QlP c54002QlP;
        int iA02;
        int iA022;
        int iA0D;
        int iA09;
        AbstractC44221ww abstractC44221ww;
        int iA06;
        int iA092;
        boolean z3;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02;
        int i4;
        this.A0H.set(0, this.A06, true);
        QOY qoy2 = this.A0L;
        boolean z4 = qoy2.A06;
        int i5 = qoy.A04;
        if (z4) {
            i = Integer.MIN_VALUE;
            if (i5 == 1) {
                i = Integer.MAX_VALUE;
            }
        } else {
            i = i5 == 1 ? qoy.A02 + qoy.A00 : qoy.A05 - qoy.A00;
        }
        for (int i6 = 0; i6 < this.A06; i6++) {
            C54002QlP[] c54002QlPArr = this.A0G;
            if (!c54002QlPArr[i6].A03.isEmpty()) {
                A0R(c54002QlPArr[i6], i5, i);
            }
        }
        boolean z5 = this.A0E;
        AbstractC44221ww abstractC44221ww2 = this.A07;
        int iA032 = z5 ? abstractC44221ww2.A03() : abstractC44221ww2.A06();
        boolean z6 = false;
        while (true) {
            int i7 = qoy.A01;
            if (i7 >= 0) {
                z = i7 < c43651vw.A00();
            }
            if (!z || (!qoy2.A06 && this.A0H.isEmpty())) {
                break;
            }
            int i8 = 0;
            View viewA00 = C43591vq.A00(c43591vq, qoy.A01);
            qoy.A01 += qoy.A03;
            C51541Ov7 c51541Ov7 = (C51541Ov7) viewA00.getLayoutParams();
            int iA00 = c51541Ov7.A00();
            C53941QjP c53941QjP = this.A09;
            int[] iArr = c53941QjP.A01;
            if (iArr == null || iA00 >= iArr.length || (i4 = iArr[iA00]) == -1) {
                z2 = true;
                if (c51541Ov7.A01) {
                    c54002QlP = this.A0G[0];
                } else {
                    if (A0U(qoy.A04)) {
                        i8 = this.A06 - 1;
                        i2 = -1;
                        i3 = -1;
                    } else {
                        i2 = this.A06;
                        i3 = 1;
                    }
                    c54002QlP = null;
                    if (qoy.A04 == 1) {
                        int iA062 = abstractC44221ww2.A06();
                        int i9 = Integer.MAX_VALUE;
                        while (i8 != i2) {
                            C54002QlP c54002QlP2 = this.A0G[i8];
                            int iA05 = c54002QlP2.A05(iA062);
                            if (iA05 < i9) {
                                c54002QlP = c54002QlP2;
                                i9 = iA05;
                            }
                            i8 += i3;
                        }
                    } else {
                        int iA033 = abstractC44221ww2.A03();
                        int i10 = Integer.MIN_VALUE;
                        while (i8 != i2) {
                            C54002QlP c54002QlP3 = this.A0G[i8];
                            int iA063 = c54002QlP3.A06(iA033);
                            if (iA063 > i10) {
                                c54002QlP = c54002QlP3;
                                i10 = iA063;
                            }
                            i8 += i3;
                        }
                    }
                }
                C53941QjP.A01(c53941QjP, iA00);
                c53941QjP.A01[iA00] = c54002QlP.A04;
            } else {
                z2 = false;
                c54002QlP = this.A0G[i4];
            }
            c51541Ov7.A00 = c54002QlP;
            if (qoy.A04 == 1) {
                A0n(viewA00);
            } else {
                A0q(viewA00, 0);
            }
            boolean z7 = c51541Ov7.A01;
            int i11 = this.A02;
            if (z7) {
                if (i11 == 1) {
                    iA02 = this.A00;
                    iA022 = AbstractC882949k.A02(super.A00, super.A01, A0a() + A0X(), ((ViewGroup.LayoutParams) c51541Ov7).height, true);
                } else {
                    iA02 = AbstractC882949k.A02(super.A03, super.A04, A0Y() + A0Z(), ((ViewGroup.LayoutParams) c51541Ov7).width, true);
                    iA022 = this.A00;
                }
            } else if (i11 == 1) {
                iA02 = AbstractC882949k.A02(this.A05, super.A04, 0, ((ViewGroup.LayoutParams) c51541Ov7).width, false);
                iA022 = AbstractC882949k.A02(super.A00, super.A01, A0a() + A0X(), ((ViewGroup.LayoutParams) c51541Ov7).height, true);
            } else {
                iA02 = AbstractC882949k.A02(super.A03, super.A04, A0Y() + A0Z(), ((ViewGroup.LayoutParams) c51541Ov7).width, true);
                iA022 = AbstractC882949k.A02(this.A05, super.A01, 0, ((ViewGroup.LayoutParams) c51541Ov7).height, false);
            }
            Rect rect = this.A0K;
            A0s(viewA00, rect);
            C46R c46r = (C46R) viewA00.getLayoutParams();
            int iA0E = A0E(iA02, ((ViewGroup.MarginLayoutParams) c46r).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c46r).rightMargin + rect.right);
            int iA0E2 = A0E(iA022, ((ViewGroup.MarginLayoutParams) c46r).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c46r).bottomMargin + rect.bottom);
            if (A16(viewA00, c46r, iA0E, iA0E2)) {
                viewA00.measure(iA0E, iA0E2);
            }
            int i12 = qoy.A04;
            boolean z8 = c51541Ov7.A01;
            if (i12 == 1) {
                iA09 = z8 ? A0C(iA032) : c54002QlP.A05(iA032);
                iA0D = abstractC44221ww2.A09(viewA00) + iA09;
                if (z2 && c51541Ov7.A01) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A03 = new int[this.A06];
                    for (int i13 = 0; i13 < this.A06; i13++) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A03[i13] = iA09 - this.A0G[i13].A05(iA09);
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A00 = -1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A01 = iA00;
                    c53941QjP.A08(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
            } else {
                iA0D = z8 ? A0D(iA032) : c54002QlP.A06(iA032);
                iA09 = iA0D - abstractC44221ww2.A09(viewA00);
                if (z2 && c51541Ov7.A01) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.A03 = new int[this.A06];
                    for (int i14 = 0; i14 < this.A06; i14++) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.A03[i14] = this.A0G[i14].A06(iA0D) - iA0D;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.A00 = 1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.A01 = iA00;
                    c53941QjP.A08(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2);
                }
            }
            if (c51541Ov7.A01 && qoy.A03 == -1) {
                if (z2) {
                    this.A0I = true;
                } else {
                    int i15 = qoy.A04;
                    C54002QlP[] c54002QlPArr2 = this.A0G;
                    if (i15 == 1) {
                        int iA052 = c54002QlPArr2[0].A05(Integer.MIN_VALUE);
                        for (int i16 = 1; i16 < this.A06; i16++) {
                            if (this.A0G[i16].A05(Integer.MIN_VALUE) != iA052) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 = c53941QjP.A02(iA00);
                                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 != null) {
                                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02.A02 = true;
                                }
                            }
                        }
                    } else {
                        int iA064 = c54002QlPArr2[0].A06(Integer.MIN_VALUE);
                        for (int i17 = 1; i17 < this.A06; i17++) {
                            if (this.A0G[i17].A06(Integer.MIN_VALUE) != iA064) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 = c53941QjP.A02(iA00);
                                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 != null) {
                                }
                            }
                        }
                    }
                    this.A0I = true;
                }
            }
            int i18 = qoy.A04;
            boolean z9 = c51541Ov7.A01;
            if (i18 == 1) {
                if (z9) {
                    int i19 = this.A06;
                    while (true) {
                        i19--;
                        if (i19 < 0) {
                            break;
                        }
                        this.A0G[i19].A0B(viewA00);
                    }
                } else {
                    c51541Ov7.A00.A0B(viewA00);
                }
            } else if (z9) {
                int i20 = this.A06;
                while (true) {
                    i20--;
                    if (i20 < 0) {
                        break;
                    }
                    this.A0G[i20].A0C(viewA00);
                }
            } else {
                c51541Ov7.A00.A0C(viewA00);
            }
            if (A0T() && i11 == 1) {
                boolean z10 = c51541Ov7.A01;
                AbstractC44221ww abstractC44221ww3 = this.A08;
                iA092 = abstractC44221ww3.A03();
                if (!z10) {
                    iA092 -= ((this.A06 - 1) - c54002QlP.A04) * this.A05;
                }
                iA06 = iA092 - abstractC44221ww3.A09(viewA00);
            } else {
                if (c51541Ov7.A01) {
                    abstractC44221ww = this.A08;
                    iA06 = abstractC44221ww.A06();
                } else {
                    int i21 = c54002QlP.A04 * this.A05;
                    abstractC44221ww = this.A08;
                    iA06 = i21 + abstractC44221ww.A06();
                }
                iA092 = abstractC44221ww.A09(viewA00) + iA06;
                if (i11 != 1) {
                    AbstractC882949k.A07(viewA00, iA09, iA06, iA0D, iA092);
                }
                z3 = c51541Ov7.A01;
                int i22 = qoy2.A04;
                if (z3) {
                    A0R(c54002QlP, i22, i);
                } else {
                    for (int i23 = 0; i23 < this.A06; i23++) {
                        C54002QlP[] c54002QlPArr3 = this.A0G;
                        if (!c54002QlPArr3[i23].A03.isEmpty()) {
                            A0R(c54002QlPArr3[i23], i22, i);
                        }
                    }
                }
                A0N(qoy2, c43591vq);
                if (!qoy2.A08 && viewA00.hasFocusable()) {
                    boolean z11 = c51541Ov7.A01;
                    BitSet bitSet = this.A0H;
                    if (z11) {
                        bitSet.clear();
                    } else {
                        bitSet.set(c54002QlP.A04, false);
                    }
                }
                z6 = true;
            }
            AbstractC882949k.A07(viewA00, iA06, iA09, iA092, iA0D);
            z3 = c51541Ov7.A01;
            int i222 = qoy2.A04;
            if (z3) {
            }
            A0N(qoy2, c43591vq);
            if (!qoy2.A08) {
            }
            z6 = true;
        }
        if (!z6) {
            A0N(qoy2, c43591vq);
        }
        if (qoy2.A04 == -1) {
            iA03 = A0D(abstractC44221ww2.A06());
            iA0C = abstractC44221ww2.A06();
        } else {
            iA0C = A0C(abstractC44221ww2.A03());
            iA03 = abstractC44221ww2.A03();
        }
        int i24 = iA0C - iA03;
        if (i24 > 0) {
            return Math.min(qoy.A00, i24);
        }
        return 0;
    }

    private int A0G(C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (A0V() == 0 || i == 0) {
            return 0;
        }
        A0P(c43651vw, i);
        QOY qoy = this.A0L;
        int iA0F = A0F(qoy, c43591vq, c43651vw);
        if (qoy.A00 >= iA0F) {
            i = iA0F;
            if (i < 0) {
                i = -iA0F;
            }
        }
        this.A07.A0E(-i);
        this.A0B = this.A0E;
        qoy.A00 = 0;
        A0N(qoy, c43591vq);
        return i;
    }

    private int A0H(C43651vw c43651vw) {
        if (A0V() == 0) {
            return 0;
        }
        AbstractC44221ww abstractC44221ww = this.A07;
        boolean z = this.A0F;
        boolean z2 = !z;
        return AbstractC54952cf.A02(A0K(z2), A0J(z2), abstractC44221ww, this, c43651vw, z, this.A0E);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0071 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private View A0I() {
        int i;
        int iA0B;
        int iA0B2;
        ArrayList arrayList;
        int iA0V = A0V() - 1;
        int i2 = this.A06;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        if (this.A02 == 1) {
            i = A0T() ? 1 : -1;
        }
        int i3 = -1;
        if (!this.A0E) {
            i3 = iA0V + 1;
            iA0V = 0;
        }
        int i4 = iA0V < i3 ? 1 : -1;
        while (iA0V != i3) {
            View viewA0g = A0g(iA0V);
            C51541Ov7 c51541Ov7 = (C51541Ov7) viewA0g.getLayoutParams();
            if (bitSet.get(c51541Ov7.A00.A04)) {
                C54002QlP c54002QlP = c51541Ov7.A00;
                int iA06 = 0;
                if (this.A0E) {
                    int i5 = c54002QlP.A00;
                    if (i5 == Integer.MIN_VALUE) {
                        C54002QlP.A01(c54002QlP);
                        i5 = c54002QlP.A00;
                    }
                    if (i5 < this.A07.A03()) {
                        arrayList = c54002QlP.A03;
                        iA06 = ECF.A06(arrayList);
                        if (!((C51541Ov7) ((View) arrayList.get(iA06)).getLayoutParams()).A01) {
                            return viewA0g;
                        }
                    }
                    bitSet.clear(c51541Ov7.A00.A04);
                } else {
                    int i6 = c54002QlP.A01;
                    if (i6 == Integer.MIN_VALUE) {
                        C54002QlP.A02(c54002QlP);
                        i6 = c54002QlP.A01;
                    }
                    if (i6 > this.A07.A06()) {
                        arrayList = c54002QlP.A03;
                        if (!((C51541Ov7) ((View) arrayList.get(iA06)).getLayoutParams()).A01) {
                        }
                    }
                    bitSet.clear(c51541Ov7.A00.A04);
                }
            }
            if (!c51541Ov7.A01 && iA0V + i4 != i3) {
                View viewA0g2 = A0g(iA0V + i4);
                boolean z = this.A0E;
                AbstractC44221ww abstractC44221ww = this.A07;
                if (z) {
                    iA0B = abstractC44221ww.A08(viewA0g);
                    iA0B2 = abstractC44221ww.A08(viewA0g2);
                    if (iA0B < iA0B2) {
                        return viewA0g;
                    }
                } else {
                    iA0B = abstractC44221ww.A0B(viewA0g);
                    iA0B2 = abstractC44221ww.A0B(viewA0g2);
                    if (iA0B > iA0B2) {
                        return viewA0g;
                    }
                }
                if (iA0B == iA0B2) {
                    if (AbstractC93754aD.A1S(c51541Ov7.A00.A04 - ((C51541Ov7) viewA0g2.getLayoutParams()).A00.A04) != AbstractC93754aD.A1S(i)) {
                        return viewA0g;
                    }
                } else {
                    continue;
                }
            }
            iA0V += i4;
        }
        return null;
    }

    private View A0J(boolean z) {
        AbstractC44221ww abstractC44221ww = this.A07;
        int iA06 = abstractC44221ww.A06();
        int iA03 = abstractC44221ww.A03();
        View view = null;
        for (int iA0V = A0V() - 1; iA0V >= 0; iA0V--) {
            View viewA0g = A0g(iA0V);
            int iA0B = abstractC44221ww.A0B(viewA0g);
            int iA08 = abstractC44221ww.A08(viewA0g);
            if (iA08 > iA06 && iA0B < iA03) {
                if (iA08 <= iA03 || !z) {
                    return viewA0g;
                }
                if (view == null) {
                    view = viewA0g;
                }
            }
        }
        return view;
    }

    private View A0K(boolean z) {
        AbstractC44221ww abstractC44221ww = this.A07;
        int iA06 = abstractC44221ww.A06();
        int iA03 = abstractC44221ww.A03();
        int iA0V = A0V();
        View view = null;
        for (int i = 0; i < iA0V; i++) {
            View viewA0g = A0g(i);
            int iA0B = abstractC44221ww.A0B(viewA0g);
            if (abstractC44221ww.A08(viewA0g) > iA06 && iA0B < iA03) {
                if (iA0B >= iA06 || !z) {
                    return viewA0g;
                }
                if (view == null) {
                    view = viewA0g;
                }
            }
        }
        return view;
    }

    private void A0L() {
        this.A0E = (this.A02 == 1 || !A0T()) ? this.A0D : !this.A0D;
    }

    private void A0M(int i) {
        QOY qoy = this.A0L;
        qoy.A04 = i;
        qoy.A03 = this.A0E != AnonymousClass001.A1P(i, -1) ? -1 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x000f, code lost:
    
        if (r0 == (-1)) goto L227;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0N(QOY qoy, C43591vq c43591vq) {
        if (!qoy.A07 || qoy.A06) {
            return;
        }
        int i = qoy.A00;
        int i2 = qoy.A04;
        if (i != 0) {
            if (i2 != -1) {
                int i3 = qoy.A02;
                int iA05 = this.A0G[0].A05(i3);
                for (int i4 = 1; i4 < this.A06; i4++) {
                    int iA052 = this.A0G[i4].A05(i3);
                    if (iA052 < iA05) {
                        iA05 = iA052;
                    }
                }
                int i5 = iA05 - qoy.A02;
                int iMin = i5 >= 0 ? Math.min(i5, qoy.A00) + qoy.A05 : qoy.A05;
                while (A0V() > 0) {
                    View viewA0g = A0g(0);
                    AbstractC44221ww abstractC44221ww = this.A07;
                    if (abstractC44221ww.A08(viewA0g) > iMin || abstractC44221ww.A0C(viewA0g) > iMin) {
                        return;
                    }
                    C51541Ov7 c51541Ov7 = (C51541Ov7) viewA0g.getLayoutParams();
                    if (c51541Ov7.A01) {
                        for (int i6 = 0; i6 < this.A06; i6++) {
                            if (this.A0G[i6].A03.size() == 1) {
                                return;
                            }
                        }
                        for (int i7 = 0; i7 < this.A06; i7++) {
                            this.A0G[i7].A0A();
                        }
                    } else {
                        C54002QlP c54002QlP = c51541Ov7.A00;
                        if (c54002QlP.A03.size() == 1) {
                            return;
                        } else {
                            c54002QlP.A0A();
                        }
                    }
                    A0u(viewA0g, c43591vq);
                }
                return;
            }
            int i8 = qoy.A05;
            int iA06 = this.A0G[0].A06(i8);
            for (int i9 = 1; i9 < this.A06; i9++) {
                int iA062 = this.A0G[i9].A06(i8);
                if (iA062 > iA06) {
                    iA06 = iA062;
                }
            }
            int i10 = i8 - iA06;
            int iMin2 = i10 >= 0 ? qoy.A02 - Math.min(i10, qoy.A00) : qoy.A02;
            for (int iA0V = A0V() - 1; iA0V >= 0; iA0V--) {
                View viewA0g2 = A0g(iA0V);
                AbstractC44221ww abstractC44221ww2 = this.A07;
                if (abstractC44221ww2.A0B(viewA0g2) < iMin2 || abstractC44221ww2.A0D(viewA0g2) < iMin2) {
                    return;
                }
                C51541Ov7 c51541Ov72 = (C51541Ov7) viewA0g2.getLayoutParams();
                if (c51541Ov72.A01) {
                    for (int i11 = 0; i11 < this.A06; i11++) {
                        if (this.A0G[i11].A03.size() == 1) {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.A06; i12++) {
                        this.A0G[i12].A09();
                    }
                } else if (c51541Ov72.A00.A03.size() == 1) {
                    return;
                } else {
                    c51541Ov72.A00.A09();
                }
                A0u(viewA0g2, c43591vq);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:606:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x03b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0O(C43591vq c43591vq, C43651vw c43651vw, boolean z) {
        boolean z2;
        boolean z3;
        int iA04;
        int iA03;
        int i;
        int iA032;
        int iA06;
        int iA0B;
        boolean z4;
        int iA033;
        int iA0G;
        int i2;
        int i3;
        int i4;
        SavedState savedState;
        C54002QlP[] c54002QlPArr;
        QOP qop = this.A0M;
        SavedState savedState2 = this.A0A;
        if (!(savedState2 == null && this.A03 == -1) && c43651vw.A00() == 0) {
            A0x(c43591vq);
            qop.A00();
            return;
        }
        boolean z5 = true;
        if (qop.A04 && this.A03 == -1) {
            z2 = false;
            if (savedState2 != null) {
            }
        } else {
            z2 = true;
            qop.A00();
            SavedState savedState3 = this.A0A;
            if (savedState3 != null) {
                int i5 = savedState3.A02;
                if (i5 > 0) {
                    if (i5 == this.A06) {
                        for (int i6 = 0; i6 < this.A06; i6++) {
                            this.A0G[i6].A08();
                            SavedState savedState4 = this.A0A;
                            int iA034 = savedState4.A09[i6];
                            if (iA034 != Integer.MIN_VALUE) {
                                boolean z6 = savedState4.A05;
                                AbstractC44221ww abstractC44221ww = this.A07;
                                iA034 += z6 ? abstractC44221ww.A03() : abstractC44221ww.A06();
                            }
                            C54002QlP c54002QlP = this.A0G[i6];
                            c54002QlP.A01 = iA034;
                            c54002QlP.A00 = iA034;
                        }
                    } else {
                        savedState3.A09 = null;
                        savedState3.A02 = 0;
                        savedState3.A01 = 0;
                        savedState3.A08 = null;
                        savedState3.A04 = null;
                        savedState3.A00 = savedState3.A03;
                    }
                }
                SavedState savedState5 = this.A0A;
                this.A0C = savedState5.A06;
                A1r(savedState5.A07);
                A0L();
                SavedState savedState6 = this.A0A;
                int i7 = savedState6.A00;
                if (i7 != -1) {
                    this.A03 = i7;
                    z4 = savedState6.A05;
                } else {
                    z4 = this.A0E;
                }
                qop.A03 = z4;
                if (savedState6.A01 > 1) {
                    C53941QjP c53941QjP = this.A09;
                    c53941QjP.A01 = savedState6.A08;
                    c53941QjP.A00 = savedState6.A04;
                }
            } else {
                A0L();
                qop.A03 = this.A0E;
            }
            boolean z7 = false;
            if (c43651vw.A08 || (i = this.A03) == -1) {
                z3 = this.A0B;
                int iA00 = c43651vw.A00();
                if (z3) {
                    int iA0V = A0V();
                    for (int i8 = 0; i8 < iA0V; i8++) {
                        iA04 = AbstractC882949k.A04(A0g(i8));
                        if (iA04 >= 0 && iA04 < iA00) {
                            break;
                        }
                    }
                    iA04 = 0;
                    qop.A01 = iA04;
                    iA03 = Integer.MIN_VALUE;
                    qop.A00 = iA03;
                    qop.A04 = true;
                } else {
                    int iA0V2 = A0V();
                    while (true) {
                        iA0V2--;
                        if (iA0V2 < 0) {
                            break;
                        }
                        iA04 = AbstractC882949k.A04(A0g(iA0V2));
                        if (iA04 >= 0 && iA04 < iA00) {
                            break;
                        }
                    }
                    qop.A01 = iA04;
                    iA03 = Integer.MIN_VALUE;
                    qop.A00 = iA03;
                    qop.A04 = true;
                }
            } else if (i < 0 || i >= c43651vw.A00()) {
                this.A03 = -1;
                this.A04 = Integer.MIN_VALUE;
                z3 = this.A0B;
                int iA002 = c43651vw.A00();
                if (z3) {
                }
            } else {
                SavedState savedState7 = this.A0A;
                if (savedState7 == null || savedState7.A00 == -1 || savedState7.A02 < 1) {
                    View viewA17 = A17(i);
                    if (viewA17 != null) {
                        qop.A01 = this.A0E ? A0B() : A05();
                        if (this.A04 != Integer.MIN_VALUE) {
                            boolean z8 = qop.A03;
                            AbstractC44221ww abstractC44221ww2 = this.A07;
                            if (z8) {
                                iA06 = abstractC44221ww2.A03() - this.A04;
                                iA0B = abstractC44221ww2.A08(viewA17);
                            } else {
                                iA06 = abstractC44221ww2.A06() + this.A04;
                                iA0B = abstractC44221ww2.A0B(viewA17);
                            }
                            iA03 = iA06 - iA0B;
                        } else {
                            AbstractC44221ww abstractC44221ww3 = this.A07;
                            if (abstractC44221ww3.A09(viewA17) > abstractC44221ww3.A07()) {
                                iA03 = qop.A03 ? abstractC44221ww3.A03() : abstractC44221ww3.A06();
                            } else {
                                int iA0B2 = abstractC44221ww3.A0B(viewA17) - abstractC44221ww3.A06();
                                if (iA0B2 < 0) {
                                    iA03 = -iA0B2;
                                } else {
                                    iA03 = abstractC44221ww3.A03() - abstractC44221ww3.A08(viewA17);
                                    if (iA03 >= 0) {
                                        qop.A00 = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        }
                        qop.A00 = iA03;
                    } else {
                        int i9 = this.A03;
                        qop.A01 = i9;
                        int i10 = this.A04;
                        if (i10 == Integer.MIN_VALUE) {
                            if (A0V() != 0 ? AbstractC22357AkI.A1W(i9, A05()) == this.A0E : this.A0E) {
                                z7 = true;
                            }
                            qop.A03 = z7;
                            AbstractC44221ww abstractC44221ww4 = qop.A06.A07;
                            iA032 = z7 ? abstractC44221ww4.A03() : abstractC44221ww4.A06();
                        } else {
                            boolean z9 = qop.A03;
                            AbstractC44221ww abstractC44221ww5 = qop.A06.A07;
                            iA032 = z9 ? abstractC44221ww5.A03() - i10 : abstractC44221ww5.A06() + i10;
                        }
                        qop.A00 = iA032;
                        qop.A02 = true;
                    }
                } else {
                    qop.A00 = Integer.MIN_VALUE;
                    qop.A01 = i;
                }
                qop.A04 = true;
            }
        }
        if (this.A0A == null && this.A03 == -1 && (qop.A03 != this.A0B || A0T() != this.A0C)) {
            this.A09.A03();
            qop.A02 = true;
        }
        if (A0V() > 0 && ((savedState = this.A0A) == null || savedState.A02 < 1)) {
            if (qop.A02) {
                for (int i11 = 0; i11 < this.A06; i11++) {
                    C54002QlP[] c54002QlPArr2 = this.A0G;
                    c54002QlPArr2[i11].A08();
                    int i12 = qop.A00;
                    if (i12 != Integer.MIN_VALUE) {
                        C54002QlP c54002QlP2 = c54002QlPArr2[i11];
                        c54002QlP2.A01 = i12;
                        c54002QlP2.A00 = i12;
                    }
                }
            } else if (!z2) {
                int[] iArr = qop.A05;
                if (iArr == null) {
                    int i13 = 0;
                    while (true) {
                        int i14 = this.A06;
                        c54002QlPArr = this.A0G;
                        if (i13 >= i14) {
                            break;
                        }
                        C54002QlP c54002QlP3 = c54002QlPArr[i13];
                        boolean z10 = this.A0E;
                        int i15 = qop.A00;
                        int iA05 = z10 ? c54002QlP3.A05(Integer.MIN_VALUE) : c54002QlP3.A06(Integer.MIN_VALUE);
                        c54002QlP3.A08();
                        if (iA05 != Integer.MIN_VALUE) {
                            AbstractC44221ww abstractC44221ww6 = c54002QlP3.A05.A07;
                            if (z10) {
                                if (iA05 >= abstractC44221ww6.A03()) {
                                    if (i15 != Integer.MIN_VALUE) {
                                        iA05 += i15;
                                    }
                                    c54002QlP3.A00 = iA05;
                                    c54002QlP3.A01 = iA05;
                                }
                            } else if (iA05 > abstractC44221ww6.A06()) {
                            }
                        }
                        i13++;
                    }
                    int length = c54002QlPArr.length;
                    int[] iArr2 = qop.A05;
                    if (iArr2 == null || iArr2.length < length) {
                        qop.A05 = new int[qop.A06.A0G.length];
                    }
                    for (int i16 = 0; i16 < length; i16++) {
                        qop.A05[i16] = c54002QlPArr[i16].A06(Integer.MIN_VALUE);
                    }
                } else {
                    for (int i17 = 0; i17 < this.A06; i17++) {
                        C54002QlP c54002QlP4 = this.A0G[i17];
                        c54002QlP4.A08();
                        int i18 = iArr[i17];
                        c54002QlP4.A01 = i18;
                        c54002QlP4.A00 = i18;
                    }
                }
            }
        }
        A0w(c43591vq);
        QOY qoy = this.A0L;
        qoy.A07 = false;
        this.A0I = false;
        AbstractC44221ww abstractC44221ww7 = this.A08;
        int iA07 = abstractC44221ww7.A07();
        this.A05 = iA07 / this.A06;
        this.A00 = View.MeasureSpec.makeMeasureSpec(iA07, abstractC44221ww7.A05());
        A0Q(c43651vw, qop.A01);
        if (qop.A03) {
            A0M(-1);
            A0F(qoy, c43591vq, c43651vw);
            A0M(1);
        } else {
            A0M(1);
            A0F(qoy, c43591vq, c43651vw);
            A0M(-1);
        }
        qoy.A01 = qop.A01 + qoy.A03;
        A0F(qoy, c43591vq, c43651vw);
        if (abstractC44221ww7.A05() != 1073741824) {
            int iA0V3 = A0V();
            float fMax = 0.0f;
            for (int i19 = 0; i19 < iA0V3; i19++) {
                View viewA0g = A0g(i19);
                float fA09 = abstractC44221ww7.A09(viewA0g);
                if (fA09 >= fMax) {
                    if (((C51541Ov7) viewA0g.getLayoutParams()).A01) {
                        fA09 = (fA09 * 1.0f) / this.A06;
                    }
                    fMax = Math.max(fMax, fA09);
                }
            }
            int i20 = this.A05;
            int iA0A = AbstractC36435HSq.A0A(fMax, this.A06);
            if (abstractC44221ww7.A05() == Integer.MIN_VALUE) {
                iA0A = Math.min(iA0A, abstractC44221ww7.A07());
            }
            this.A05 = iA0A / this.A06;
            this.A00 = View.MeasureSpec.makeMeasureSpec(iA0A, abstractC44221ww7.A05());
            if (this.A05 != i20) {
                for (int i21 = 0; i21 < iA0V3; i21++) {
                    View viewA0g2 = A0g(i21);
                    C51541Ov7 c51541Ov7 = (C51541Ov7) viewA0g2.getLayoutParams();
                    if (!c51541Ov7.A01) {
                        if (A0T() && this.A02 == 1) {
                            int i22 = -((this.A06 - 1) - c51541Ov7.A00.A04);
                            i3 = i22 * this.A05;
                            i4 = i22 * i20;
                        } else {
                            int i23 = c51541Ov7.A00.A04;
                            i3 = i23 * this.A05;
                            i4 = i23 * i20;
                            if (this.A02 != 1) {
                                viewA0g2.offsetTopAndBottom(i3 - i4);
                            }
                        }
                        viewA0g2.offsetLeftAndRight(i3 - i4);
                    }
                }
            }
        }
        if (A0V() > 0) {
            if (this.A0E) {
                int iA0C = A0C(Integer.MIN_VALUE);
                if (iA0C != Integer.MIN_VALUE) {
                    AbstractC44221ww abstractC44221ww8 = this.A07;
                    int iA035 = abstractC44221ww8.A03() - iA0C;
                    if (iA035 > 0 && (i2 = iA035 - (-A0G(c43591vq, c43651vw, -iA035))) > 0) {
                        abstractC44221ww8.A0E(i2);
                    }
                }
                int iA0D = A0D(Integer.MAX_VALUE);
                if (iA0D != Integer.MAX_VALUE && (iA06 = iA0D - this.A07.A06()) > 0) {
                    A0G(c43591vq, c43651vw, iA06);
                }
            } else {
                int iA0D2 = A0D(Integer.MAX_VALUE);
                if (iA0D2 != Integer.MAX_VALUE) {
                    AbstractC44221ww abstractC44221ww9 = this.A07;
                    int iA062 = iA0D2 - abstractC44221ww9.A06();
                    if (iA062 > 0 && (iA0G = iA062 - A0G(c43591vq, c43651vw, iA062)) > 0) {
                        abstractC44221ww9.A0E(-iA0G);
                    }
                }
                int iA0C2 = A0C(Integer.MIN_VALUE);
                if (iA0C2 != Integer.MIN_VALUE && (iA033 = this.A07.A03() - iA0C2) > 0) {
                    int iA063 = -iA033;
                    A0G(c43591vq, c43651vw, iA063);
                }
            }
        }
        if (!z || c43651vw.A08 || this.A01 == 0 || A0V() <= 0 || (!this.A0I && A0I() == null)) {
            z5 = false;
        } else {
            Runnable runnable = this.A0N;
            RecyclerView recyclerView = super.A07;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(runnable);
            }
            if (!A1s()) {
            }
        }
        if (c43651vw.A08) {
            qop.A00();
        }
        this.A0B = qop.A03;
        this.A0C = A0T();
        if (z5) {
            qop.A00();
            A0O(c43591vq, c43651vw, false);
        }
    }

    private void A0P(C43651vw c43651vw, int i) {
        int iA05;
        int i2;
        if (i > 0) {
            iA05 = A0B();
            i2 = 1;
        } else {
            iA05 = A05();
            i2 = -1;
        }
        QOY qoy = this.A0L;
        qoy.A07 = true;
        A0Q(c43651vw, iA05);
        A0M(i2);
        qoy.A01 = iA05 + qoy.A03;
        qoy.A00 = Math.abs(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0Q(C43651vw c43651vw, int i) {
        boolean z;
        int iA07;
        int i2;
        RecyclerView recyclerView;
        boolean z2;
        AbstractC44221ww abstractC44221ww;
        int i3;
        QOY qoy = this.A0L;
        boolean z3 = false;
        qoy.A00 = 0;
        qoy.A01 = i;
        C4O7 c4o7 = super.A06;
        if (c4o7 != null) {
            z = c4o7.A05;
        }
        if (z && (i3 = c43651vw.A06) != -1) {
            boolean z4 = this.A0E;
            boolean zA1W = AbstractC22357AkI.A1W(i3, i);
            iA07 = this.A07.A07();
            if (z4 != zA1W) {
                i2 = iA07;
                iA07 = 0;
            }
            recyclerView = super.A07;
            if (recyclerView == null) {
                z2 = recyclerView.A0U;
            }
            abstractC44221ww = this.A07;
            if (z2) {
                qoy.A02 = abstractC44221ww.A01() + iA07;
                qoy.A05 = -i2;
            } else {
                qoy.A05 = abstractC44221ww.A06() - i2;
                qoy.A02 = abstractC44221ww.A03() + iA07;
            }
            qoy.A08 = false;
            qoy.A07 = true;
            if (abstractC44221ww.A05() == 0 && abstractC44221ww.A01() == 0) {
                z3 = true;
            }
            qoy.A06 = z3;
        }
        iA07 = 0;
        i2 = 0;
        recyclerView = super.A07;
        if (recyclerView == null) {
        }
        abstractC44221ww = this.A07;
        if (z2) {
        }
        qoy.A08 = false;
        qoy.A07 = true;
        if (abstractC44221ww.A05() == 0) {
            z3 = true;
        }
        qoy.A06 = z3;
    }

    private void A0R(C54002QlP c54002QlP, int i, int i2) {
        int i3 = c54002QlP.A02;
        if (i == -1) {
            int i4 = c54002QlP.A01;
            if (i4 == Integer.MIN_VALUE) {
                C54002QlP.A02(c54002QlP);
                i4 = c54002QlP.A01;
            }
            if (i4 + i3 > i2) {
                return;
            }
        } else {
            int i5 = c54002QlP.A00;
            if (i5 == Integer.MIN_VALUE) {
                C54002QlP.A01(c54002QlP);
                i5 = c54002QlP.A00;
            }
            if (i5 - i3 < i2) {
                return;
            }
        }
        this.A0H.set(c54002QlP.A04, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0S(StaggeredGridLayoutManager staggeredGridLayoutManager, int i, int i2, int i3) {
        int i4;
        int i5;
        int iA0B = staggeredGridLayoutManager.A0E ? staggeredGridLayoutManager.A0B() : staggeredGridLayoutManager.A05();
        if (i3 == 8) {
            i4 = i2 + 1;
            if (i >= i2) {
                i4 = i + 1;
                i5 = i2;
            }
            C53941QjP c53941QjP = staggeredGridLayoutManager.A09;
            c53941QjP.A05(i5);
            if (i3 != 1) {
                c53941QjP.A06(i, i2);
            } else if (i3 == 2) {
                c53941QjP.A07(i, i2);
            } else if (i3 == 8) {
                c53941QjP.A07(i, 1);
                c53941QjP.A06(i2, 1);
            }
            if (i4 <= iA0B) {
                if (i5 <= (staggeredGridLayoutManager.A0E ? staggeredGridLayoutManager.A05() : staggeredGridLayoutManager.A0B())) {
                    staggeredGridLayoutManager.A0i();
                    return;
                }
                return;
            }
            return;
        }
        i4 = i + i2;
        i5 = i;
        C53941QjP c53941QjP2 = staggeredGridLayoutManager.A09;
        c53941QjP2.A05(i5);
        if (i3 != 1) {
        }
        if (i4 <= iA0B) {
        }
    }

    private boolean A0T() {
        return super.A07.getLayoutDirection() == 1;
    }

    private boolean A0U(int i) {
        if (this.A02 == 0) {
            return AnonymousClass001.A1P(i, -1) != this.A0E;
        }
        return AnonymousClass001.A1P(AnonymousClass001.A1P(i, -1) ? 1 : 0, this.A0E ? 1 : 0) == A0T();
    }

    @Override // p000X.AbstractC882949k
    public int A1A(C43591vq c43591vq, C43651vw c43651vw) {
        if (this.A02 == 1) {
            return Math.min(this.A06, c43651vw.A00());
        }
        return -1;
    }

    @Override // p000X.AbstractC882949k
    public int A1B(C43591vq c43591vq, C43651vw c43651vw) {
        if (this.A02 == 0) {
            return Math.min(this.A06, c43651vw.A00());
        }
        return -1;
    }

    @Override // p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        return A0G(c43591vq, c43651vw, i);
    }

    @Override // p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        return A0G(c43591vq, c43651vw, i);
    }

    @Override // p000X.AbstractC882949k
    public int A1E(C43651vw c43651vw) {
        if (A0V() == 0) {
            return 0;
        }
        AbstractC44221ww abstractC44221ww = this.A07;
        boolean z = this.A0F;
        boolean z2 = !z;
        return AbstractC54952cf.A00(A0K(z2), A0J(z2), abstractC44221ww, this, c43651vw, z);
    }

    @Override // p000X.AbstractC882949k
    public int A1F(C43651vw c43651vw) {
        return A0H(c43651vw);
    }

    @Override // p000X.AbstractC882949k
    public int A1G(C43651vw c43651vw) {
        if (A0V() == 0) {
            return 0;
        }
        AbstractC44221ww abstractC44221ww = this.A07;
        boolean z = this.A0F;
        boolean z2 = !z;
        return AbstractC54952cf.A01(A0K(z2), A0J(z2), abstractC44221ww, this, c43651vw, z);
    }

    @Override // p000X.AbstractC882949k
    public int A1H(C43651vw c43651vw) {
        if (A0V() == 0) {
            return 0;
        }
        AbstractC44221ww abstractC44221ww = this.A07;
        boolean z = this.A0F;
        boolean z2 = !z;
        return AbstractC54952cf.A00(A0K(z2), A0J(z2), abstractC44221ww, this, c43651vw, z);
    }

    @Override // p000X.AbstractC882949k
    public int A1I(C43651vw c43651vw) {
        return A0H(c43651vw);
    }

    @Override // p000X.AbstractC882949k
    public int A1J(C43651vw c43651vw) {
        if (A0V() == 0) {
            return 0;
        }
        AbstractC44221ww abstractC44221ww = this.A07;
        boolean z = this.A0F;
        boolean z2 = !z;
        return AbstractC54952cf.A01(A0K(z2), A0J(z2), abstractC44221ww, this, c43651vw, z);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.Parcelable, androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    @Override // p000X.AbstractC882949k
    public Parcelable A1K() {
        ?? obj;
        int iA06;
        int iA062;
        int[] iArr;
        SavedState savedState = this.A0A;
        if (savedState != null) {
            obj = new SavedState();
            obj.A02 = savedState.A02;
            obj.A00 = savedState.A00;
            obj.A03 = savedState.A03;
            obj.A09 = savedState.A09;
            obj.A01 = savedState.A01;
            obj.A08 = savedState.A08;
            obj.A07 = savedState.A07;
            obj.A05 = savedState.A05;
            obj.A06 = savedState.A06;
            obj.A04 = savedState.A04;
        } else {
            obj = new Object();
            obj.A07 = this.A0D;
            obj.A05 = this.A0B;
            obj.A06 = this.A0C;
            C53941QjP c53941QjP = this.A09;
            if (c53941QjP == null || (iArr = c53941QjP.A01) == null) {
                obj.A01 = 0;
            } else {
                obj.A08 = iArr;
                obj.A01 = iArr.length;
                obj.A04 = c53941QjP.A00;
            }
            if (A0V() <= 0) {
                obj.A00 = -1;
                obj.A03 = -1;
                obj.A02 = 0;
                return obj;
            }
            obj.A00 = this.A0B ? A0B() : A05();
            View viewA0J = this.A0E ? A0J(true) : A0K(true);
            obj.A03 = viewA0J == null ? -1 : AbstractC882949k.A04(viewA0J);
            int i = this.A06;
            obj.A02 = i;
            obj.A09 = new int[i];
            for (int i2 = 0; i2 < this.A06; i2++) {
                boolean z = this.A0B;
                C54002QlP c54002QlP = this.A0G[i2];
                if (z) {
                    iA06 = c54002QlP.A05(Integer.MIN_VALUE);
                    if (iA06 != Integer.MIN_VALUE) {
                        iA062 = this.A07.A03();
                        iA06 -= iA062;
                    }
                } else {
                    iA06 = c54002QlP.A06(Integer.MIN_VALUE);
                    if (iA06 != Integer.MIN_VALUE) {
                        iA062 = this.A07.A06();
                        iA06 -= iA062;
                    }
                }
                obj.A09[i2] = iA06;
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x0087, code lost:
    
        if (r11.A02 == 1) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x00a2, code lost:
    
        if (r11.A02 == 0) goto L301;
     */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00a4  */
    @Override // p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A1L(View view, C43591vq c43591vq, C43651vw c43651vw, int i) {
        RecyclerView recyclerView;
        View viewA0k;
        int i2;
        View viewA07;
        if (A0V() != 0 && (recyclerView = super.A07) != null && (viewA0k = recyclerView.A0k(view)) != null && !super.A05.A04.contains(viewA0k)) {
            A0L();
            if (i != 1) {
                if (i == 2) {
                    i2 = (this.A02 == 1 || !A0T()) ? 1 : -1;
                } else if (i != 17) {
                    if (i != 33) {
                        if (i == 66) {
                        }
                    }
                }
            } else if (this.A02 == 1 || !A0T()) {
            }
            C51541Ov7 c51541Ov7 = (C51541Ov7) viewA0k.getLayoutParams();
            boolean z = c51541Ov7.A01;
            C54002QlP c54002QlP = c51541Ov7.A00;
            int iA0B = i2 == 1 ? A0B() : A05();
            A0Q(c43651vw, iA0B);
            A0M(i2);
            QOY qoy = this.A0L;
            qoy.A01 = qoy.A03 + iA0B;
            qoy.A00 = (int) (this.A07.A07() * 0.33333334f);
            qoy.A08 = true;
            qoy.A07 = false;
            A0F(qoy, c43591vq, c43651vw);
            this.A0B = this.A0E;
            if (!z && (viewA07 = c54002QlP.A07(iA0B, i2)) != null && viewA07 != viewA0k) {
                return viewA07;
            }
            if (A0U(i2)) {
                for (int i3 = this.A06 - 1; i3 >= 0; i3--) {
                    View viewA072 = this.A0G[i3].A07(iA0B, i2);
                    if (viewA072 != null && viewA072 != viewA0k) {
                        return viewA072;
                    }
                }
            } else {
                for (int i4 = 0; i4 < this.A06; i4++) {
                    View viewA073 = this.A0G[i4].A07(iA0B, i2);
                    if (viewA073 != null && viewA073 != viewA0k) {
                        return viewA073;
                    }
                }
            }
            boolean zA1P = AnonymousClass001.A1P(!this.A0D ? 1 : 0, AnonymousClass001.A1P(i2, -1) ? 1 : 0);
            if (!z) {
                View viewA17 = A17(zA1P ? c54002QlP.A03() : c54002QlP.A04());
                if (viewA17 != null && viewA17 != viewA0k) {
                    return viewA17;
                }
            }
            if (A0U(i2)) {
                for (int i5 = this.A06 - 1; i5 >= 0; i5--) {
                    if (i5 != c54002QlP.A04) {
                        C54002QlP c54002QlP2 = this.A0G[i5];
                        View viewA172 = A17(zA1P ? c54002QlP2.A03() : c54002QlP2.A04());
                        if (viewA172 != null && viewA172 != viewA0k) {
                            return viewA172;
                        }
                    }
                }
            } else {
                for (int i6 = 0; i6 < this.A06; i6++) {
                    C54002QlP c54002QlP3 = this.A0G[i6];
                    View viewA173 = A17(zA1P ? c54002QlP3.A03() : c54002QlP3.A04());
                    if (viewA173 != null && viewA173 != viewA0k) {
                        return viewA173;
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        int i = -1;
        int i2 = -2;
        if (this.A02 == 0) {
            i = -2;
            i2 = -1;
        }
        return new C51541Ov7(i, i2);
    }

    @Override // p000X.AbstractC882949k
    public C46R A1N(Context context, AttributeSet attributeSet) {
        return new C51541Ov7(context, attributeSet);
    }

    @Override // p000X.AbstractC882949k
    public C46R A1O(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C51541Ov7((ViewGroup.MarginLayoutParams) layoutParams) : new C51541Ov7(layoutParams);
    }

    @Override // p000X.AbstractC882949k
    public void A1P() {
        this.A09.A03();
        A0i();
    }

    @Override // p000X.AbstractC882949k
    public void A1Q(int i) {
        super.A1Q(i);
        for (int i2 = 0; i2 < this.A06; i2++) {
            C54002QlP c54002QlP = this.A0G[i2];
            int i3 = c54002QlP.A01;
            if (i3 != Integer.MIN_VALUE) {
                c54002QlP.A01 = i3 + i;
            }
            int i4 = c54002QlP.A00;
            if (i4 != Integer.MIN_VALUE) {
                c54002QlP.A00 = i4 + i;
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1R(int i) {
        super.A1R(i);
        for (int i2 = 0; i2 < this.A06; i2++) {
            C54002QlP c54002QlP = this.A0G[i2];
            int i3 = c54002QlP.A01;
            if (i3 != Integer.MIN_VALUE) {
                c54002QlP.A01 = i3 + i;
            }
            int i4 = c54002QlP.A00;
            if (i4 != Integer.MIN_VALUE) {
                c54002QlP.A00 = i4 + i;
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1S(int i) {
        if (i == 0) {
            A1s();
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1T(int i) {
        SavedState savedState = this.A0A;
        if (savedState != null && savedState.A00 != i) {
            savedState.A09 = null;
            savedState.A02 = 0;
            savedState.A00 = -1;
            savedState.A03 = -1;
        }
        this.A03 = i;
        this.A04 = Integer.MIN_VALUE;
        A0i();
    }

    @Override // p000X.AbstractC882949k
    public void A1U(int i, int i2) {
        A0S(this, i, i2, 4);
    }

    @Override // p000X.AbstractC882949k
    public void A1V(Rect rect, int i, int i2) {
        int iA01;
        int iA012;
        int iA0Y = A0Y() + A0Z();
        int iA0a = A0a() + A0X();
        if (this.A02 == 1) {
            iA012 = AbstractC882949k.A01(i2, rect.height() + iA0a, super.A07.getMinimumHeight());
            iA01 = AbstractC882949k.A01(i, (this.A05 * this.A06) + iA0Y, super.A07.getMinimumWidth());
        } else {
            iA01 = AbstractC882949k.A01(i, rect.width() + iA0Y, super.A07.getMinimumWidth());
            iA012 = AbstractC882949k.A01(i2, (this.A05 * this.A06) + iA0a, super.A07.getMinimumHeight());
        }
        super.A07.setMeasuredDimension(iA01, iA012);
    }

    @Override // p000X.AbstractC882949k
    public void A1W(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.A0A = savedState;
            if (this.A03 != -1) {
                savedState.A09 = null;
                savedState.A02 = 0;
                savedState.A00 = -1;
                savedState.A03 = -1;
                savedState.A09 = null;
                savedState.A02 = 0;
                savedState.A01 = 0;
                savedState.A08 = null;
                savedState.A04 = null;
            }
            A0i();
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1X(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        C11760Vo c11760VoA00;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C51541Ov7)) {
            super.A0t(view, accessibilityNodeInfoCompat);
            return;
        }
        C51541Ov7 c51541Ov7 = (C51541Ov7) layoutParams;
        int i = this.A02;
        C54002QlP c54002QlP = c51541Ov7.A00;
        int i2 = c54002QlP == null ? -1 : c54002QlP.A04;
        boolean z = c51541Ov7.A01;
        if (i == 0) {
            c11760VoA00 = C11760Vo.A00(i2, z ? this.A06 : 1, -1, -1, false, false);
        } else {
            c11760VoA00 = C11760Vo.A00(-1, -1, i2, z ? this.A06 : 1, false, false);
        }
        accessibilityNodeInfoCompat.A0H(c11760VoA00);
    }

    @Override // p000X.AbstractC882949k
    public void A1Y(AccessibilityEvent accessibilityEvent) {
        super.A1Y(accessibilityEvent);
        if (A0V() > 0) {
            View viewA0K = A0K(false);
            View viewA0J = A0J(false);
            if (viewA0K == null || viewA0J == null) {
                return;
            }
            int iA04 = AbstractC882949k.A04(viewA0K);
            int iA042 = AbstractC882949k.A04(viewA0J);
            if (iA04 < iA042) {
                accessibilityEvent.setFromIndex(iA04);
                accessibilityEvent.setToIndex(iA042);
            } else {
                accessibilityEvent.setFromIndex(iA042);
                accessibilityEvent.setToIndex(iA04);
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1Z(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        super.A1Z(accessibilityNodeInfoCompat, c43591vq, c43651vw);
        accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(273));
    }

    @Override // p000X.AbstractC882949k
    public void A1a(C4K7 c4k7) {
        this.A09.A03();
        for (int i = 0; i < this.A06; i++) {
            this.A0G[i].A08();
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1b(C49J c49j, C43651vw c43651vw, int i, int i2) {
        int iA05;
        int iA06;
        if (this.A02 != 0) {
            i = i2;
        }
        if (A0V() == 0 || i == 0) {
            return;
        }
        A0P(c43651vw, i);
        int[] iArr = this.A0J;
        if (iArr == null || iArr.length < this.A06) {
            this.A0J = new int[this.A06];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.A06; i4++) {
            QOY qoy = this.A0L;
            if (qoy.A03 == -1) {
                iA05 = qoy.A05;
                iA06 = this.A0G[i4].A06(iA05);
            } else {
                iA05 = this.A0G[i4].A05(qoy.A02);
                iA06 = qoy.A02;
            }
            int i5 = iA05 - iA06;
            if (i5 >= 0) {
                this.A0J[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.A0J, 0, i3);
        for (int i6 = 0; i6 < i3; i6++) {
            QOY qoy2 = this.A0L;
            int i7 = qoy2.A01;
            if (i7 < 0 || i7 >= c43651vw.A00()) {
                return;
            }
            c49j.A7K(i7, this.A0J[i6]);
            qoy2.A01 += qoy2.A03;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        A0O(c43591vq, c43651vw, true);
    }

    @Override // p000X.AbstractC882949k
    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        A0h();
        Runnable runnable = this.A0N;
        RecyclerView recyclerView2 = super.A07;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i = 0; i < this.A06; i++) {
            this.A0G[i].A08();
        }
        recyclerView.requestLayout();
    }

    @Override // p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        this.A03 = -1;
        this.A04 = Integer.MIN_VALUE;
        this.A0A = null;
        this.A0M.A00();
    }

    @Override // p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C4O8 c4o8 = new C4O8(recyclerView.getContext());
        ((C4O7) c4o8).A00 = i;
        A11(c4o8);
    }

    @Override // p000X.AbstractC882949k
    public void A1g(RecyclerView recyclerView, int i, int i2) {
        A0S(this, i, i2, 1);
    }

    @Override // p000X.AbstractC882949k
    public void A1h(RecyclerView recyclerView, int i, int i2) {
        A0S(this, i, i2, 8);
    }

    @Override // p000X.AbstractC882949k
    public void A1i(RecyclerView recyclerView, int i, int i2) {
        A0S(this, i, i2, 2);
    }

    @Override // p000X.AbstractC882949k
    public void A1j(String str) {
        if (this.A0A == null) {
            super.A1j(str);
        }
    }

    @Override // p000X.AbstractC882949k
    public boolean A1k() {
        return this.A01 != 0;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1l() {
        return this.A0D;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1m() {
        return this.A0A == null;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1n() {
        return this.A02 == 0;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1o() {
        return this.A02 == 1;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1p(C46R c46r) {
        return c46r instanceof C51541Ov7;
    }

    public void A1q(int i) {
        A1j(null);
        if (i != this.A06) {
            this.A09.A03();
            A0i();
            this.A06 = i;
            this.A0H = new BitSet(i);
            C54002QlP[] c54002QlPArr = new C54002QlP[i];
            this.A0G = c54002QlPArr;
            for (int i2 = 0; i2 < i; i2++) {
                c54002QlPArr[i2] = new C54002QlP(this, i2);
            }
            A0i();
        }
    }

    public void A1r(boolean z) {
        A1j(null);
        SavedState savedState = this.A0A;
        if (savedState != null && savedState.A07 != z) {
            savedState.A07 = z;
        }
        this.A0D = z;
        A0i();
    }

    public boolean A1s() {
        int iA05;
        int iA0B;
        int i;
        if (A0V() != 0 && this.A01 != 0 && super.A0B) {
            if (this.A0E) {
                iA05 = A0B();
                iA0B = A05();
            } else {
                iA05 = A05();
                iA0B = A0B();
            }
            if (iA05 == 0 && A0I() != null) {
                this.A09.A03();
            } else if (this.A0I) {
                int i2 = this.A0E ? -1 : 1;
                C53941QjP c53941QjP = this.A09;
                int i3 = iA0B + 1;
                List list = c53941QjP.A00;
                if (list != null) {
                    int size = list.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00 = C53941QjP.A00(c53941QjP, i4);
                        int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00.A01;
                        if (i5 >= i3) {
                            break;
                        }
                        if (i5 >= iA05 && (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00.A00 == i2 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00.A02)) {
                            int i6 = -i2;
                            List list2 = c53941QjP.A00;
                            if (list2 != null) {
                                int size2 = list2.size();
                                for (int i7 = 0; i7 < size2; i7++) {
                                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA002 = C53941QjP.A00(c53941QjP, i7);
                                    int i8 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA002.A01;
                                    if (i8 >= i5) {
                                        break;
                                    }
                                    if (i8 >= iA05 && (i6 == 0 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA002.A00 == i6 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA002.A02)) {
                                        i = i8 + 1;
                                        break;
                                    }
                                }
                                i = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00.A01;
                                c53941QjP.A04(i);
                            } else {
                                i = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA00.A01;
                                c53941QjP.A04(i);
                            }
                        }
                    }
                }
                this.A0I = false;
                c53941QjP.A04(i3);
            }
            super.A0F = true;
            A0i();
            return true;
        }
        return false;
    }

    public int[] A1t() {
        int[] iArr = new int[this.A06];
        for (int i = 0; i < this.A06; i++) {
            C54002QlP c54002QlP = this.A0G[i];
            boolean z = c54002QlP.A05.A0D;
            int size = c54002QlP.A03.size();
            iArr[i] = z ? C54002QlP.A00(c54002QlP, size - 1, -1, true, true, false) : C54002QlP.A00(c54002QlP, 0, size, true, true, false);
        }
        return iArr;
    }

    public int[] A1u(int[] iArr) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        if (iArr == null) {
            iArr = new int[this.A06];
        } else {
            int length = iArr.length;
            int i2 = this.A06;
            if (length < i2) {
                throw AbstractC50864Ofz.A0p("Provided int[]'s size must be more than or equal to span count. Expected:", ", array size:", i2, length);
            }
        }
        for (int i3 = 0; i3 < this.A06; i3++) {
            C54002QlP c54002QlP = this.A0G[i3];
            boolean z4 = c54002QlP.A05.A0D;
            int size = c54002QlP.A03.size();
            if (z4) {
                i = size - 1;
                size = -1;
                z2 = false;
                z = true;
                z3 = false;
            } else {
                i = 0;
                z = true;
                z2 = false;
                z3 = false;
            }
            iArr[i3] = C54002QlP.A00(c54002QlP, i, size, z2, z, z3);
        }
        return iArr;
    }

    public int[] A1v(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.A06];
        } else {
            int length = iArr.length;
            int i = this.A06;
            if (length < i) {
                throw AbstractC50864Ofz.A0p("Provided int[]'s size must be more than or equal to span count. Expected:", ", array size:", i, length);
            }
        }
        for (int i2 = 0; i2 < this.A06; i2++) {
            C54002QlP c54002QlP = this.A0G[i2];
            boolean z = c54002QlP.A05.A0D;
            int size = c54002QlP.A03.size();
            iArr[i2] = z ? C54002QlP.A00(c54002QlP, 0, size, true, true, false) : C54002QlP.A00(c54002QlP, size - 1, -1, true, true, false);
        }
        return iArr;
    }

    public int[] A1w(int[] iArr) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        if (iArr == null) {
            iArr = new int[this.A06];
        } else {
            int length = iArr.length;
            int i2 = this.A06;
            if (length < i2) {
                throw AbstractC50864Ofz.A0p("Provided int[]'s size must be more than or equal to span count. Expected:", ", array size:", i2, length);
            }
        }
        for (int i3 = 0; i3 < this.A06; i3++) {
            C54002QlP c54002QlP = this.A0G[i3];
            boolean z4 = c54002QlP.A05.A0D;
            int size = c54002QlP.A03.size();
            if (z4) {
                i = 0;
                z2 = true;
                z = false;
                z3 = false;
            } else {
                i = size - 1;
                size = -1;
                z = false;
                z2 = true;
                z3 = false;
            }
            iArr[i3] = C54002QlP.A00(c54002QlP, i, size, z, z2, z3);
        }
        return iArr;
    }

    @Override // p000X.InterfaceC90654Kx
    public PointF AHO(int i) {
        int i2 = -1;
        if (A0V() != 0 ? AbstractC22357AkI.A1W(i, A05()) == this.A0E : this.A0E) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (this.A02 == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1w9.A00, i, i2);
        int i3 = typedArrayObtainStyledAttributes.getInt(0, 1);
        int i4 = typedArrayObtainStyledAttributes.getInt(10, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        if (i3 != 0 && i3 != 1) {
            throw AnonymousClass001.A0L("invalid orientation.");
        }
        A1j(null);
        if (i3 != this.A02) {
            this.A02 = i3;
            AbstractC44221ww abstractC44221ww = this.A07;
            this.A07 = this.A08;
            this.A08 = abstractC44221ww;
            A0i();
        }
        A1q(i4);
        A1r(z);
        this.A0L = new QOY();
        this.A07 = AbstractC44221ww.A00(this, this.A02);
        this.A08 = AbstractC44221ww.A00(this, 1 - this.A02);
    }
}
