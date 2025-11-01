package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchOnRanQueryEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchStartedEvent;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvT */
/* loaded from: classes6.dex */
public final class C25367BvT extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;
    public C89744Gn A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22132AgI A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    public C25367BvT() {
        super("StickersContentSearchComponent");
        this.A09 = "AGE_APPROPRIATE";
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        ComposerEvent composerEvent;
        ComposerEvent anonymousClass755;
        switch (c89744Gn.A01) {
            case -1341831205:
                C1GB c1gbA0M = AbstractC22356AkH.A0M(c89744Gn.A00.A00);
                if (c1gbA0M != null && (c89744Gn2 = ((C25367BvT) c1gbA0M).A06) != null) {
                    anonymousClass755 = DeactivateAllEvent.A03;
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    break;
                }
                break;
            case -1274238432:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                C24750yX.A0I(c41681s6, ((C27064CoF) obj).A00);
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn2 = ((C25367BvT) c1gb).A06) != null) {
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 0);
                    ContentSearchOnRanQueryEvent contentSearchOnRanQueryEvent = new ContentSearchOnRanQueryEvent();
                    contentSearchOnRanQueryEvent.A00 = num;
                    composerEvent = contentSearchOnRanQueryEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass755 = composerEvent;
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    break;
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 378110312:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                String str = ((C27484Cvt) obj).A01;
                AtomicBoolean atomicBoolean = ((C25543ByJ) AbstractC165617oR.A0K(c41681s62)).A00;
                C24750yX.A0H(str, 1, atomicBoolean);
                if (atomicBoolean.get() && str.length() > 0) {
                    atomicBoolean.set(false);
                    C1GB c1gb2 = c41681s62.A02;
                    if (c1gb2 != null && (c89744Gn2 = ((C25367BvT) c1gb2).A06) != null) {
                        Integer num2 = C0RG.A00;
                        C24750yX.A0G(num2, 0);
                        ContentSearchStartedEvent contentSearchStartedEvent = new ContentSearchStartedEvent();
                        contentSearchStartedEvent.A00 = num2;
                        composerEvent = contentSearchStartedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass755 = composerEvent;
                        C170877yM.A00(c89744Gn2, anonymousClass755);
                        break;
                    }
                } else if (!atomicBoolean.get() && str.length() == 0) {
                    atomicBoolean.set(true);
                    break;
                }
                break;
            case 475144985:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                InterfaceC30059E6w interfaceC30059E6w = ((C27061CoC) obj).A00;
                C24750yX.A0I(c41681s63, interfaceC30059E6w);
                if (!(interfaceC30059E6w instanceof C42700KHs)) {
                    C18960nH.A0G("StickersContentSearchComponent", "Stickers content search expected a MessengerExternalMediaSticker but got a different MessengerExternalMedia.");
                }
                Sticker sticker = ((C42700KHs) interfaceC30059E6w).A00;
                C24750yX.A0C(sticker);
                C1GB c1gb3 = c41681s63.A02;
                if (c1gb3 != null && (c89744Gn2 = ((C25367BvT) c1gb3).A06) != null) {
                    StickerClickEvent stickerClickEvent = new StickerClickEvent();
                    stickerClickEvent.A00 = sticker;
                    composerEvent = stickerClickEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass755 = composerEvent;
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    break;
                }
                break;
            case 1980750267:
                C27319CsZ c27319CsZ = (C27319CsZ) obj;
                C41681s6 c41681s64 = c89744Gn.A00.A00;
                boolean z = c27319CsZ.A04;
                String str2 = (String) c27319CsZ.A01;
                Throwable th = c27319CsZ.A03;
                ImmutableList immutableList = c27319CsZ.A00;
                String str3 = c27319CsZ.A02;
                AbstractC93754aD.A1K(c41681s64, str2);
                C1GB c1gb4 = c41681s64.A02;
                if (c1gb4 != null && (c89744Gn2 = ((C25367BvT) c1gb4).A06) != null) {
                    int iA04 = AbstractC22359AkK.A04(immutableList);
                    Integer num3 = C0RG.A00;
                    C2N6.A07(num3, "event");
                    if (str3 == null) {
                        str3 = "";
                    }
                    anonymousClass755 = new AnonymousClass755(immutableList, num3, str2, str3, th, iA04, z);
                    C170877yM.A00(c89744Gn2, anonymousClass755);
                    break;
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A04;
        InterfaceC22132AgI interfaceC22132AgI = this.A07;
        String str = this.A08;
        int i = this.A00;
        Drawable drawable = this.A03;
        C1GB c1gbA0E = this.A05;
        String str2 = this.A09;
        ColorStateList colorStateList = this.A02;
        ColorStateList colorStateList2 = this.A01;
        String strA0O = c41681s6.A0O();
        CYG cyg = new CYG();
        cyg.A01 = strA0O;
        cyg.A00 = 8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable c99t = (Drawable) c41681s6.A0N(cyg, strA0O, 0);
        if (c99t == null) {
            Context contextA00 = C41681s6.A00(c41681s6);
            c99t = new C99T(contextA00, 8.0f, AbstractC22353AkE.A03(contextA00, EnumC41571rt.A0K));
            c41681s6.A0U(cyg, c99t, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str2, 8);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(728);
        C24030BYd c24030BYdA05 = C25433BwX.A05(c41681s6);
        C25433BwX c25433BwX = c24030BYdA05.A01;
        c25433BwX.A08 = fbUserSession;
        BitSet bitSet = c24030BYdA05.A02;
        bitSet.set(1);
        c25433BwX.A01 = 2132035673;
        bitSet.set(0);
        c25433BwX.A0H = str;
        Context context = c41681s6.A0C;
        int iA02 = AbstractC22360AkL.A02(context);
        AbstractC272018e.A0F(c4mp);
        try {
            AK3 ak3 = new AK3();
            ak3.A06 = (String) AbstractC272018e.A05(82463);
            C271918d c271918dA00 = C271918d.A00(65536);
            ak3.A04 = new C1726984r();
            ak3.A01 = context;
            ak3.A02 = fbUserSession;
            ak3.A00 = iA02;
            ak3.A05 = str2;
            if (interfaceC22132AgI == null) {
                interfaceC22132AgI = (InterfaceC22132AgI) c271918dA00.get();
            }
            ak3.A03 = interfaceC22132AgI;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c24030BYdA05.A01.A0G = ak3;
            c24030BYdA05.A02.set(2);
            c24030BYdA05.A01.A0C = c41681s6.A0E(C25367BvT.class, "StickersContentSearchComponent", 475144985);
            c24030BYdA05.A02.set(3);
            c24030BYdA05.A01.A0D = c41681s6.A0E(C25367BvT.class, "StickersContentSearchComponent", 1980750267);
            c24030BYdA05.A01.A0E = c41681s6.A0E(C25367BvT.class, "StickersContentSearchComponent", -1274238432);
            C89744Gn c89744GnA07 = c41681s6.A07(C25367BvT.class, "StickersContentSearchComponent");
            C25433BwX c25433BwX2 = c24030BYdA05.A01;
            c25433BwX2.A0F = c89744GnA07;
            if (drawable == null) {
                drawable = c99t;
            }
            c25433BwX2.A07 = drawable;
            c24030BYdA05.A0T();
            c25433BwX2.A02 = ((AbstractC88894Cm) c24030BYdA05).A02.A05(C01882._name_removed__res_0x7f19001b);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25367BvT.class, "StickersContentSearchComponent", -1341831205);
            c2ggA05.A2P(i);
            c2ggA05.A17(2132035672);
            c2ggA05.A1L(C01882._name_removed__res_0x7f190004);
            c2ggA05.A2T(context.getDrawable(C01892.fb_ic_cross_filled_24));
            C2GF c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
            c24030BYdA05.A01.A0A = AbstractC165627oS.A0U(c2gfA0E);
            if (c1gbA0E == null) {
                C2GG c2ggA052 = C2GF.A05(c41681s6);
                c2ggA052.A2P(-7829368);
                c2ggA052.A2S(C01892.fb_ic_magnifying_glass_outline_16);
                c2ggA052.A1L(2132344911);
                c1gbA0E = AbstractC22352AkD.A0E(c2ggA052);
                C24750yX.A0C(c1gbA0E);
            }
            c24030BYdA05.A01.A09 = AbstractC165627oS.A0U(c1gbA0E);
            C25433BwX c25433BwX3 = c24030BYdA05.A01;
            c25433BwX3.A06 = colorStateList;
            c25433BwX3.A05 = colorStateList2;
            c25433BwX3.A03 = 2132035674;
            BitSet bitSet2 = c24030BYdA05.A02;
            bitSet2.set(4);
            AbstractC88894Cm.A04(bitSet2, c24030BYdA05.A03);
            c24030BYdA05.A0D();
            C25433BwX c25433BwX4 = c24030BYdA05.A01;
            C24750yX.A0C(c25433BwX4);
            return c25433BwX4;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25543ByJ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25543ByJ) abstractC64162vT).A00 = new AtomicBoolean(true);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, Integer.valueOf(this.A00), this.A04, this.A01, this.A08, this.A09, this.A03, 8, this.A05, null, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25367BvT c25367BvT = (C25367BvT) super.makeShallowCopy();
        c25367BvT.A05 = AbstractC93754aD.A0R(c25367BvT.A05);
        return c25367BvT;
    }
}
