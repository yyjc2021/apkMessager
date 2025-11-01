package p000X;

import android.text.TextUtils;

/* renamed from: X.QPp */
/* loaded from: classes10.dex */
public final class C53583QPp {
    public final int A00;
    public final int A01;
    public final C132756Mc A02;
    public final C132756Mc A03;
    public final String A04;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53583QPp(C132756Mc c132756Mc, C132756Mc c132756Mc2, String str, int i, int i2) {
        boolean z;
        if (i != 0) {
            z = i2 == 0;
        }
        AbstractC116205dI.A05(z);
        if (TextUtils.isEmpty(str)) {
            throw AbstractC50863Ofy.A0f();
        }
        this.A04 = str;
        AbstractC116205dI.A01(c132756Mc);
        this.A03 = c132756Mc;
        AbstractC116205dI.A01(c132756Mc2);
        this.A02 = c132756Mc2;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53583QPp c53583QPp = (C53583QPp) obj;
                if (this.A01 != c53583QPp.A01 || this.A00 != c53583QPp.A00 || !this.A04.equals(c53583QPp.A04) || !this.A03.equals(c53583QPp.A03) || !this.A02.equals(c53583QPp.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A04, (((527 + this.A01) * 31) + this.A00) * 31)));
    }
}
