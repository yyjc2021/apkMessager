package p000X;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class MYx {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public DialogInterface.OnClickListener A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MYx) {
                MYx mYx = (MYx) obj;
                if (this.A00 != mYx.A00 || this.A01 != mYx.A01 || !C24750yX.areEqual(this.A04, mYx.A04) || this.A02 != mYx.A02 || this.A03 != mYx.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A04(this.A04, (((((((((961 + this.A00) * 31 * 31 * 31) + 1231) * 31 * 31 * 31 * 31 * 31) + 1) * 31 * 31) + this.A01) * 31 * 31 * 31) + 1) * 31 * 31) * 31 * 31) + 1) * 31 * 31) + this.A02) * 31 * 31) + this.A03;
    }
}
