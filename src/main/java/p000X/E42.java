package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E42 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1573$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E42(int i, int i2, Object obj) {
        super(2);
        this.f1573$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        List list;
        C1GB c1gbA05;
        switch (this.f1573$t) {
            case 0:
                AbstractC22352AkD.A1P(obj2);
                ((AbstractC56363S3h) this.A01).A04((InterfaceC10960Sg) obj, AbstractC58458THb.A01(this.A00 | 1));
                break;
            case 1:
                AbstractC22352AkD.A1P(obj2);
                SpX.A00((InterfaceC10960Sg) obj, (InterfaceC60216UDy) this.A01, AbstractC58458THb.A01(this.A00 | 1));
                break;
            case 2:
            case 3:
                C22614AoY c22614AoY = (C22614AoY) obj2;
                C24750yX.A0G(c22614AoY, 1);
                AbstractC22359AkK.A0V().A03(Long.parseLong(c22614AoY.A06), "PYMK_MESSENGER_STORY", this.A00, AbstractC22355AkG.A0s(((C25220BsX) this.A01).A04));
                break;
            case 4:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("colorScheme");
            case 5:
                C120955my c120955my = (C120955my) obj;
                EmojiSet emojiSet = (EmojiSet) obj2;
                C24750yX.A0G(c120955my, 0);
                C28u c28u = C28u.FLEX_START;
                C29Y c29y = C29X.A02;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1));
                Bs8 bs8 = (Bs8) this.A01;
                int i = this.A00;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C24750yX.A0F(emojiSet);
                C41681s6 c41681s62 = c2h4A0V.A00;
                CharSequence text = AbstractC165607oQ.A09(c41681s62).getText(emojiSet.A02);
                long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190017);
                int iCsH = bs8.A05.CsH(C0RG.A0e);
                C29X c29xA0P = AbstractC22362AkN.A0P(null, C8t6.A00(C0RG.A00), 0);
                Typeface typeface = Typeface.DEFAULT;
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, text, 0, iCsH);
                AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA05);
                AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
                c2imA0Y.A30(null);
                AbstractC165647oU.A18(c2imA0Y, false);
                AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
                c2imA0Y.A2Z(0.0f);
                AbstractC165637oT.A1I(c2imA0Y, false);
                AbstractC165637oT.A14(null, c2h4A0V, c29xA0P, c2imA0Y);
                if (emojiSet.A03.A01.isEmpty()) {
                    c1gbA05 = Bs8.A05(c2h4A0V);
                } else {
                    FbUserSession fbUserSession = bs8.A04;
                    int i2 = bs8.A00;
                    C4H5 c4h5 = bs8.A07;
                    boolean z = bs8.A0C;
                    int iCsH2 = bs8.A05.CsH(C0RG.A01);
                    C18O.A1M(fbUserSession, 1, c4h5);
                    C24708Bk9 c24708Bk9 = new C24708Bk9();
                    c24708Bk9.A03 = fbUserSession;
                    c24708Bk9.A04 = emojiSet;
                    c24708Bk9.A00 = i2;
                    c24708Bk9.A05 = c4h5;
                    c24708Bk9.A06 = z;
                    c24708Bk9.A02 = iCsH2;
                    c24708Bk9.A01 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gbA05 = c24708Bk9;
                }
                c2h4A0V.A00(c1gbA05);
                return C2H5.A0J(c41681s6, c2h4A0V, c29xA0d, c28u, null);
            case 6:
                C120955my c120955my2 = (C120955my) obj;
                AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) obj2;
                C24750yX.A0G(c120955my2, 0);
                C28u c28u2 = C28u.FLEX_START;
                C29Y c29y2 = C29X.A02;
                C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1));
                C24859Bma c24859Bma = (C24859Bma) this.A01;
                int i3 = this.A00;
                C41681s6 c41681s63 = c120955my2.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C24750yX.A0F(abstractC22426AlQ);
                C24750yX.A0G(abstractC22426AlQ, 0);
                boolean z2 = abstractC22426AlQ instanceof C25842CGk;
                COR cor = z2 ? COR.A08 : abstractC22426AlQ instanceof C25841CGj ? COR.A09 : COR.A06;
                if (!(abstractC22426AlQ instanceof C25841CGj) && (z2 || ((abstractC22426AlQ instanceof C147676ud) && (list = abstractC22426AlQ.A06) != null && !list.isEmpty()))) {
                    C29W c29w = C29W.A05;
                    C41681s6 c41681s64 = c2h4A0V2.A00;
                    String string = z2 ? ((C25842CGk) abstractC22426AlQ).A00.A0C : abstractC22426AlQ instanceof C147676ud ? AbstractC165607oQ.A09(c41681s64).getString(2132022543) : null;
                    long jA052 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190017);
                    int iCsH3 = c24859Bma.A0A.CsH(C0RG.A0e);
                    C29X c29xA0P2 = AbstractC22362AkN.A0P(null, C8t6.A00(C0RG.A00), 0);
                    Typeface typeface2 = Typeface.DEFAULT;
                    long jA042 = AbstractC165617oR.A04();
                    C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s64, string, 0, iCsH3);
                    AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 1, jA052);
                    AbstractC165647oU.A0r(typeface2, c2h4A0V2, c2imA0Y2, jA042);
                    c2imA0Y2.A30(c29w);
                    AbstractC165647oU.A18(c2imA0Y2, false);
                    AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA042);
                    c2imA0Y2.A2Z(0.0f);
                    AbstractC165637oT.A1I(c2imA0Y2, false);
                    AbstractC165637oT.A14(null, c2h4A0V2, c29xA0P2, c2imA0Y2);
                }
                FbUserSession fbUserSession2 = c24859Bma.A07;
                InterfaceC22548AnS interfaceC22548AnS = c24859Bma.A0A;
                Fragment fragment = c24859Bma.A05;
                View view = c24859Bma.A04;
                C4H5 c4h52 = c24859Bma.A0B;
                boolean z3 = c24859Bma.A0P;
                C146426sY c146426sY = c24859Bma.A09;
                InterfaceC163967lM interfaceC163967lM = c24859Bma.A0F;
                Function1 function1 = c24859Bma.A0I;
                Function1 function12 = c24859Bma.A0J;
                boolean z4 = c24859Bma.A0M;
                boolean z5 = c24859Bma.A0N;
                boolean z6 = c24859Bma.A0L;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC93764aE.A14(interfaceC22548AnS, fragment, view);
                C24750yX.A0G(c4h52, 8);
                C24856BmX c24856BmX = new C24856BmX();
                c24856BmX.A03 = fbUserSession2;
                c24856BmX.A09 = abstractC22426AlQ;
                c24856BmX.A00 = i3;
                c24856BmX.A07 = cor;
                c24856BmX.A05 = interfaceC22548AnS;
                c24856BmX.A02 = fragment;
                c24856BmX.A01 = view;
                c24856BmX.A06 = c4h52;
                c24856BmX.A0F = z3;
                c24856BmX.A04 = c146426sY;
                c24856BmX.A08 = interfaceC163967lM;
                c24856BmX.A0A = function1;
                c24856BmX.A0B = function12;
                c24856BmX.A0D = z4;
                c24856BmX.A0E = z5;
                c24856BmX.A0C = z6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24856BmX);
                return C2H5.A0J(c41681s63, c2h4A0V2, c29xA0d2, c28u2, null);
            default:
                C24750yX.A0I(obj, obj2);
                Function3 function3 = (Function3) this.A01;
                if (function3 != null) {
                    function3.invoke(obj, obj2, Integer.valueOf(this.A00));
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
