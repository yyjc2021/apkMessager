package p000X;

import android.net.Uri;
import com.facebook.orca.R$drawable.C01914;

/* renamed from: X.Bhi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24557Bhi extends C1H4 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, zA1b ? 1 : 0, AbstractC22352AkD.A04(this.A00)), this.A03, zA1b ? 1 : 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA0S = AbstractC165637oT.A0S(c29xA0J, C0RG.A0Y, c2gd);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        c49312FhA05.A2R(C01914.vinyl_music_sticker_vinyl_music_sticker_master);
        c49312FhA05.A0p(this.A00);
        c49312FhA05.A0a(this.A03);
        c49312FhA05.A25(c2gd);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        c49312FhA05.A1v(anonymousClass277, this.A01);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C53E c53eA06 = C53C.A06(c41681s62);
        float f = this.A02;
        c53eA06.A0p(f);
        c53eA06.A0a(f);
        c53eA06.A1v(anonymousClass277, this.A01 + ((this.A00 - f) / 2.0f));
        c53eA06.A13((this.A03 - f) / 2.0f);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0P(), C53V.A05);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A04);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2S(C5LL.A01(uriA04, null));
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0S);
    }
}
