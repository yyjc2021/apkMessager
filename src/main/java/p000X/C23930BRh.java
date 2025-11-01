package p000X;

import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.BRh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23930BRh extends C0JW {

    /* renamed from: $t */
    public final int f1063$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;

    @NeverInline
    public C23930BRh(int i, int i2, int i3, int i4) {
        this.f1063$t = 0;
        this.A03 = i;
        this.A01 = i2;
        this.A04 = i3;
        this.A00 = i4;
        this.A02 = i + i2;
        this.A05 = i3 + i4;
    }

    public boolean equals(Object obj) {
        if (this.f1063$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23930BRh)) {
            return false;
        }
        C23930BRh c23930BRh = (C23930BRh) obj;
        return c23930BRh.f1063$t == 0 && this.A03 == c23930BRh.A03 && this.A01 == c23930BRh.A01 && this.A04 == c23930BRh.A04 && this.A00 == c23930BRh.A00;
    }

    public int hashCode() {
        return this.f1063$t != 0 ? super.hashCode() : (((((this.A03 * 31) + this.A01) * 31) + this.A04) * 31) + this.A00;
    }

    public C23930BRh() {
        this.f1063$t = 1;
        this.A01 = C01932._name_removed__res_0x7f1e035e;
        this.A04 = C01942._name_removed__res_0x7f1f04d5;
        this.A05 = R.id._name_removed__res_0x7f0b1707;
        this.A00 = R.id._name_removed__res_0x7f0b068e;
        this.A02 = R.id._name_removed__res_0x7f0b1205;
        this.A03 = R.id._name_removed__res_0x7f0b13ee;
    }
}
