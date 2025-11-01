package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.AnY */
/* loaded from: classes6.dex */
public final class C22553AnY extends C1H4 {
    public final int A00;
    public final long A01;
    public final Drawable A02;
    public final C89744Gn A03;
    public final C29X A04;
    public final Emoji A05;
    public final Integer A06;
    public final boolean A07;

    public C22553AnY(Drawable drawable, C89744Gn c89744Gn, C29X c29x, Emoji emoji, Integer num, int i, boolean z) {
        C24750yX.A0G(num, 4);
        this.A00 = i;
        this.A05 = emoji;
        this.A02 = drawable;
        this.A06 = num;
        this.A07 = z;
        this.A01 = 1000L;
        this.A03 = c89744Gn;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187248rS(this, 3));
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        AbstractC165607oQ.A1M(c2ggA05);
        AbstractC165617oR.A1L(c2ggA05, new C22394Aku(20, c2jgA00, this, c479229a));
        Emoji emoji = this.A05;
        int i = this.A00;
        if (emoji != null) {
            String strA00 = emoji.A00();
            C57152hC c57152hC = InterfaceC77103i2.A00;
            if (!C24750yX.areEqual(strA00, C57152hC.A01) && !C24750yX.areEqual(strA00, C57152hC.A00)) {
                i = 0;
            }
        }
        c2ggA05.A2P(i);
        c2ggA05.A2L(emoji == null ? AbstractC480029j.A08(c479229a, 2132023594) : AbstractC480029j.A09(c479229a, emoji.A00(), 2132023593));
        c2ggA05.A1h(C22393Akt.A00(c479229a, this, 14));
        c2ggA05.A2T(this.A02);
        AbstractC49322Fi.A00(c2ggA05, this.A04);
        return AbstractC22352AkD.A0V(AbstractC165617oR.A0C(c2ggA05), null, c03rArrA1R);
    }
}
