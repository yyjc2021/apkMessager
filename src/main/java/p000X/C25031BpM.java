package p000X;

import android.net.Uri;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;

/* renamed from: X.BpM */
/* loaded from: classes6.dex */
public final class C25031BpM extends C1H4 {
    public final Uri A00;
    public final C89744Gn A01;
    public final C29X A02;
    public final ComposerEvent A03;
    public final ComposerEvent A04;
    public final boolean A05;

    public C25031BpM(Uri uri, C89744Gn c89744Gn, C29X c29x, ComposerEvent composerEvent, ComposerEvent composerEvent2, boolean z) {
        this.A00 = uri;
        this.A03 = composerEvent;
        this.A04 = composerEvent2;
        this.A05 = z;
        this.A01 = c89744Gn;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53F c53fA0G;
        C24750yX.A0G(c479229a, 0);
        if (this.A05) {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = true;
            c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        } else {
            c53fA0G = null;
        }
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22358AkJ.A07();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61692qy.A01(AbstractC22362AkN.A0d(AbstractC22360AkL.A0W(C61692qy.A01(AbstractC22361AkM.A0K(C61682qx.A00(null, num, 0, jA07), 0), num, AbstractC480029j.A07(c479229a, C01903.attachments_emoji_selector), 2), new C22393Akt(17, c479229a, this), 2), c479229a, 2132031905, 0), C0RG.A08, "messaging_suggested_sticker_emoji_gif_selector_icon", 2).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        c53eA0L.A2P(this.A00);
        c53eA0L.A2R(c53fA0G);
        c53eA0L.A1s(AnonymousClass277.ALL, 4.0f);
        c53eA0L.A1d(C22393Akt.A00(c2h4A0V, this, 18));
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        return AbstractC22352AkD.A0V(C2H5.A0Y(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
