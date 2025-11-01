package p000X;

import android.view.View;

/* renamed from: X.GCl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34207GCl {
    public final View.OnClickListener A00;
    public final CharSequence A01;
    public final CharSequence A02;
    public final boolean A03;

    public C34207GCl(View.OnClickListener onClickListener, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.A01 = charSequence;
        this.A00 = onClickListener;
        this.A02 = charSequence2;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34207GCl) {
                C34207GCl c34207GCl = (C34207GCl) obj;
                if (!C24750yX.areEqual(this.A01, c34207GCl.A01) || !C24750yX.areEqual(this.A00, c34207GCl.A00) || !C24750yX.areEqual(this.A02, c34207GCl.A02) || this.A03 != c34207GCl.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))), this.A03);
    }
}
