package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxX */
/* loaded from: classes6.dex */
public final class C25495BxX extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29V A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29V A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29T A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29T A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C27334Css A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C27334Css A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C27334Css A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Float A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0O;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    public C25495BxX() {
        super("ThreadViewActivityBannerTemplate");
    }

    public static C89744Gn A05(View.OnClickListener onClickListener, C41681s6 c41681s6) {
        return c41681s6.A0G(C25495BxX.class, "ThreadViewActivityBannerTemplate", new Object[]{onClickListener}, 1633391414);
    }

    public static BZD A06(C41681s6 c41681s6) {
        C25495BxX c25495BxX = new C25495BxX();
        BZD bzd = new BZD(c25495BxX, c41681s6, 0, 0);
        bzd.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzd.A02 = bitSetA1D;
        bzd.A01 = c25495BxX;
        bzd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzd;
    }

    public static final C22766ArI A07(C41681s6 c41681s6, C27334Css c27334Css, MigColorScheme migColorScheme) {
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A2T(c27334Css.A04);
        c22765ArHA05.A0K();
        boolean z = c27334Css.A05;
        c22765ArHA05.A2M(z);
        EnumC34131dQ enumC34131dQ = c27334Css.A02;
        C22766ArI c22766ArI = c22765ArHA05.A01;
        c22766ArI.A02 = enumC34131dQ;
        c22766ArI.A03 = c27334Css.A03;
        c22766ArI.A00 = c27334Css.A00;
        if (z) {
            c22765ArHA05.A1a(A05(c27334Css.A01, c41681s6));
        }
        return c22765ArHA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View.OnClickListener onClickListener;
        View view;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 618860028) {
            onClickListener = (View.OnClickListener) c89744Gn.A03[0];
            view = ((C4b5) obj).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else if (i == 1633391414) {
            onClickListener = (View.OnClickListener) c89744Gn.A03[0];
            view = ((C4b5) obj).A00;
            C18P.A1I(onClickListener, view);
            onClickListener.onClick(view);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0232  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iAb7;
        int iAbE;
        int iAb72;
        CharSequence charSequence;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        ImmutableList immutableListA01;
        C83O c83oA2N;
        Object objA07;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A0C;
        CharSequence charSequence2 = this.A0I;
        CharSequence charSequence3 = this.A0H;
        List list = this.A0P;
        Integer num = this.A0L;
        String str = this.A0O;
        View.OnClickListener onClickListener = this.A00;
        C27334Css c27334Css = this.A0A;
        C27334Css c27334Css2 = this.A0B;
        C27334Css c27334Css3 = this.A09;
        View.OnClickListener onClickListener2 = this.A02;
        C1GB c1gb = this.A04;
        Boolean bool = this.A0F;
        Integer num2 = this.A0N;
        Integer num3 = this.A0M;
        View.OnClickListener onClickListener3 = this.A01;
        Integer num4 = this.A0K;
        Float f = this.A0J;
        Boolean bool2 = this.A0G;
        Boolean bool3 = this.A0D;
        C29T c29t = this.A08;
        C29V c29v = this.A06;
        C29T c29t2 = this.A07;
        C29V c29v2 = this.A05;
        Boolean bool4 = this.A0E;
        boolean z = this.A0Q;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        if (num4 != null) {
            iAb7 = num4.intValue();
            iAbE = iAb7;
            iAb72 = iAb7;
        } else {
            iAb7 = migColorScheme.Ab7();
            iAbE = migColorScheme.AbE();
            iAb72 = migColorScheme.Ab7();
        }
        c26uA01.A1Q(AbstractC50172Iv.A04(fFloatValue, iAb7, iAbE, iAb72));
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        if (num != null) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A0Z(0.0f);
            AbstractC165617oR.A1E(c2ggA05, EnumC45451zD.A04);
            c2ggA05.A2S(num.intValue());
            anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        } else if (list != null) {
            C38604IRw c38604IRw = new C38604IRw();
            BYC byc = new BYC(c38604IRw, c41681s6, 0, 0);
            byc.A03 = new String[]{"colorScheme", "glyphFavicons"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            byc.A02 = bitSetA1D;
            byc.A01 = c38604IRw;
            byc.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            byc.A0Z(0.0f);
            AbstractC165617oR.A1E(byc, EnumC45451zD.A04);
            C38604IRw c38604IRw2 = byc.A01;
            c38604IRw2.A00 = migColorScheme;
            BitSet bitSet = byc.A02;
            bitSet.set(0);
            c38604IRw2.A01 = list;
            bitSet.set(zA0Q ? 1 : 0);
            AbstractC88894Cm.A05(bitSet, byc.A03, 2);
            byc.A0D();
            anonymousClass273A01.A2P(byc.A01);
        } else if (str != null) {
            Context context = c41681s6.A0C;
            int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 32.0f);
            int iA042 = AbstractC81593qX.A04(C18N.A0F(context), 6.0f);
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            AbstractC165607oQ.A1J(c53gA0E, iA042);
            ((HTF) c53gA0E).A07 = C8AF.A00(iA04);
            c53gA0E.A07(C83M.A01(migColorScheme.BCk(), iA04));
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A19(iA04);
            c53eA06.A1J(iA04);
            AbstractC22354AkF.A1G(c53eA06, str);
            c53eA06.A0Z(0.0f);
            AbstractC165617oR.A1E(c53eA06, EnumC45451zD.A04);
            anonymousClass273A01.A2P(AbstractC22352AkD.A0F(c53eA06));
        }
        if (z && (charSequence3 == null || charSequence3.length() == 0)) {
            charSequence = null;
        } else {
            charSequence = charSequence2;
            charSequence2 = charSequence3;
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0K();
        if (c29t == null) {
            c29t = C29T.A05;
        }
        if (c29v == null) {
            c29v = C29V.A0B;
        }
        if (charSequence == null || charSequence.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence, 0);
            c2heA0h.A2v(false);
            c2heA0h.A2o(c29t);
            c2heA0h.A2n(c29v);
            c2heA0h.A2g(num2 != null ? num2.intValue() : 4);
            c2heA0h.A2R();
            c2h9A2N = c2heA0h.A2N();
        }
        c26uA012.A2P(c2h9A2N);
        if (c29t2 == null) {
            c29t2 = C29T.A03;
        }
        if (c29v2 == null) {
            c29v2 = C29V.A09;
        }
        if (charSequence2 == null || charSequence2.length() == 0) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence2, 0);
            c2heA0h2.A2v(false);
            c2heA0h2.A2o(c29t2);
            c2heA0h2.A2n(c29v2);
            c2heA0h2.A2g(num3 != null ? num3.intValue() : 4);
            c2heA0h2.A2R();
            c2h9A2N2 = c2heA0h2.A2N();
        }
        c26uA012.A2P(c2h9A2N2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        AbstractC165617oR.A1J(c26uA012, enumC45451zD, anonymousClass277);
        AbstractC22352AkD.A1H(c26uA012, anonymousClass273A01);
        if (c1gb != null) {
            C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
            c26uA0W.A2R(c28u);
            c26uA0W.A0Z(0.0f);
            c26uA0W.A0K();
            AbstractC165617oR.A1J(c26uA0W, enumC45451zD, anonymousClass277);
            AbstractC22352AkD.A1H(c26uA0W, anonymousClass273A01);
        }
        if (onClickListener2 != null) {
            C9K0 c9k0 = new C9K0();
            c9k0.A01 = migColorScheme;
            c9k0.A00 = onClickListener2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA2N = c9k0;
        } else {
            Boolean boolValueOf = Boolean.valueOf(zA0Q);
            if (C24750yX.areEqual(bool, boolValueOf)) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C2GG c2ggA052 = C2GF.A05(c41681s6);
                c2ggA052.A1o(c28u);
                AbstractC165617oR.A16(c2ggA052, EnumC34131dQ.A1r, c45761zkA0O);
                c2ggA052.A2P(migColorScheme.AbE());
                c1gbA2N = AbstractC165617oR.A0C(c2ggA052);
            } else {
                if (!C24750yX.areEqual(bool2, boolValueOf)) {
                    if (c27334Css3 != null) {
                        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                        c114035WoA06.A2Q(fbUserSession);
                        c114035WoA06.A2R(migColorScheme);
                        c114035WoA06.A2T(c27334Css3.A04);
                        boolean z2 = c27334Css3.A05;
                        c114035WoA06.A2M(z2);
                        if (z2) {
                            c114035WoA06.A1a(A05(c27334Css3.A01, c41681s6));
                        }
                        c1gbA2N = c114035WoA06.A2N();
                    }
                    if (onClickListener3 != null) {
                        String strA0P = c41681s6.A0P(2132017934);
                        C9YR c9yr = C9YR.A04;
                        C89744Gn c89744GnA0G = c41681s6.A0G(C25495BxX.class, "ThreadViewActivityBannerTemplate", new Object[]{onClickListener3}, 618860028);
                        C29Y c29y = C29X.A02;
                        anonymousClass273A01.A2P(new C9NO(c89744GnA0G, C61672qw.A00(AbstractC22362AkN.A0H(C61692qy.A01(null, C0RG.A00, c28u, zA0Q ? 1 : 0), AbstractC22354AkF.A00(), 0), C0RG.A0C, 0.0f, zA0Q ? 1 : 0), c9yr, migColorScheme, strA0P, zA0Q));
                    }
                    AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (c27334Css != null) {
                        if (C18O.A1Y(bool4, zA0Q)) {
                            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                            c24067BZoA05.A2R(migColorScheme);
                            c24067BZoA05.A2T(c27334Css.A04);
                            c24067BZoA05.A0K();
                            boolean z3 = c27334Css.A05;
                            c24067BZoA05.A2M(z3);
                            EnumC34131dQ enumC34131dQ = c27334Css.A02;
                            C25457Bwv c25457Bwv = c24067BZoA05.A01;
                            c25457Bwv.A02 = enumC34131dQ;
                            c25457Bwv.A03 = c27334Css.A03;
                            c25457Bwv.A00 = c27334Css.A00;
                            if (z3) {
                                c24067BZoA05.A1a(A05(c27334Css.A01, c41681s6));
                            }
                            objA07 = c24067BZoA05.A2N();
                            C24750yX.A0C(objA07);
                        } else {
                            objA07 = A07(c41681s6, c27334Css, migColorScheme);
                        }
                        builder.add(objA07);
                    }
                    if (c27334Css2 != null) {
                        builder.add((Object) A07(c41681s6, c27334Css2, migColorScheme));
                    }
                    immutableListA01 = C1C4.A01(builder);
                    if (immutableListA01.isEmpty()) {
                        C83P c83pA05 = C83O.A05(c41681s6);
                        c83pA05.A2S(immutableListA01);
                        c83pA05.A2P(AbstractC165607oQ.A00());
                        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                        c83pA05.A2R(AbstractC165607oQ.A02(enumC45451zD2));
                        AbstractC93744aC.A1E(c83pA05, enumC45451zD2);
                        c83oA2N = c83pA05.A2N();
                    } else {
                        c83oA2N = null;
                    }
                    c26uA01.A2P(c83oA2N);
                    AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
                    EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
                    C18O.A13(c26uA01, enumC45451zD3, anonymousClass2772);
                    C18O.A13(c26uA01, enumC45451zD3, AnonymousClass277.START);
                    C18O.A13(c26uA01, enumC45451zD3, AnonymousClass277.RIGHT);
                    C18O.A13(c26uA01, enumC45451zD3, anonymousClass277);
                    AbstractC165617oR.A1B(c26uA01, enumC45451zD3);
                    AbstractC165617oR.A1D(c26uA01, EnumC45451zD.A05);
                    if (C18O.A1Y(bool3, zA0Q)) {
                        AbstractC165617oR.A1H(c26uA01, EnumC45451zD.A03);
                    }
                    if (onClickListener != null) {
                        c26uA01.A1a(A05(onClickListener, c41681s6));
                    }
                    return c26uA01.A00;
                }
                C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                boolean zA1X = AbstractC22357AkI.A1X(c41681s6);
                C2GG c2ggA053 = C2GF.A05(c41681s6);
                c2ggA053.A1o(c28u);
                AbstractC165617oR.A16(c2ggA053, zA1X ? EnumC34131dQ.A1t : EnumC34131dQ.A1u, c45761zkA0O2);
                AbstractC22354AkF.A1C(c2ggA053, migColorScheme);
                c1gbA2N = AbstractC165617oR.A0C(c2ggA053);
            }
        }
        anonymousClass273A01.A2P(c1gbA2N);
        if (onClickListener3 != null) {
        }
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        if (c27334Css != null) {
        }
        if (c27334Css2 != null) {
        }
        immutableListA01 = C1C4.A01(builder2);
        if (immutableListA01.isEmpty()) {
        }
        c26uA01.A2P(c83oA2N);
        AnonymousClass277 anonymousClass27722 = AnonymousClass277.LEFT;
        EnumC45451zD enumC45451zD32 = EnumC45451zD.A04;
        C18O.A13(c26uA01, enumC45451zD32, anonymousClass27722);
        C18O.A13(c26uA01, enumC45451zD32, AnonymousClass277.START);
        C18O.A13(c26uA01, enumC45451zD32, AnonymousClass277.RIGHT);
        C18O.A13(c26uA01, enumC45451zD32, anonymousClass277);
        AbstractC165617oR.A1B(c26uA01, enumC45451zD32);
        AbstractC165617oR.A1D(c26uA01, EnumC45451zD.A05);
        if (C18O.A1Y(bool3, zA0Q)) {
        }
        if (onClickListener != null) {
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A0K, this.A0C, this.A0J, this.A00, this.A01, this.A0P, this.A03, this.A0L, this.A0O, this.A0D, this.A02, this.A0A, this.A0E, Boolean.valueOf(this.A0Q), this.A04, this.A0B, this.A0F, this.A0G, this.A0M, this.A0H, this.A05, this.A07, this.A0I, this.A0N, this.A06, this.A08};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25495BxX c25495BxX = (C25495BxX) super.makeShallowCopy();
        c25495BxX.A04 = AbstractC93754aD.A0R(c25495BxX.A04);
        return c25495BxX;
    }
}
