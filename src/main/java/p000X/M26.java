package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public final class M26 extends C49839O0r {
    public String A00;

    @Override // p000X.C49839O0r, p000X.InterfaceC50487OUz
    public boolean BcH(String str) {
        if (!C18O.A1V(str, super.A00)) {
            return false;
        }
        return this.A00.equalsIgnoreCase(Uri.parse(str).getQueryParameter("v"));
    }
}
