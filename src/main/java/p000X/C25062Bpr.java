package p000X;

import android.net.Uri;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.Bpr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25062Bpr extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("VinylMusicStickerComponent");
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public Handler A04;
    public C113955Wf A05;
    public C9YG A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C139886ge c139886ge;
        Photo photo;
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, AbstractC22355AkG.A0o());
        C2JI.A00(c479229a, new C188018sx(37, c45441zCA01, this), new Object[]{this.A06});
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, AbstractC22352AkD.A04(this.A00)), this.A03, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA01 = C61692qy.A01(c29xA0J, C0RG.A0Y, c2gd, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2R(C01914.vinyl_music_sticker_vinyl_music_sticker_master);
        c49312FhA05.A0p(this.A00);
        c49312FhA05.A0a(this.A03);
        c49312FhA05.A25(c2gd);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        c49312FhA05.A1v(anonymousClass277, this.A01);
        c49312FhA05.A1W(c45441zCA01);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        InterfaceC22064Af0 interfaceC22064Af0 = this.A05.A06;
        if (!(interfaceC22064Af0 instanceof C139886ge) || (c139886ge = (C139886ge) interfaceC22064Af0) == null || (photo = c139886ge.A00) == null || (str = photo.A0G) == null) {
            str = "";
        }
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A27(AbstractC165597oP.A00(729));
        float f = this.A02;
        c53eA06.A0p(f);
        c53eA06.A0a(f);
        c53eA06.A1v(anonymousClass277, this.A01 + ((this.A00 - f) / 2.0f));
        c53eA06.A13((this.A03 - f) / 2.0f);
        c53eA06.A1W(c45441zCA01);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0P(), C53V.A05);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2S(C5LL.A01(uriA04, null));
        c53eA06.A2T(A07);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA01);
    }
}
