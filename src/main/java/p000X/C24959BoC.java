package p000X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24959BoC extends C1H4 {
    public final EnumC34131dQ A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final String A03;

    public C24959BoC(EnumC34131dQ enumC34131dQ, C29X c29x, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 2);
        this.A00 = enumC34131dQ;
        this.A02 = migColorScheme;
        this.A01 = c29x;
        this.A03 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        AbstractC49322Fi.A00(c49312FhA05, this.A01);
        AbstractC22353AkE.A1D(this.A00, c45761zkA0K, c49312FhA05, this.A02.B7P());
        AbstractC22356AkH.A1E(c49312FhA05);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_CROP);
        c49312FhA05.A0G();
        c49312FhA05.A2L(this.A03);
        AbstractC165607oQ.A1M(c49312FhA05);
        return c49312FhA05.A2N();
    }
}
