package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25355BvH extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fragment A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C89744Gn A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C146426sY A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22548AnS A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public COR A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC163967lM A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC22426AlQ A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C25355BvH() {
        super("StickerPackTrayComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x019b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C2IK c2ikA2N;
        String string;
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A04;
        AbstractC22426AlQ abstractC22426AlQ = this.A0A;
        InterfaceC22548AnS interfaceC22548AnS = this.A07;
        Function1 function1 = this.A0C;
        int i = this.A00;
        boolean z = this.A0D;
        boolean z2 = this.A0E;
        AbstractC89334Eq abstractC89334Eq = this.A03;
        Fragment fragment = this.A02;
        View view = this.A01;
        C146426sY c146426sY = this.A06;
        Boolean bool = this.A0B;
        COR cor = this.A08;
        InterfaceC163967lM interfaceC163967lM = this.A09;
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession2 = this.A04;
        CYF cyf = new CYF();
        cyf.A01 = strA0O;
        cyf.A00 = fbUserSession2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44603KzN interfaceC44603KzNACS = (InterfaceC44603KzN) c41681s6.A0N(cyf, strA0O, 0);
        if (interfaceC44603KzNACS == null) {
            FbUserSession fbUserSession3 = this.A04;
            C24750yX.A0G(fbUserSession3, 1);
            C59F c59f = new C59F();
            c59f.A01 = D46.A00.A00(C41681s6.A00(c41681s6), fbUserSession3);
            interfaceC44603KzNACS = c59f.ACS();
            c41681s6.A0U(cyf, interfaceC44603KzNACS, strA0O, 0);
        }
        C24750yX.A0H(fbUserSession, 1, abstractC22426AlQ);
        C24750yX.A0G(cor, 13);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0K();
        Context contextA00 = C41681s6.A00(c41681s6);
        c26uA00.A1J(AbstractC1732086v.A01(contextA00));
        c26uA00.A2V();
        List list = abstractC22426AlQ.A06;
        if (list == null) {
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A0G();
            c1071951tA05.A1K(2132344938);
            c1071951tA05.A1A(2132344938);
            c1071951tA05.A2O();
            c1071951tA05.A2P(-7829368);
            c26uA00.A2O(c1071951tA05);
        } else {
            boolean z3 = abstractC22426AlQ instanceof C25841CGj;
            if (z3) {
                if (!list.isEmpty()) {
                    C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                    c2imA05.A30(C29W.A05);
                    c2imA05.A2D(true);
                    c2imA05.A2H(true);
                    if (abstractC22426AlQ instanceof C25842CGk) {
                        string = ((C25842CGk) abstractC22426AlQ).A00.A0C;
                    } else {
                        string = contextA00.getResources().getString(abstractC22426AlQ instanceof C147676ud ? 2132022543 : 2132031469);
                    }
                    c2imA05.A34(string);
                    c2imA05.A2o(i);
                    c2imA05.A2t(C01882._name_removed__res_0x7f190017);
                    c2imA05.A2u(1);
                    c2imA05.A21(AnonymousClass277.START, C01882._name_removed__res_0x7f190079);
                    c2imA05.A1O(2132344837);
                    c2ikA2N = c2imA05.A2N();
                }
                c26uA00.A2P(c2ikA2N);
                C2Sd c2SdA05 = C2SV.A05(c41681s6);
                c2SdA05.A0K();
                c2SdA05.A0T();
                C2IM c2imA052 = C2IK.A05(c41681s6, 0);
                c2imA052.A0G();
                c2imA052.A2W();
                c2imA052.A2r(abstractC22426AlQ instanceof C147676ud ? 2132033438 : 2132033472);
                c2imA052.A2t(C01882._name_removed__res_0x7f190031);
                c2imA052.A2o(interfaceC22548AnS == null ? interfaceC22548AnS.CsH(C0RG.A0e) : AbstractC22353AkE.A03(contextA00, EnumC41571rt.A20));
                c2imA052.A0T();
                c2imA052.A31(EnumC49722Gy.A03);
                c2SdA05.A2S(c2imA052.A2N());
                c2SdA05.A2Y(interfaceC44603KzNACS);
                c2SdA05.A2R(abstractC89334Eq);
                c2SdA05.A2a(true);
                AbstractC22352AkD.A1I(c41681s6);
                C25626Bze c25626Bze = new C25626Bze();
                c25626Bze.A02 = fbUserSession;
                c25626Bze.A0D = z3;
                c25626Bze.A09 = list;
                C24750yX.A0F(bool);
                c25626Bze.A0E = bool.booleanValue();
                c25626Bze.A0A = function1;
                c25626Bze.A0B = z;
                c25626Bze.A0C = z2;
                c25626Bze.A01 = fragment;
                c25626Bze.A00 = view;
                c25626Bze.A08 = CKJ.A08;
                c25626Bze.A04 = c146426sY;
                c25626Bze.A05 = interfaceC22548AnS;
                C1GB c1gb = c41681s6.A02;
                c25626Bze.A03 = c1gb != null ? null : ((C25355BvH) c1gb).A05;
                c25626Bze.A06 = cor;
                c25626Bze.A07 = interfaceC163967lM;
                c2SdA05.A2W(c25626Bze);
                c2SdA05.A29("STICKER_PREVIEW_WRAPPER_KEY");
                c26uA00.A2P(c2SdA05.A2N());
            } else if (abstractC22426AlQ instanceof C25842CGk) {
                list.isEmpty();
            }
            c2ikA2N = null;
            c26uA00.A2P(c2ikA2N);
            C2Sd c2SdA052 = C2SV.A05(c41681s6);
            c2SdA052.A0K();
            c2SdA052.A0T();
            C2IM c2imA0522 = C2IK.A05(c41681s6, 0);
            c2imA0522.A0G();
            c2imA0522.A2W();
            c2imA0522.A2r(abstractC22426AlQ instanceof C147676ud ? 2132033438 : 2132033472);
            c2imA0522.A2t(C01882._name_removed__res_0x7f190031);
            c2imA0522.A2o(interfaceC22548AnS == null ? interfaceC22548AnS.CsH(C0RG.A0e) : AbstractC22353AkE.A03(contextA00, EnumC41571rt.A20));
            c2imA0522.A0T();
            c2imA0522.A31(EnumC49722Gy.A03);
            c2SdA052.A2S(c2imA0522.A2N());
            c2SdA052.A2Y(interfaceC44603KzNACS);
            c2SdA052.A2R(abstractC89334Eq);
            c2SdA052.A2a(true);
            AbstractC22352AkD.A1I(c41681s6);
            C25626Bze c25626Bze2 = new C25626Bze();
            c25626Bze2.A02 = fbUserSession;
            c25626Bze2.A0D = z3;
            c25626Bze2.A09 = list;
            C24750yX.A0F(bool);
            c25626Bze2.A0E = bool.booleanValue();
            c25626Bze2.A0A = function1;
            c25626Bze2.A0B = z;
            c25626Bze2.A0C = z2;
            c25626Bze2.A01 = fragment;
            c25626Bze2.A00 = view;
            c25626Bze2.A08 = CKJ.A08;
            c25626Bze2.A04 = c146426sY;
            c25626Bze2.A05 = interfaceC22548AnS;
            C1GB c1gb2 = c41681s6.A02;
            c25626Bze2.A03 = c1gb2 != null ? null : ((C25355BvH) c1gb2).A05;
            c25626Bze2.A06 = cor;
            c25626Bze2.A07 = interfaceC163967lM;
            c2SdA052.A2W(c25626Bze2);
            c2SdA052.A29("STICKER_PREVIEW_WRAPPER_KEY");
            c26uA00.A2P(c2SdA052.A2N());
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25542ByI();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C24750yX.A0G(c41681s6, 0);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        ((C25542ByI) abstractC64162vT).A00 = (int) (resourcesA0E.getDimension(C01882._name_removed__res_0x7f19009c) / resourcesA0E.getDisplayMetrics().density);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A04, this.A02, this.A0C, Integer.valueOf(this.A00), null, this.A03, Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), this.A06, this.A09, this.A0A, this.A08, this.A0B, this.A01};
    }
}
