package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bb4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24145Bb4 extends C1H4 {
    public FbUserSession A00;
    public C5D8 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00 = AbstractC22359AkK.A00(c479229a, new C22371AkX(36, c479229a, this), AbstractC22352AkD.A1b(c479229a));
        Integer numValueOf = Integer.valueOf(iA00);
        C5D8 c5d8 = this.A01;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g((Drawable) C2J4.A00(c479229a, new C22500Ame(iA00, 12, c479229a, this), new Object[]{numValueOf, c5d8}), c479229a.A06, 0);
        c49312FhA0g.A2L(c5d8.A05);
        c49312FhA0g.A1B(0);
        return c49312FhA0g.A2N();
    }
}
