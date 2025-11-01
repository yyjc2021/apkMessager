package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BxW */
/* loaded from: classes6.dex */
public final class C25494BxW extends AbstractC63432tz {
    public static final CallerContext A0E = CallerContext.A0B("MigQuickPromotionBannerSpec");

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E8S A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "actionButton")
    public List A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C25494BxW() {
        super("MigConfigurableQuickPromotionBanner");
        this.A09 = Collections.emptyList();
    }

    public static C22766ArI A05(View.OnClickListener onClickListener, C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2L("");
        c22765ArHA05.A2T(charSequence);
        c22765ArHA05.A2R(migColorScheme);
        AbstractC22357AkI.A1C(c22765ArHA05);
        C22766ArI c22766ArI = c22765ArHA05.A01;
        c22766ArI.A02 = null;
        c22766ArI.A00 = i;
        c22766ArI.A03 = null;
        c22765ArHA05.A1a(c41681s6.A0G(C25494BxW.class, "MigConfigurableQuickPromotionBanner", new Object[]{onClickListener}, -40421984));
        return c22765ArHA05.A2N();
    }

    public static BZQ A06(C41681s6 c41681s6) {
        C25494BxW c25494BxW = new C25494BxW();
        BZQ bzq = new BZQ(c25494BxW, c41681s6, 0, 0);
        bzq.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzq.A02 = bitSetA1D;
        bzq.A01 = c25494BxW;
        bzq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzq;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1255971908:
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                View.OnClickListener onClickListener = ((C25494BxW) c4aq).A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -40421984:
                ((View.OnClickListener) AbstractC22354AkF.A0v(c89744Gn)).onClick(((C4b5) obj).A00);
                return null;
            case 618860028:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                View view2 = ((C4b5) obj).A00;
                E8S e8s = ((C25494BxW) c4aq2).A03;
                if (e8s != null) {
                    e8s.C19(view2);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2H9 c2h9A0g;
        C2H9 c2h9A2N;
        Object objA2N;
        C83O c83oA2N;
        float f;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A07;
        C1GB c1gbA0F = this.A02;
        CharSequence charSequence2 = this.A08;
        InterfaceC78183kB interfaceC78183kB = this.A05;
        CharSequence charSequence3 = this.A06;
        View.OnClickListener onClickListener = this.A00;
        List<C27294Cs9> list = this.A09;
        boolean z = this.A0A;
        boolean z2 = this.A0B;
        boolean z3 = this.A0C;
        boolean z4 = this.A0D;
        Preconditions.checkNotNull(migColorScheme);
        Preconditions.checkArgument(AbstractC22357AkI.A1W(list.size(), 3));
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (c1gbA0F == null) {
            if (interfaceC78183kB != null) {
                C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
                c53332ZjA05.A2P(fbUserSession);
                c53332ZjA05.A2Q(AbstractC53282Ze.A09);
                AbstractC165617oR.A1E(c53332ZjA05, EnumC45451zD.A04);
                c53332ZjA05.A2S(interfaceC78183kB);
                c53332ZjA05.A2R(migColorScheme);
                c1gbA0F = c53332ZjA05.A2N();
            } else if (TextUtils.isEmpty(charSequence)) {
                c1gbA0F = null;
            } else {
                Uri uriA04 = C0C4.A04(String.valueOf(charSequence));
                C24750yX.A0G(uriA04, 0);
                if ("ls".equals(uriA04.getScheme())) {
                    C140516hm c140516hmA05 = C140506hl.A05(c41681s6);
                    c140516hmA05.A2P(fbUserSession);
                    AbstractC165617oR.A1E(c140516hmA05, EnumC45451zD.A04);
                    c140516hmA05.A2R(migColorScheme);
                    c140516hmA05.A2Q(C83G.A00(uriA04));
                    c140516hmA05.A01.A00 = ((AbstractC88894Cm) c140516hmA05).A02.A05(C01882._name_removed__res_0x7f19001a);
                    c1gbA0F = c140516hmA05.A2N();
                } else {
                    C53E c53eA06 = C53C.A06(c41681s6);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    if (z3) {
                        c53gA0E.A01(InterfaceC84623wX.A00);
                        AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A00(AbstractC81593qX.A02(AbstractC22353AkE.A01())));
                        AbstractC22361AkM.A12(uriA04, c53eA06);
                        c53eA06.A2T(A0E);
                        AbstractC165617oR.A1E(c53eA06, EnumC45451zD.A04);
                        AbstractC22357AkI.A1F(c53eA06);
                        f = 1.0f;
                    } else {
                        c53gA0E.A01(InterfaceC84623wX.A05);
                        AbstractC165617oR.A18(c53eA06, c53gA0E);
                        AbstractC22361AkM.A12(uriA04, c53eA06);
                        c53eA06.A2T(A0E);
                        AbstractC165617oR.A1E(c53eA06, EnumC45451zD.A04);
                        c53eA06.A1A(C01882._name_removed__res_0x7f19000b);
                        f = 0.0f;
                    }
                    c53eA06.A0Z(f);
                    c1gbA0F = AbstractC22352AkD.A0F(c53eA06);
                }
            }
        }
        c26uA01.A2P(c1gbA0F);
        c26uA01.A0F();
        c26uA01.A0s(0.0f);
        c26uA01.A0Z(0.0f);
        anonymousClass273A01.A2O(c26uA01);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A1o(c28u);
        c26uA012.A0K();
        C196989Pr c196989PrA2N = null;
        c26uA012.A1a(onClickListener != null ? c41681s6.A0E(C25494BxW.class, "MigConfigurableQuickPromotionBanner", -1255971908) : null);
        if (TextUtils.isEmpty(charSequence2)) {
            c2h9A0g = null;
        } else {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2D(true);
            c2heA0o.A2I(true);
            c2heA0o.A2q(charSequence2);
            c2heA0o.A2o(C29T.A0E);
            c2heA0o.A2U();
            c2h9A0g = AbstractC22353AkE.A0g(migColorScheme, c2heA0o);
        }
        c26uA012.A2P(c2h9A0g);
        if (TextUtils.isEmpty(charSequence3)) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o2.A2I(true);
            AbstractC165627oS.A1O(c2heA0o2, charSequence3);
            c2heA0o2.A2p(migColorScheme);
            AbstractC93744aC.A1E(c2heA0o2, EnumC45451zD.A09);
            c2h9A2N = c2heA0o2.A2N();
        }
        c26uA012.A2P(c2h9A2N);
        anonymousClass273A01.A2O(c26uA012);
        if (z) {
            C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
            c195349JhA05.A2L("");
            c195349JhA05.A01.A00 = C9YR.A04;
            c195349JhA05.A2P(migColorScheme);
            c195349JhA05.A0Z(0.0f);
            c195349JhA05.A0F();
            AbstractC165617oR.A1I(c195349JhA05, EnumC45451zD.A03);
            AbstractC22354AkF.A1H(c195349JhA05, c41681s6, C25494BxW.class, "MigConfigurableQuickPromotionBanner", 618860028);
            c196989PrA2N = c195349JhA05.A2N();
        }
        anonymousClass273A01.A2P(c196989PrA2N);
        anonymousClass273A01.A2Q(c28u);
        anonymousClass273A01.A2R(c28u);
        AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
        if (list.size() == 0) {
            c83oA2N = null;
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = list.iterator();
            if (z4) {
                while (it.hasNext()) {
                    C27294Cs9 c27294Cs9 = (C27294Cs9) it.next();
                    if (c27294Cs9.A02 == MFO.SECONDARY) {
                        builder.add((Object) A05(c27294Cs9.A01, c41681s6, migColorScheme, c27294Cs9.A03, c27294Cs9.A00));
                    }
                }
                for (C27294Cs9 c27294Cs92 : list) {
                    if (c27294Cs92.A02 == MFO.PRIMARY) {
                        builder.add((Object) A05(c27294Cs92.A01, c41681s6, migColorScheme, c27294Cs92.A03, c27294Cs92.A00));
                    }
                }
            } else {
                while (it.hasNext()) {
                    C27294Cs9 c27294Cs93 = (C27294Cs9) it.next();
                    int iOrdinal = c27294Cs93.A02.ordinal();
                    if (iOrdinal == 0) {
                        CharSequence charSequence4 = c27294Cs93.A03;
                        int i = c27294Cs93.A00;
                        View.OnClickListener onClickListener2 = c27294Cs93.A01;
                        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                        c24067BZoA05.A2L("");
                        c24067BZoA05.A2T(charSequence4);
                        c24067BZoA05.A2R(migColorScheme);
                        c24067BZoA05.A0K();
                        c24067BZoA05.A0X(0.0f);
                        C25457Bwv c25457Bwv = c24067BZoA05.A01;
                        c25457Bwv.A02 = null;
                        c25457Bwv.A00 = i;
                        c25457Bwv.A03 = null;
                        c24067BZoA05.A1a(c41681s6.A0G(C25494BxW.class, "MigConfigurableQuickPromotionBanner", new Object[]{onClickListener2}, -40421984));
                        objA2N = c24067BZoA05.A2N();
                    } else if (iOrdinal == 1) {
                        objA2N = A05(c27294Cs93.A01, c41681s6, migColorScheme, c27294Cs93.A03, c27294Cs93.A00);
                    }
                    builder.add(objA2N);
                }
            }
            C83P c83pA05 = C83O.A05(c41681s6);
            c83pA05.A2S(builder.build());
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            c83pA05.A2P(AbstractC165607oQ.A02(enumC45451zD));
            c83pA05.A2R(AbstractC165607oQ.A02(enumC45451zD));
            AbstractC93744aC.A1E(c83pA05, EnumC45451zD.A04);
            c83pA05.A0T();
            c83pA05.A01.A05 = true;
            c83oA2N = c83pA05.A2N();
        }
        C26u c26uA0W = AbstractC165607oQ.A0W(anonymousClass271, c41681s6);
        c26uA0W.A2P(c83oA2N);
        AbstractC22355AkG.A1F(c26uA0W, EnumC45451zD.A04);
        if (!z2) {
            c26uA0W.A15(migColorScheme.Ab7());
            c26uA0W.A0K();
            return c26uA0W.A00;
        }
        C26T c26t = c26uA0W.A00;
        C24046BYt c24046BYtA05 = C25410BwA.A05(c41681s6);
        c24046BYtA05.A2O(c26t);
        C25410BwA c25410BwA = c24046BYtA05.A01;
        c25410BwA.A02 = migColorScheme;
        c24046BYtA05.A02.set(0);
        c25410BwA.A03 = false;
        AbstractC165617oR.A1H(c24046BYtA05, EnumC45451zD.A03);
        AbstractC93744aC.A1E(c24046BYtA05, EnumC45451zD.A07);
        AbstractC165617oR.A1G(c24046BYtA05, EnumC45451zD.A05);
        c24046BYtA05.A0K();
        AbstractC88894Cm.A00(c24046BYtA05.A02, c24046BYtA05.A03);
        c24046BYtA05.A0D();
        return c24046BYtA05.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A00, this.A04, this.A06, Boolean.valueOf(this.A0A), this.A01, this.A02, 0, this.A07, Boolean.valueOf(this.A0B), this.A03, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D), false, this.A05, this.A08, false};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25494BxW c25494BxW = (C25494BxW) super.makeShallowCopy();
        c25494BxW.A02 = AbstractC93754aD.A0R(c25494BxW.A02);
        return c25494BxW;
    }
}
