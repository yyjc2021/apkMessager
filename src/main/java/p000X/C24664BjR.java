package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BjR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24664BjR extends C1H4 {
    public int A00;
    public TextUtils.TruncateAt A01;
    public FbUserSession A02;
    public U9Q A03;
    public C29T A04;
    public MigColorScheme A05;
    public CharSequence A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22887AtJ c22887AtJ = new C22887AtJ(AbstractC165617oR.A0I(c479229a), new C22886AtI());
        c22887AtJ.A2P(this.A02);
        c22887AtJ.A2S(this.A05);
        c22887AtJ.A2T(this.A06);
        c22887AtJ.A2R(this.A04);
        c22887AtJ.A2Q(this.A03);
        TextUtils.TruncateAt truncateAt = this.A01;
        C22886AtI c22886AtI = c22887AtJ.A01;
        c22886AtI.A01 = truncateAt;
        c22886AtI.A00 = this.A00;
        return c22887AtJ.A2N();
    }
}
