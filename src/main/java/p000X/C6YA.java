package p000X;

import android.view.View;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6YA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YA implements InterfaceC165447ny, InterfaceC161587hM {
    public final int A00;
    public final View.OnClickListener A01;
    public final View.OnClickListener A02;
    public final C1GB A03;
    public final C27334Css A04;
    public final C27334Css A05;
    public final C27334Css A06;
    public final ImmutableList A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final Integer A0B;
    public final boolean A0C;
    public final Class A0D;

    public C6YA(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, C1GB c1gb, C27334Css c27334Css, C27334Css c27334Css2, C27334Css c27334Css3, ImmutableList immutableList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Class cls, Integer num, int i, boolean z) {
        this.A04 = c27334Css;
        this.A01 = onClickListener;
        this.A02 = onClickListener2;
        this.A07 = immutableList;
        this.A08 = charSequence;
        this.A0B = num;
        this.A0D = cls;
        this.A05 = c27334Css2;
        this.A03 = c1gb;
        this.A06 = c27334Css3;
        this.A0C = z;
        this.A00 = i;
        this.A09 = charSequence2;
        C2N6.A07(charSequence3, "title");
        this.A0A = charSequence3;
    }

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return this.A0D;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6YA) {
                C6YA c6ya = (C6YA) obj;
                if (!C24750yX.areEqual(this.A04, c6ya.A04) || !C24750yX.areEqual(this.A01, c6ya.A01) || !C24750yX.areEqual(this.A02, c6ya.A02) || !C24750yX.areEqual(this.A07, c6ya.A07) || !C24750yX.areEqual(this.A08, c6ya.A08) || !C24750yX.areEqual(this.A0B, c6ya.A0B) || !C24750yX.areEqual(this.A0D, c6ya.A0D) || !C24750yX.areEqual(this.A05, c6ya.A05) || !C24750yX.areEqual(this.A03, c6ya.A03) || !C24750yX.areEqual(this.A06, c6ya.A06) || this.A0C != c6ya.A0C || this.A00 != c6ya.A00 || !C24750yX.areEqual(this.A09, c6ya.A09) || !C24750yX.areEqual(this.A0A, c6ya.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A04(this.A05, C2N6.A04(this.A0D, C2N6.A04(this.A0B, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A04)))))))))), this.A0C) * 31) + this.A00));
    }
}
