package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Blc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24799Blc extends C1H4 {
    public Drawable A00;
    public Drawable A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public Emoji A04;
    public InterfaceC30105E8r A05;
    public InterfaceC22041Aed A06;
    public InterfaceC30138E9y A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C187248rS(this, 10), new Object[]{this.A06});
        Emoji emoji = this.A04;
        Drawable drawableAlb = emoji != null ? ((C2IP) ((InterfaceC77103i2) C272118f.A01(66287))).Alb(emoji, AbstractC143086mX.A00) : this.A00;
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        if (drawableAlb == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        int iA01 = AbstractC22356AkH.A01(c41681s6, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19001a));
        boolean z = this.A08;
        Drawable drawable2 = this.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(null, new C22393Akt(15, c479229a, this));
        if (emoji == null || (strA08 = emoji.A00()) == null) {
            strA08 = AbstractC480029j.A08(c479229a, 2132022042);
        }
        return AbstractC22352AkD.A0V(new C25030BpL(drawableAlb, drawable, drawable2, AbstractC165637oT.A0U(c29xA0P, strA08, 0), iA01, z), null, c03rArrA1R);
    }
}
