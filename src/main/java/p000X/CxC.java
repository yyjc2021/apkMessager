package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CxC {
    public S2B A00;
    public CharSequence A02;
    public String A04;
    public CharSequence A03 = "";
    public MigColorScheme A01 = LightColorScheme.A00();
    public boolean A05 = true;

    public final C109525Bv A00() {
        boolean z;
        C109525Bv c109525Bv;
        boolean z2 = this.A05;
        CharSequence charSequence = this.A03;
        MigColorScheme migColorScheme = this.A01;
        String str = this.A04;
        S2B s2b = this.A00;
        if (z2) {
            z = true;
            c109525Bv = new C109525Bv();
            c109525Bv.A03 = charSequence;
            c109525Bv.A06 = true;
        } else {
            z = true;
            c109525Bv = new C109525Bv();
            c109525Bv.A03 = charSequence;
            c109525Bv.A06 = false;
        }
        c109525Bv.A05 = z;
        c109525Bv.A01 = migColorScheme;
        c109525Bv.A04 = str;
        if (s2b == null) {
            s2b = S2B.A01;
        }
        c109525Bv.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c109525Bv.A02 = this.A02;
        return c109525Bv;
    }
}
