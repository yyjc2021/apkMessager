package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32110EzA extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FL5 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36406HRg A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36356HPh A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    public C32110EzA() {
        super("LifeEventsListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(InterfaceC36356HPh.class, this.A04);
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        EnumC51172Oe enumC51172Oe;
        InterfaceC163557ke interfaceC163557keA00;
        String str;
        boolean zAreEqual;
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i == 851046848) {
                C82803sj c82803sj = (C82803sj) obj;
                LifeEvent lifeEvent = (LifeEvent) c82803sj.A01;
                LifeEvent lifeEvent2 = (LifeEvent) c82803sj.A00;
                C18P.A1I(lifeEvent, lifeEvent2);
                if (C24750yX.areEqual(lifeEvent.A0B, lifeEvent2.A0B) && C24750yX.areEqual(lifeEvent.A0A, lifeEvent2.A0A) && C24750yX.areEqual(lifeEvent.A08, lifeEvent2.A08) && C24750yX.areEqual(lifeEvent.A03, lifeEvent2.A03)) {
                    zAreEqual = true;
                    if (!C24750yX.areEqual(lifeEvent.A04, lifeEvent2.A04)) {
                    }
                } else {
                    zAreEqual = false;
                }
            } else {
                if (i != 947264300) {
                    return null;
                }
                C2QD c2qd = (C2QD) obj;
                LifeEvent lifeEvent3 = (LifeEvent) c2qd.A01;
                LifeEvent lifeEvent4 = (LifeEvent) c2qd.A00;
                C18P.A1I(lifeEvent3, lifeEvent4);
                zAreEqual = C24750yX.areEqual(lifeEvent3.A0B, lifeEvent4.A0B);
            }
            return Boolean.valueOf(zAreEqual);
        }
        C2QO c2qo = (C2QO) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        LifeEvent lifeEvent5 = (LifeEvent) c2qo.A01;
        int i2 = c2qo.A00;
        C32110EzA c32110EzA = (C32110EzA) c4aq;
        FbUserSession fbUserSession = c32110EzA.A00;
        MigColorScheme migColorScheme = c32110EzA.A03;
        InterfaceC36406HRg interfaceC36406HRg = c32110EzA.A02;
        FL5 fl5 = c32110EzA.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, interfaceC36406HRg, fl5);
        C24750yX.A0G(lifeEvent5, 5);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C58H c58hA05 = C58G.A05(c41681s6);
        Context contextA00 = C41681s6.A00(c41681s6);
        C32758Faz c32758Faz = (C32758Faz) AbstractC272018e.A07(contextA00, 99822);
        C273418w.A0G(c32758Faz.A03);
        if (C31351Sk.A00()) {
            C51S c51sA0N = ECH.A0N(c32758Faz.A04);
            String str2 = lifeEvent5.A0F;
            C24750yX.A0C(str2);
            ThreadKey threadKeyA0S = ECG.A0S(c51sA0N, UserKey.A00(C18O.A0c(str2)));
            if (threadKeyA0S == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA00 = AbstractC33531FrA.A00.A00(contextA00, lifeEvent5.A04);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = AbstractC93734aB.A09(lifeEvent5.A0B);
            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
            PicSquareUrlWithSize picSquareUrlWithSize = new PicSquareUrlWithSize(((C56662gH) C273418w.A0D(c32758Faz.A02)).A01(), lifeEvent5.A0C);
            C36571hz c36571hz = (C36571hz) AbstractC93754aD.A0m(c32758Faz.A01, fbUserSession, 16670);
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(lifeEvent5.A0F);
            c1cpA0g.A0h = new PicSquare(picSquareUrlWithSize, null, null);
            c1cpA0g.A0v = lifeEvent5.A0A;
            InterfaceC78183kB interfaceC78183kBA0Q = c36571hz.A0Q(ECF.A11(c1cpA0g));
            C24750yX.A0C(interfaceC78183kBA0Q);
            anonymousClass572.A03(interfaceC78183kBA0Q);
            anonymousClass572.A01(AbstractC53282Ze.A08);
            anonymousClass572.A02(migColorScheme);
            c1083656wA0c.A03 = anonymousClass572.A00();
            C1083956z c1083956zA00 = AbstractC1083856y.A00(lifeEvent5.A0A);
            if (c1083956zA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c1083656wA0c.A03(c1083956zA00);
            String str3 = lifeEvent5.A08;
            c1083656wA0c.A02 = C7UQ.A00(C29V.A0B, C29T.A04, str3, strA00, 1, false);
            c1083656wA0c.A05(migColorScheme);
            Gv3 gv3 = new Gv3(15, lifeEvent5, interfaceC36406HRg, threadKeyA0S);
            EJJ ejj = new EJJ(1, interfaceC36406HRg, lifeEvent5, threadKeyA0S);
            c1083656wA0c.A04 = gv3;
            c1083656wA0c.A05 = ejj;
            interfaceC163557keA00 = c1083656wA0c.A00();
        } else {
            C51S c51sA0N2 = ECH.A0N(c32758Faz.A04);
            String str4 = lifeEvent5.A0F;
            C24750yX.A0C(str4);
            ThreadKey threadKeyA0S2 = ECG.A0S(c51sA0N2, UserKey.A00(C18O.A0c(str4)));
            if (threadKeyA0S2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA002 = AbstractC33531FrA.A00.A00(contextA00, lifeEvent5.A04);
            C27650CzL c27650CzL = new C27650CzL();
            c27650CzL.A00 = AbstractC93734aB.A09(lifeEvent5.A0B);
            AnonymousClass572 anonymousClass5722 = new AnonymousClass572();
            PicSquareUrlWithSize picSquareUrlWithSize2 = new PicSquareUrlWithSize(((C56662gH) C273418w.A0D(c32758Faz.A02)).A01(), lifeEvent5.A0C);
            C36571hz c36571hz2 = (C36571hz) AbstractC93754aD.A0m(c32758Faz.A01, fbUserSession, 16670);
            C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
            c1cpA0g2.A04(lifeEvent5.A0F);
            c1cpA0g2.A0h = new PicSquare(picSquareUrlWithSize2, null, null);
            c1cpA0g2.A0v = lifeEvent5.A0A;
            User userA11 = ECF.A11(c1cpA0g2);
            int i3 = lifeEvent5.A00;
            if (i3 == 100) {
                enumC51172Oe = EnumC51172Oe.A05;
            } else if (i3 != 101) {
                switch (i3) {
                    case 1:
                    case 2:
                    case 7:
                        enumC51172Oe = EnumC51172Oe.A07;
                        break;
                    case 3:
                        enumC51172Oe = EnumC51172Oe.A06;
                        break;
                    case 4:
                        enumC51172Oe = EnumC51172Oe.A09;
                        break;
                    case 5:
                    case 6:
                        enumC51172Oe = EnumC51172Oe.A08;
                        break;
                    default:
                        enumC51172Oe = EnumC51172Oe.A0T;
                        break;
                }
            } else {
                enumC51172Oe = EnumC51172Oe.A04;
            }
            anonymousClass5722.A03(c36571hz2.A0S(userA11, enumC51172Oe));
            anonymousClass5722.A01(AbstractC53282Ze.A08);
            anonymousClass5722.A02(migColorScheme);
            c27650CzL.A01(anonymousClass5722.A00());
            C1083956z c1083956zA002 = AbstractC1083856y.A00(lifeEvent5.A0A);
            if (c1083956zA002 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c27650CzL.A01 = c1083956zA002;
            String str5 = lifeEvent5.A08;
            C24750yX.A0C(str5);
            C29T c29t = C29T.A02;
            ImmutableList.Builder builder = ImmutableList.builder();
            C109875De c109875DeA01 = AbstractC22743Aqr.A01(str5, 1);
            if (c109875DeA01 != null) {
                ECH.A1M(c109875DeA01, new C5CH(AbstractC49822Hj.A04(c29t).A00(contextA00), AbstractC49822Hj.A03(c29t).textSizeSp, migColorScheme.B7S(), true, false), builder, false);
            }
            c27650CzL.A03 = EML.A00(C1C4.A01(builder), C0RG.A01, false);
            c27650CzL.A02 = AnonymousClass570.A00(strA002);
            c27650CzL.A03(migColorScheme);
            Gv3 gv32 = new Gv3(16, lifeEvent5, interfaceC36406HRg, threadKeyA0S2);
            EJJ ejj2 = new EJJ(2, interfaceC36406HRg, lifeEvent5, threadKeyA0S2);
            c27650CzL.A05 = gv32;
            c27650CzL.A06 = ejj2;
            interfaceC163557keA00 = c27650CzL.A00();
        }
        C24750yX.A0C(interfaceC163557keA00);
        c58hA05.A2P(interfaceC163557keA00);
        anonymousClass273A01.A2P(c58hA05.A2N());
        C31879Euw c31879EuwA05 = C32035Exv.A05(c41681s6);
        ELL ellA00 = ((FyX) AbstractC272018e.A05(99823)).A00.A00(contextA00);
        synchronized (ellA00) {
            str = ellA00.A01;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str6 = lifeEvent5.A0B;
        C2N6.A07(str6, "contentId");
        String str7 = lifeEvent5.A0F;
        C2N6.A07(str7, "contentOwnerId");
        int i4 = lifeEvent5.A00;
        String str8 = lifeEvent5.A0D;
        if (str == null) {
            str = "";
        }
        GL6 gl6 = new GL6();
        gl6.A00 = i2;
        C2N6.A07(str6, "contentId");
        gl6.A03 = str6;
        C2N6.A07(str7, "contentOwnerId");
        gl6.A04 = str7;
        gl6.A01 = i4;
        gl6.A05 = str8;
        C2N6.A07(str, "sessionId");
        gl6.A06 = str;
        gl6.A02 = fl5;
        gl6.A07 = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FDH fdh = new FDH();
        fdh.A00 = gl6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c31879EuwA05.A2P(fdh);
        c31879EuwA05.A0R();
        c31879EuwA05.A0Q();
        anonymousClass273A01.A2P(c31879EuwA05.A2N());
        return AbstractC22354AkF.A0d(anonymousClass273A01.A00, new C2Q5());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A05;
        AbstractC93754aD.A1L(c44101wk, immutableList);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = immutableList;
        c2q0.A02 = AbstractC90174Ip.A0C(c44101wk, C32110EzA.class, "LifeEventsListSection");
        c2q0.A01 = AbstractC90174Ip.A0A(c44101wk, C32110EzA.class, "LifeEventsListSection");
        c2q0.A00 = AbstractC90174Ip.A0B(c44101wk, C32110EzA.class, "LifeEventsListSection");
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32110EzA c32110EzA = (C32110EzA) abstractC874845h;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c32110EzA.A03;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32110EzA.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A05;
                ImmutableList immutableList2 = c32110EzA.A05;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                InterfaceC36406HRg interfaceC36406HRg = this.A02;
                InterfaceC36406HRg interfaceC36406HRg2 = c32110EzA.A02;
                if (interfaceC36406HRg != null) {
                    if (!interfaceC36406HRg.equals(interfaceC36406HRg2)) {
                        return false;
                    }
                } else if (interfaceC36406HRg2 != null) {
                    return false;
                }
                FL5 fl5 = this.A01;
                FL5 fl52 = c32110EzA.A01;
                if (fl5 != null) {
                    if (!fl5.equals(fl52)) {
                        return false;
                    }
                } else if (fl52 != null) {
                    return false;
                }
                InterfaceC36356HPh interfaceC36356HPh = this.A04;
                InterfaceC36356HPh interfaceC36356HPh2 = c32110EzA.A04;
                if (interfaceC36356HPh != null) {
                    if (!interfaceC36356HPh.equals(interfaceC36356HPh2)) {
                        return false;
                    }
                } else if (interfaceC36356HPh2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
