package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class GCv {
    public final View.OnClickListener A00;
    public final CharSequence A01;
    public final CharSequence A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public GCv(View.OnClickListener onClickListener, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, boolean z3) {
        this.A00 = onClickListener;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A01 = charSequence;
        ECF.A1Y(charSequence2);
        this.A02 = charSequence2;
        if (charSequence2 == null || charSequence2.length() == 0) {
            throw C18N.A0k();
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCv) {
                GCv gCv = (GCv) obj;
                if (!C24750yX.areEqual(this.A00, gCv.A00) || this.A03 != gCv.A03 || this.A04 != gCv.A04 || this.A05 != gCv.A05 || !C24750yX.areEqual(this.A01, gCv.A01) || !C24750yX.areEqual(this.A02, gCv.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A03), this.A04), this.A05)));
    }
}
