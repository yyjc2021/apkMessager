package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class BT7 extends C0JW {
    public final View.OnClickListener A00;
    public final View.OnClickListener A01;
    public final CharSequence A02;
    public final CharSequence A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT7(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this(onClickListener, onClickListener2, charSequence, charSequence2, true, z);
        C24750yX.A0G(charSequence, 1);
    }

    public static BT7 A00(View.OnClickListener onClickListener, CharSequence charSequence, CharSequence charSequence2, Object obj, int i) {
        return new BT7(onClickListener, new DFG(obj, i), charSequence, charSequence2);
    }

    public static BT7 A01(View.OnClickListener onClickListener, CharSequence charSequence, CharSequence charSequence2, Object obj, int i) {
        return new BT7(onClickListener, new DFH(obj, i), charSequence, charSequence2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BT7) {
                BT7 bt7 = (BT7) obj;
                if (!C24750yX.areEqual(this.A02, bt7.A02) || !C24750yX.areEqual(this.A00, bt7.A00) || this.A05 != bt7.A05 || !C24750yX.areEqual(this.A03, bt7.A03) || !C24750yX.areEqual(this.A01, bt7.A01) || this.A04 != bt7.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01((C18N.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31, this.A05) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A04);
    }

    public BT7(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.A02 = charSequence;
        this.A00 = onClickListener;
        this.A05 = z;
        this.A03 = charSequence2;
        this.A01 = onClickListener2;
        this.A04 = z2;
        if (onClickListener2 != null) {
            if (charSequence2 != null && !charSequence2.equals("")) {
            } else {
                throw AnonymousClass001.A0P("Secondary button requires a title");
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT7(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, CharSequence charSequence, CharSequence charSequence2) {
        this(onClickListener, onClickListener2, charSequence, charSequence2, true, true);
        C24750yX.A0G(charSequence, 1);
    }
}
