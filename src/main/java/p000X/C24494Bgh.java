package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Bgh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24494Bgh extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C29X A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA01 = ((C45801zo) C272118f.A01(67699)).A01(C01892.sticker_m4_hot_like_large, this.A00);
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A04;
        C29Y c29y = C29X.A02;
        return new C25182Brn(drawableA01, null, AbstractC22362AkN.A0d(AbstractC22362AkN.A0g(C61682qx.A00(null, C0RG.A0I, 0, AbstractC22357AkI.A05()), C0RG.A06, z), new C479229a(c479229a.A06), 2132022042, 0).A00(this.A02), migColorScheme, 34, 50, 12, z);
    }
}
