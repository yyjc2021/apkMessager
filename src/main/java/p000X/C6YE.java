package p000X;

import android.view.View;

/* renamed from: X.6YE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YE implements InterfaceC165447ny, InterfaceC161587hM {
    public final View.OnClickListener A00;
    public final C29V A01;
    public final CharSequence A02;
    public final CharSequence A03;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6YE(View.OnClickListener onClickListener, C29V c29v, CharSequence charSequence, CharSequence charSequence2) {
        this.A00 = onClickListener;
        this.A02 = charSequence;
        C2N6.A07(charSequence2, "statusText");
        this.A03 = charSequence2;
        this.A01 = c29v;
        CharSequence charSequence3 = this.A02;
        if (charSequence3 == null || charSequence3.length() == 0) {
            if (this.A00 == null) {
                return;
            }
            if (charSequence3 != null) {
                if (charSequence3.length() != 0 && this.A00 != null) {
                    return;
                }
            }
        }
        throw C18N.A0k();
    }

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6YE) {
                C6YE c6ye = (C6YE) obj;
                if (!C24750yX.areEqual(this.A00, c6ye.A00) || !C24750yX.areEqual(this.A02, c6ye.A02) || !C24750yX.areEqual(this.A03, c6ye.A03) || this.A01 != c6ye.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00)) * 31);
        C29V c29v = this.A01;
        return (iA04 * 31) + (c29v == null ? -1 : c29v.ordinal());
    }
}
