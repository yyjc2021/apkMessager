package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9MB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MB extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C29X A02;
    public InterfaceC77103i2 A03;
    public Emoji A04;
    public Integer A05;
    public Function0 A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c9n5;
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        if (this.A07) {
            C169157vS c169157vS = new C169157vS(c479229a.A06, new C169127vP());
            Emoji emoji = this.A04;
            String strA00 = emoji.A00();
            C9N5 c9n52 = new C9N5(((C2IP) this.A03).Alb(emoji, AbstractC143086mX.A01), C29X.A02, this.A05, strA00);
            C169127vP c169127vP = c169157vS.A01;
            c169127vP.A01 = c9n52.makeShallowCopy();
            c169157vS.A02.set(0);
            AbstractC165617oR.A1L(c169157vS, new C22393Akt(5, c479229a, this));
            c169127vP.A02 = AbstractC165607oQ.A0b(new C22393Akt(6, c479229a, this));
            c169127vP.A03 = true;
            AbstractC49322Fi.A00(c169157vS, this.A02);
            c9n5 = c169157vS.A2N();
        } else {
            Emoji emoji2 = this.A04;
            String strA002 = emoji2.A00();
            Drawable drawableAlb = ((C2IP) this.A03).Alb(emoji2, AbstractC143086mX.A01);
            Integer num = this.A05;
            C29Y c29y = C29X.A02;
            c9n5 = new C9N5(drawableAlb, C61692qy.A01(AbstractC165637oT.A0V(C0RG.A1G, new C22393Akt(7, c479229a, this), 2), C0RG.A03, new C22393Akt(8, c479229a, this), 2).A00(this.A02), num, strA002);
        }
        return new C2YA(c9n5, null, c03rArrA1R);
    }
}
