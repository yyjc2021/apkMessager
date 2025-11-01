package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Bll, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24808Bll extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public E7X A02;
    public E9O A03;
    public ReactionsSet A04;
    public MigColorScheme A05;
    public Emoji A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29687Dwg.A01(this, 7));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29297DqM.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29296DqL.A00);
        C271918d c271918dA00 = C271918d.A00(115226);
        boolean z = this.A0A;
        C27230Cqz c27230Cqz = (C27230Cqz) c2jgA003.A00();
        if (z) {
            c27230Cqz.A00 = new C27125CpH(c2jgA00, this);
        } else {
            c27230Cqz.A00 = null;
        }
        C57162hE c57162hE = (C57162hE) c2jgA002.A00();
        C184108lM c184108lM = (C184108lM) c271918dA00.get();
        FbUserSession fbUserSession = this.A00;
        Emoji emoji = this.A06;
        Drawable drawableA00 = c184108lM.A00(fbUserSession, emoji.A00());
        MigColorScheme migColorScheme = this.A05;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A0I, 0, AbstractC22352AkD.A04(this.A07 != null ? r0.intValue() : 5.0f)), C0RG.A06, c2jgA00.A00(), 2);
        String strA00 = emoji.A00();
        if (strA00 != null) {
            c29xA01 = AbstractC165637oT.A0U(c29xA01, strA00, 0);
        }
        C25182Brn c25182Brn = new C25182Brn(drawableA00, null, C61692qy.A01(c29xA01, C0RG.A03, C29979E3u.A00(c2jgA003, c2jgA002, this, c479229a, 25), 2).A00(this.A01), migColorScheme, 40, 50, 12, zA1Y);
        if (c57162hE != null) {
            AbstractC138016dJ.A00(c25182Brn, c57162hE);
        }
        return c25182Brn;
    }
}
