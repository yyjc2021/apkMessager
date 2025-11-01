package p000X;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedList;

/* renamed from: X.HbH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36668HbH {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final int A05;
    public final EnumC131806Ij A06;
    public final int[] A07;
    public final int[] A08;
    public final LinkedList[] A09;
    public final Point A0A;
    public final int[] A0B;

    public C36668HbH(Point point, EnumC131806Ij enumC131806Ij, int i) {
        int i2;
        this.A06 = enumC131806Ij;
        this.A05 = i;
        this.A0A = point;
        boolean z = enumC131806Ij.isHorizontal;
        int i3 = point.y;
        if (z) {
            this.A04 = i3;
            int i4 = point.x;
            this.A01 = AbstractC36435HSq.A07((i * 1.0d) / 2.0d) + i4;
            this.A00 = i3;
            i2 = i4 - (i / 2);
        } else {
            this.A04 = i3 - (i / 2);
            i2 = point.x;
            this.A01 = i2;
            this.A00 = i3 + AbstractC36435HSq.A07((i * 1.0d) / 2.0d);
        }
        this.A03 = i2;
        int size = EnumC131816Ik.A00.size();
        int[] iArr = new int[size];
        this.A08 = iArr;
        int[] iArr2 = new int[size];
        this.A07 = iArr2;
        int[] iArr3 = new int[size];
        this.A0B = iArr3;
        LinkedList[] linkedListArr = new LinkedList[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = 0;
            iArr2[i5] = this.A05;
            iArr3[i5] = Integer.MAX_VALUE;
            linkedListArr[i5] = new LinkedList();
        }
        this.A09 = linkedListArr;
    }

    public final C36668HbH A00(View view) {
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
            throw C0RU.createAndThrow();
        }
        C131796Ii c131796Ii = (C131796Ii) layoutParams;
        int measuredWidth = ((ViewGroup.MarginLayoutParams) c131796Ii).leftMargin + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c131796Ii).rightMargin;
        int measuredHeight = ((ViewGroup.MarginLayoutParams) c131796Ii).topMargin + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c131796Ii).bottomMargin;
        EnumC131806Ij enumC131806Ij = this.A06;
        int i5 = measuredHeight;
        if (enumC131806Ij.isHorizontal) {
            i5 = measuredWidth;
            measuredWidth = measuredHeight;
        }
        int[] iArr = this.A07;
        int iOrdinal = c131796Ii.A04.ordinal();
        if (i5 <= iArr[iOrdinal]) {
            int i6 = c131796Ii.A00;
            int[] iArr2 = this.A0B;
            if (i6 <= iArr2[iOrdinal]) {
                iArr2[iOrdinal] = i6;
                if (measuredWidth > this.A02) {
                    this.A02 = measuredWidth;
                    switch (enumC131806Ij.ordinal()) {
                        case 2:
                        case 6:
                            this.A04 = this.A00 - measuredWidth;
                            break;
                        case 3:
                        case 7:
                            this.A01 = this.A03 + measuredWidth;
                            break;
                        case 4:
                        case 8:
                            this.A03 = this.A01 - measuredWidth;
                            break;
                        case 5:
                        default:
                            this.A00 = this.A04 + measuredWidth;
                            break;
                    }
                }
                int[] iArr3 = this.A08;
                iArr3[iOrdinal] = iArr3[iOrdinal] + i5;
                iArr[iOrdinal] = iArr[iOrdinal] - i5;
                if (iOrdinal == 0) {
                    this.A09[iOrdinal].addLast(view);
                    int iMax = Math.max(iArr3[0], iArr3[1]);
                    c = 2;
                    i3 = this.A05;
                    i4 = i3 - (iMax * 2);
                } else {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        this.A09[iOrdinal].addFirst(view);
                        int i7 = iArr3[2];
                        int i8 = this.A05;
                        iArr[0] = (i7 > 0 ? (i8 - i7) / 2 : i8 - iArr3[1]) - iArr3[0];
                        iArr[2] = (i8 - (Math.max(iArr3[0], iArr3[1]) * 2)) - iArr3[2];
                        return null;
                    }
                    this.A09[iOrdinal].addLast(view);
                    c = 0;
                    int i9 = iArr3[2];
                    i3 = this.A05;
                    i4 = i9 > 0 ? (i3 - i9) / 2 : i3 - iArr3[1];
                }
                iArr[c] = i4 - iArr3[c];
                int i10 = iArr3[2];
                iArr[1] = (i10 > 0 ? (i3 - i10) / 2 : i3 - iArr3[0]) - iArr3[1];
                return null;
            }
        }
        switch (enumC131806Ij.ordinal()) {
            case 2:
            case 6:
                i = this.A0A.x;
                i2 = this.A04;
                break;
            case 3:
            case 7:
                i = this.A01;
                i2 = this.A0A.y;
                break;
            case 4:
            case 8:
                i = this.A03;
                i2 = this.A0A.y;
                break;
            case 5:
            default:
                i = this.A0A.x;
                i2 = this.A00;
                break;
        }
        C36668HbH c36668HbH = new C36668HbH(new Point(i, i2), enumC131806Ij, Math.max(this.A05, i5));
        c36668HbH.A00(view);
        return c36668HbH;
    }
}
