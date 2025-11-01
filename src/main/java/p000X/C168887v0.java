package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.7v0 */
/* loaded from: classes5.dex */
public final class C168887v0 extends C1H4 {
    public final int A00;
    public final int A01;
    public final C89744Gn A02;
    public final C29X A03;
    public final FbUserSession A04;

    public C168887v0(FbUserSession fbUserSession, C89744Gn c89744Gn, C29X c29x, int i, int i2) {
        this.A04 = fbUserSession;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = c89744Gn;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A16(C01903.attachments_emoji_selector);
        c2ggA05.A1a(new C49332Fj(new C186668qQ(41, c479229a, this)));
        c2ggA05.A2P(this.A01);
        c2ggA05.A17(2132031905);
        c2ggA05.A2S(this.A00);
        c2ggA05.A2A("messaging_sticker_emoji_gif_selector_icon");
        AbstractC49322Fi.A00(c2ggA05, this.A03);
        c2ggA05.A0D();
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return new C2YA(c2gf, null, c03rArr);
    }
}
