package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifClickEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchOnRanQueryEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchStartedEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwe */
/* loaded from: classes6.dex */
public final class C25440Bwe extends AbstractC63432tz {
    public static final ImmutableList A0E = ImmutableList.m410of();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;
    public C89744Gn A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22132AgI A09;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C25440Bwe() {
        super("GifPluginComponent");
        this.A0A = A0E;
        this.A01 = 2132023243;
        this.A0B = "AGE_APPROPRIATE";
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C89744Gn c89744Gn2;
        ContentSearchOnRanQueryEvent contentSearchOnRanQueryEvent;
        ComposerEvent anonymousClass755;
        C1GB c1gb;
        C89744Gn c89744Gn3;
        switch (c89744Gn.A01) {
            case -1640855808:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                InterfaceC30059E6w interfaceC30059E6w = ((C27061CoC) obj).A00;
                boolean z = ((C25440Bwe) c4aq).A0D;
                AbstractC93754aD.A1K(c41681s6, interfaceC30059E6w);
                if (!(interfaceC30059E6w instanceof MessengerExternalMediaResource)) {
                    C18960nH.A0F("GifPluginComponent", "Gif plugin expected a MessengerExternalMediaResource but got a different MessengerExternalMedia");
                    return null;
                }
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
                C1GB c1gb2 = c41681s6.A02;
                if (c1gb2 != null && (c89744Gn3 = ((C25440Bwe) c1gb2).A08) != null) {
                    String str = messengerExternalMediaResource.A04;
                    C24750yX.A0C(str);
                    String str2 = messengerExternalMediaResource.A05;
                    COS cos = COS.A0H;
                    GifClickEvent gifClickEvent = new GifClickEvent();
                    gifClickEvent.A01 = messengerExternalMediaResource;
                    gifClickEvent.A00 = cos;
                    gifClickEvent.A02 = str;
                    gifClickEvent.A03 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn3, gifClickEvent);
                    if (z) {
                        c1gb = c41681s6.A02;
                        if (c1gb != null && (c89744Gn2 = ((C25440Bwe) c1gb).A08) != null) {
                            anonymousClass755 = DeactivateAllEvent.A03;
                            C170877yM.A00(c89744Gn2, anonymousClass755);
                            return null;
                        }
                    }
                }
                return null;
            case -1274238432:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                C24750yX.A0I(c41681s62, ((C27064CoF) obj).A00);
                C1GB c1gb3 = c41681s62.A02;
                if (c1gb3 != null && (c89744Gn2 = ((C25440Bwe) c1gb3).A08) != null) {
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    ContentSearchOnRanQueryEvent contentSearchOnRanQueryEvent2 = new ContentSearchOnRanQueryEvent();
                    contentSearchOnRanQueryEvent2.A00 = num;
                    contentSearchOnRanQueryEvent = contentSearchOnRanQueryEvent2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass755 = contentSearchOnRanQueryEvent;
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -1002741508:
                C1GB c1gbA0M = AbstractC22356AkH.A0M(c89744Gn.A00.A00);
                if (c1gbA0M != null && (c89744Gn2 = ((C25440Bwe) c1gbA0M).A08) != null) {
                    anonymousClass755 = AbstractC26589CgE.A00(COP.A09, new DYb("gif"), RegularImmutableMap.A03);
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    return null;
                }
                return null;
            case 378110312:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                String str3 = ((C27484Cvt) obj).A01;
                AtomicBoolean atomicBoolean = ((C25556ByW) AbstractC165617oR.A0K(c41681s63)).A01;
                C24750yX.A0H(str3, 1, atomicBoolean);
                if (atomicBoolean.get() && str3.length() > 0) {
                    atomicBoolean.set(false);
                    C1GB c1gb4 = c41681s63.A02;
                    if (c1gb4 != null && (c89744Gn2 = ((C25440Bwe) c1gb4).A08) != null) {
                        Integer num2 = C0RG.A01;
                        C24750yX.A0G(num2, 0);
                        ContentSearchStartedEvent contentSearchStartedEvent = new ContentSearchStartedEvent();
                        contentSearchStartedEvent.A00 = num2;
                        contentSearchOnRanQueryEvent = contentSearchStartedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass755 = contentSearchOnRanQueryEvent;
                        C170877yM.A00(c89744Gn2, anonymousClass755);
                        return null;
                    }
                } else if (!atomicBoolean.get() && str3.length() == 0) {
                    atomicBoolean.set(true);
                    return null;
                }
                return null;
            case 1672929885:
                throw AnonymousClass001.A0R("contentSearchEvent");
            case 1980750267:
                C27319CsZ c27319CsZ = (C27319CsZ) obj;
                C41681s6 c41681s64 = c89744Gn.A00.A00;
                boolean z2 = c27319CsZ.A04;
                String str4 = (String) c27319CsZ.A01;
                Throwable th = c27319CsZ.A03;
                ImmutableList immutableList = c27319CsZ.A00;
                String str5 = c27319CsZ.A02;
                AbstractC93754aD.A1K(c41681s64, str4);
                C1GB c1gb5 = c41681s64.A02;
                if (c1gb5 != null && (c89744Gn2 = ((C25440Bwe) c1gb5).A08) != null) {
                    int iA04 = AbstractC22359AkK.A04(immutableList);
                    Integer num3 = C0RG.A01;
                    C2N6.A07(num3, "event");
                    if (str5 == null) {
                        str5 = "";
                    }
                    anonymousClass755 = new AnonymousClass755(immutableList, num3, str4, str5, th, iA04, z2);
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    return null;
                }
                return null;
            case 2137867948:
                c41681s6 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s6, 0);
                c1gb = c41681s6.A02;
                if (c1gb != null) {
                    anonymousClass755 = DeactivateAllEvent.A03;
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25556ByW c25556ByW = (C25556ByW) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A06;
        int i = this.A00;
        Drawable drawable = this.A05;
        C1GB c1gbA0C = this.A07;
        int i2 = this.A01;
        ColorStateList colorStateList = this.A03;
        ColorStateList colorStateList2 = this.A02;
        Drawable drawable2 = this.A04;
        String strA0O = c41681s6.A0O();
        CYE cye = new CYE();
        cye.A01 = strA0O;
        cye.A00 = 8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable c99t = (Drawable) c41681s6.A0N(cye, strA0O, 0);
        if (c99t == null) {
            Context contextA00 = C41681s6.A00(c41681s6);
            c99t = new C99T(contextA00, 8.0f, AbstractC22353AkE.A03(contextA00, EnumC41571rt.A0K));
            c41681s6.A0U(cye, c99t, strA0O, 0);
        }
        InterfaceC30112E8y interfaceC30112E8y = c25556ByW.A00;
        AbstractC165617oR.A1W(fbUserSession, 1, interfaceC30112E8y);
        C24030BYd c24030BYdA05 = C25433BwX.A05(c41681s6);
        C25433BwX c25433BwX = c24030BYdA05.A01;
        c25433BwX.A08 = fbUserSession;
        BitSet bitSet = c24030BYdA05.A02;
        bitSet.set(1);
        c25433BwX.A03 = i2;
        bitSet.set(4);
        c25433BwX.A01 = 2132035670;
        bitSet.set(0);
        c24030BYdA05.A01.A0C = c41681s6.A0E(C25440Bwe.class, "GifPluginComponent", -1640855808);
        c24030BYdA05.A02.set(3);
        c24030BYdA05.A01.A0F = c41681s6.A07(C25440Bwe.class, "GifPluginComponent");
        C89744Gn c89744GnA0E = c41681s6.A0E(C25440Bwe.class, "GifPluginComponent", -1002741508);
        C25433BwX c25433BwX2 = c24030BYdA05.A01;
        c25433BwX2.A0B = c89744GnA0E;
        if (drawable == null) {
            drawable = c99t;
        }
        c25433BwX2.A07 = drawable;
        c25433BwX2.A02 = ((AbstractC88894Cm) c24030BYdA05).A02.A05(C01882._name_removed__res_0x7f19001b);
        c24030BYdA05.A01.A0D = c41681s6.A0E(C25440Bwe.class, "GifPluginComponent", 1980750267);
        c24030BYdA05.A01.A0E = c41681s6.A0E(C25440Bwe.class, "GifPluginComponent", -1274238432);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A1Q(drawable2);
        AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25440Bwe.class, "GifPluginComponent", 2137867948);
        c2ggA05.A2P(i);
        c2ggA05.A17(2132023246);
        c2ggA05.A2T(c41681s6.A0C.getDrawable(C01892.fb_ic_cross_filled_24));
        c2ggA05.A1L(C01882._name_removed__res_0x7f190004);
        C2GF c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        c24030BYdA05.A01.A0A = AbstractC165627oS.A0U(c2gfA0E);
        if (c1gbA0C == null) {
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2P(-7829368);
            c2ggA052.A2S(C01892.fb_ic_magnifying_glass_outline_16);
            c2ggA052.A1L(2132344911);
            c1gbA0C = AbstractC165617oR.A0C(c2ggA052);
        }
        c24030BYdA05.A01.A09 = c1gbA0C.makeShallowCopy();
        C25433BwX c25433BwX3 = c24030BYdA05.A01;
        c25433BwX3.A06 = colorStateList;
        c25433BwX3.A05 = colorStateList2;
        c25433BwX3.A0G = interfaceC30112E8y;
        BitSet bitSet2 = c24030BYdA05.A02;
        bitSet2.set(2);
        AbstractC88894Cm.A04(bitSet2, c24030BYdA05.A03);
        c24030BYdA05.A0D();
        C25433BwX c25433BwX4 = c24030BYdA05.A01;
        C24750yX.A0C(c25433BwX4);
        return c25433BwX4;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25556ByW();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25556ByW c25556ByW = (C25556ByW) abstractC64162vT;
        FbUserSession fbUserSession = this.A06;
        String str = this.A0C;
        InterfaceC22132AgI interfaceC22132AgI = this.A09;
        String str2 = this.A0B;
        ImmutableList immutableList = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22360AkL.A1O(fbUserSession, str);
        HTL htlA0H = AbstractC22355AkG.A0H(152);
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        Context context = c41681s6.A0C;
        c25556ByW.A00 = htlA0H.A1Y(context, fbUserSession, interfaceC22132AgI, immutableList, str, str2, null, AbstractC22360AkL.A02(context), AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36310611298419628L) ? 1 : 0), false);
        c25556ByW.A01 = atomicBoolean;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        ImmutableList immutableList = this.A0A;
        Drawable drawable = this.A04;
        InterfaceC22132AgI interfaceC22132AgI = this.A09;
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolA0g = C18N.A0g();
        return new Object[]{immutableList, drawable, interfaceC22132AgI, numValueOf, null, boolA0g, this.A06, Integer.valueOf(this.A01), boolA0g, this.A02, boolA0g, this.A0B, this.A0C, this.A05, 8, this.A07, null, Boolean.valueOf(this.A0D), this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25440Bwe c25440Bwe = (C25440Bwe) super.makeShallowCopy();
        c25440Bwe.A07 = AbstractC93754aD.A0R(c25440Bwe.A07);
        return c25440Bwe;
    }
}
