package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01892;
import java.io.File;
import java.net.URI;

/* renamed from: X.9NM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NM extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("ExternalShareThumbnailComponent");
    public static final C53F A06;
    public int A00;
    public int A01;
    public int A02;
    public Uri A03;
    public FbUserSession A04;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53U.A01(25.0f, 0.0f, 0.0f, 25.0f);
        c53gA0E.A04(C01892.external_share_image_placeholder);
        A06 = new C53F(c53gA0E);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Uri uri = this.A03;
        long length = uri == null ? 0L : new File(new URI(uri.toString())).length();
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2P(uri);
        c53eA06.A1J(length < 100 ? 0 : this.A00);
        c53eA06.A19(this.A01);
        c53eA06.A2G(true);
        c53eA06.A2T(A05);
        c53eA06.A2R(A06);
        c53eA06.A15(this.A02);
        c53eA06.A0D();
        return c53eA06.A00;
    }
}
