package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import java.util.EnumSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmG */
/* loaded from: classes6.dex */
public final class C24839BmG extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C89744Gn A05;
    public C89744Gn A06;
    public C29X A07;
    public ImmutableList A08;
    public Integer A09;
    public String A0A;
    public EnumSet A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0C, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043)), C0RG.A00, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator<E> it = this.A08.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EmojiSet emojiSet = (EmojiSet) next;
            boolean zA1P = AnonymousClass001.A1P(i, this.A03);
            String string = emojiSet.toString();
            FbUserSession fbUserSession = this.A04;
            String strA08 = AbstractC480029j.A08(c2h4A0V, emojiSet.A00);
            int i3 = emojiSet.A01;
            int i4 = this.A01;
            int i5 = this.A02;
            Integer num = this.A09;
            boolean zContains = this.A0B.contains(emojiSet.A03.A00);
            boolean z = this.A0C;
            C22563Ani c22563Ani = new C22563Ani(i, 22, this, c2h4A0V);
            Integer num2 = C0RG.A1G;
            if (zA1P) {
                c22563Ani = null;
            }
            C29X c29xA0T = AbstractC165637oT.A0T(null, num2, c22563Ani);
            C24750yX.A0G(fbUserSession, 1);
            C24798Blb c24798Blb = new C24798Blb();
            c24798Blb.A03 = fbUserSession;
            c24798Blb.A00 = i3;
            c24798Blb.A07 = zA1P;
            c24798Blb.A08 = zContains;
            c24798Blb.A09 = z;
            c24798Blb.A01 = i4;
            c24798Blb.A02 = i5;
            c24798Blb.A06 = strA08;
            c24798Blb.A05 = num;
            c24798Blb.A04 = c29xA0T;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC138016dJ.A01(c24798Blb, string);
            c2h4A0V.A00(c24798Blb);
            i = i2;
        }
        FbUserSession fbUserSession2 = this.A04;
        String strA082 = this.A0A;
        if (strA082 == null) {
            strA082 = AbstractC480029j.A08(c2h4A0V, 2132019059);
        }
        int i6 = this.A01;
        int i7 = this.A02;
        Integer num3 = this.A09;
        boolean z2 = this.A0C;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, C0RG.A1G, new C22393Akt(3, c2h4A0V, this), 2), C0RG.A04, new C22393Akt(4, c2h4A0V, this), 2);
        AbstractC165617oR.A1U(fbUserSession2, 1, strA082);
        C24798Blb c24798Blb2 = new C24798Blb();
        c24798Blb2.A03 = fbUserSession2;
        c24798Blb2.A00 = C01892.fb_ic_backspace_filled_24;
        c24798Blb2.A07 = zA1b;
        c24798Blb2.A08 = true;
        c24798Blb2.A09 = z2;
        c24798Blb2.A01 = i6;
        c24798Blb2.A02 = i7;
        c24798Blb2.A06 = strA082;
        c24798Blb2.A05 = num3;
        c24798Blb2.A04 = c29xA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC138016dJ.A01(c24798Blb2, "backspace");
        AnonymousClass271 anonymousClass271A0b = AbstractC22354AkF.A0b(c24798Blb2, c41681s6, c2h4A0V, c29xA00);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29X c29x = this.A07;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C51542Pz c51542PzA05 = C51532Py.A05(c2h4A0V2.A00);
        c51542PzA05.A2R(zA1b ? 1 : 0);
        c51542PzA05.A2Q(this.A00);
        c51542PzA05.A2P(2.0f);
        c51542PzA05.A0q(100.0f);
        c51542PzA05.A22(z2 ? AnonymousClass277.TOP : AnonymousClass277.BOTTOM, zA1b ? 1 : 0);
        c51542PzA05.A0R();
        c2h4A0V2.A00(c51542PzA05.A2N());
        return AbstractC22352AkD.A0V(AbstractC165607oQ.A0a(anonymousClass271A0b, c41681s6, c2h4A0V2, c29x), null, c03rArrA1R);
    }
}
