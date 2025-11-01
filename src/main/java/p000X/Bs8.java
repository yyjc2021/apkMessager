package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Bs8 extends C1H4 {
    public int A00;
    public ColorStateList A01;
    public ColorStateList A02;
    public AbstractC89334Eq A03;
    public FbUserSession A04;
    public InterfaceC22548AnS A05;
    public C70D A06;
    public C4H5 A07;
    public InterfaceC30135E9v A08;
    public C146636st A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final C2IK A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0));
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132020796);
        long jA05 = AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190031);
        int iA03 = interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f1800dd);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(interfaceC881248q.AgU(), strA08, 0, iA03);
        AbstractC165627oS.A1M(c2imA0Y, interfaceC881248q.BAl(), 0, jA05);
        AbstractC165647oU.A0s(typeface, c2imA0Y, interfaceC881248q, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A32(null);
        c2imA0Y.A2Y(AbstractC22356AkH.A02(interfaceC881248q, jA04));
        c2imA0Y.A2S();
        AbstractC165637oT.A1I(c2imA0Y, false);
        return AbstractC165627oS.A0Z(c29xA0d, c2imA0Y);
    }

    public static final void A06(AbstractC882949k abstractC882949k, C2JG c2jg, int[] iArr) {
        int iA1r;
        if (!(abstractC882949k instanceof LinearLayoutManager) || (iA1r = ((LinearLayoutManager) abstractC882949k).A1r()) == -1) {
            return;
        }
        int iBinarySearch = Arrays.binarySearch(iArr, 0, iArr.length, iA1r);
        if (iBinarySearch < 0 && ((-iBinarySearch) - 1) - 1 < 0) {
            iBinarySearch = 0;
        }
        if (iBinarySearch != AbstractC165627oS.A08(c2jg)) {
            AbstractC22353AkE.A1N(c2jg, iBinarySearch);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6;
        C120995n2 c120995n2;
        C2IK c2ikA0Z;
        Object objValueOf;
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29583Dv0.A00);
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187438rn(4, c479229a, this), new Object[0]);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29675DwU.A00(this, 41));
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C29675DwU.A00(this, 42), new Object[0]));
        Object objA00 = C2J4.A00(c479229a, new C187438rn(5, c2jgA002, this), new Object[]{c2jgA002.A00()});
        boolean z = this.A0A;
        C2JI.A00(c479229a, new C22427AlR(1, c120855moA00, this, c2jgA00, objA00, zA1U), AbstractC93744aC.A1a(z));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43788KlA(2, c2jgA00, c120855moA00, c2jgA002, this, c479229a, zA1U));
        Object objA002 = c2jgA002.A00();
        List list = (List) C2J4.A00(c479229a, new C187348rc(7, c479229a, objA002, this), new Object[]{objA002});
        C08R c08rA04 = AbstractC76923hg.A04(c479229a, new E54(this, 7));
        C29Y c29y = C29X.A02;
        InterfaceC22548AnS interfaceC22548AnS = this.A05;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0u);
        Integer num = C0RG.A00;
        AnonymousClass271 anonymousClass271A0c = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22358AkJ.A0n(num, iCsH));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C146636st c146636st = this.A09;
        if (c146636st != null && this.A0D) {
            FbUserSession fbUserSession = this.A04;
            InterfaceC30135E9v interfaceC30135E9v = this.A08;
            C28u c28u = C28u.CENTER;
            Integer num3 = C0RG.A0C;
            C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(AbstractC165637oT.A0N(AbstractC22362AkN.A0a(null, AbstractC22355AkG.A0e(num3, 1), num, 0), AbstractC165607oQ.A0s(num3, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190057)), num, c28u, 1), 0, C8t6.A02(num)), AbstractC22353AkE.A0l(0, C8t6.A02(C0RG.A0Y)), 0, C8t6.A02(num3));
            C41681s6 c41681s63 = c2h4A0V.A00;
            anonymousClass271A0c = AbstractC165607oQ.A0c(new C25116Bqj(this.A01, this.A02, interfaceC22548AnS, interfaceC30135E9v, null, null, new E49(19, c2jgA002, c146636st, this, fbUserSession), 0, 1448, z), c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA0K);
        }
        c2h4A0V.A00(anonymousClass271A0c);
        if (zA1U) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = 0;
            for (Object obj : (Iterable) c2jgA002.A00()) {
                int i2 = i + 1;
                if (i >= 0) {
                    EmojiSet emojiSet = (EmojiSet) obj;
                    C24750yX.A0F(emojiSet);
                    C24750yX.A0G(emojiSet, 1);
                    CGH cgh = new CGH();
                    cgh.A00 = emojiSet;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(cgh);
                    List list2 = emojiSet.A03.A01;
                    if (list2.isEmpty()) {
                        arrayListA0t.add(CGJ.A00);
                    } else {
                        int i3 = 0;
                        for (Object obj2 : list2) {
                            int i4 = i3 + 1;
                            if (i3 >= 0) {
                                Emoji emoji = (Emoji) obj2;
                                C24750yX.A0G(emoji, 1);
                                CGI cgi = new CGI();
                                cgi.A02 = emoji;
                                cgi.A01 = i;
                                cgi.A00 = i3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(cgi);
                                i3 = i4;
                            }
                        }
                    }
                    i = i2;
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            List listA07 = C24750yX.A07(new C23209Az1(1, c2jgA00, objA00, c120855moA00, this));
            C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            c41681s6 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s6);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                CQ2 cq2 = (CQ2) it.next();
                if (cq2 instanceof CGH) {
                    EmojiSet emojiSet2 = ((CGH) cq2).A00;
                    C41681s6 c41681s64 = c120895ms.A00;
                    CharSequence text = AbstractC165607oQ.A09(c41681s64).getText(emojiSet2.A02);
                    long jA05 = AbstractC480029j.A05(c120895ms, C01882._name_removed__res_0x7f190017);
                    int iCsH2 = this.A05.CsH(C0RG.A0e);
                    C29X c29xA0P = AbstractC22362AkN.A0P(null, C8t6.A00(num), 0);
                    Typeface typeface = Typeface.DEFAULT;
                    C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, text, 0, iCsH2);
                    AbstractC165637oT.A1D(c120895ms, c2imA0Y, 1, jA05);
                    AbstractC165647oU.A0r(typeface, c120895ms, c2imA0Y, jA04);
                    AbstractC165637oT.A1G(c2imA0Y, null, false);
                    c2imA0Y.A2T();
                    c2imA0Y.A33(null);
                    AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c120895ms, c2imA0Y, jA04), true, false);
                    c2ikA0Z = AbstractC165627oS.A0Z(c29xA0P, c2imA0Y);
                    objValueOf = Integer.valueOf(emojiSet2.A02);
                } else if (cq2 instanceof CGI) {
                    CGI cgi2 = (CGI) cq2;
                    Emoji emoji2 = cgi2.A02;
                    C120895ms.A05(c120895ms, emoji2.A00(), new C22393Akt(2, cq2, this), AnonymousClass001.A1a(emoji2, cgi2.A01), false);
                } else {
                    if (!C24750yX.areEqual(cq2, CGJ.A00)) {
                        throw C18N.A16();
                    }
                    c2ikA0Z = A05(c120895ms);
                    objValueOf = "empty_results";
                }
                C120895ms.A02(c2ikA0Z, c120895ms, objValueOf);
            }
            c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA002, null, AnonymousClass657.A00(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), iA00, z2), c120895ms.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, listA07, null, null, null, c08rA04, true, true, true, true, true, false, false);
        } else {
            C23204Ayw c23204Ayw = new C23204Ayw(0, c2jgA00, c120855moA00, this);
            C29X c29xA003 = C61672qw.A00(null, num2, 1.0f, 1);
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            c41681s6 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass0502 = c41681s6.A03.A01;
            C77983jn c77983jn2 = anonymousClass0502.A02;
            boolean z3 = anonymousClass0502.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
            AnonymousClass655.A02(anonymousClass655A0Y, (Iterable) c2jgA002.A00(), C29941E2i.A00, new E42(iA00, 5, this));
            c120995n2 = new C120995n2(c4fk2, null, null, c23204Ayw, null, c29xA003, null, AnonymousClass657.A05(c41681s6, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), z3), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c08rA04, true, true, true, true, true, false, false);
        }
        c2h4A0V.A00(c120995n2);
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        InterfaceC22548AnS interfaceC22548AnS2 = this.A05;
        Integer num4 = C0RG.A0C;
        float fA00 = C8t6.A00(num4);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC480329m.A00(c2h4A0V);
        c2ggA05.A2T(C86N.A00(EnumC78663l7.A08, num4, num));
        InterfaceC22548AnS.A01(c2ggA05, interfaceC22548AnS2, C0RG.A0Q);
        AbstractC165607oQ.A1M(c2ggA05);
        AbstractC165617oR.A1L(c2ggA05, new C22611AoV(this, 45));
        AbstractC22362AkN.A1M(c2ggA05, c2h4A0V);
        c2ggA05.A10(C8t6.A00(C0RG.A0Y));
        c2ggA05.A17(2132019059);
        C2GF c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        Float fValueOf = Float.valueOf(24.0f);
        C24750yX.A0G(list, 1);
        C24750yX.A0G(function1A01, 4);
        C25092BqL c25092BqL = new C25092BqL();
        c25092BqL.A06 = list;
        c25092BqL.A02 = iA08;
        c25092BqL.A04 = interfaceC22548AnS2;
        c25092BqL.A07 = function1A01;
        c25092BqL.A08 = false;
        c25092BqL.A03 = c2gfA0E;
        c25092BqL.A01 = 30.0f;
        c25092BqL.A00 = fA00;
        c25092BqL.A05 = fValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25092BqL);
        return C2H5.A0G(c41681s62, c2h4A0V, c29xA00);
    }
}
