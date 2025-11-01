package p000X;

import android.text.TextUtils;

/* renamed from: X.Qxs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54186Qxs implements InterfaceC55783RpX {
    public String A00;

    @Override // p000X.InterfaceC55783RpX
    public /* bridge */ /* synthetic */ Object BAr() {
        return this;
    }

    @Override // p000X.InterfaceC55783RpX
    public boolean BQE(C53700QYb c53700QYb, CharSequence charSequence, int i, int i2) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.A00)) {
            return true;
        }
        c53700QYb.A02 = (c53700QYb.A02 & 3) | 4;
        return false;
    }
}
