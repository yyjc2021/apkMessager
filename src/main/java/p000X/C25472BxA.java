package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.composer.emoji.event.SelectedEmojiPageChanged;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.EnumSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxA */
/* loaded from: classes6.dex */
public final class C25472BxA extends AbstractC63432tz {
    public static final EnumSet A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC77103i2 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70D A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumSet A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(EnumC681738u.class);
        C24750yX.A0C(enumSetAllOf);
        A0A = enumSetAllOf;
    }

    public C25472BxA() {
        super("ComposerEmojiViewPagerComponent");
        this.A07 = A0A;
        this.A00 = -16776961;
        this.A01 = 0;
        this.A02 = -1;
    }

    public static C24050BYx A05(C41681s6 c41681s6) {
        C25472BxA c25472BxA = new C25472BxA();
        C24050BYx c24050BYx = new C24050BYx(c25472BxA, c41681s6, 0, 0);
        c24050BYx.A03 = new String[]{"emojiLayout", "emojiUtil", "isHotLikeEnabled"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24050BYx.A02 = bitSetA1D;
        c24050BYx.A01 = c25472BxA;
        c24050BYx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24050BYx;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        switch (c89744Gn.A01) {
            case -1120053461:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                int i = ((C27076CoT) obj).A00;
                C1GB c1gbA0M = AbstractC22356AkH.A0M(c41681s6);
                if (c1gbA0M != null && (c89744Gn4 = ((C25472BxA) c1gbA0M).A03) != null) {
                    SelectedEmojiPageChanged selectedEmojiPageChanged = new SelectedEmojiPageChanged();
                    selectedEmojiPageChanged.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn4, selectedEmojiPageChanged);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 239582340:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                EmojiSet emojiSet = (EmojiSet) ((C27075CoS) obj).A00;
                C25472BxA c25472BxA = (C25472BxA) c4aq;
                InterfaceC77103i2 interfaceC77103i2 = c25472BxA.A04;
                boolean z = c25472BxA.A08;
                int i2 = c25472BxA.A02;
                Integer num = c25472BxA.A06;
                String strA0O = c41681s62.A0O();
                CXz cXz = new CXz();
                cXz.A00 = strA0O;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC44603KzN interfaceC44603KzNACS = (InterfaceC44603KzN) c41681s62.A0N(cXz, strA0O, 0);
                if (interfaceC44603KzNACS == null) {
                    C59F c59f = new C59F();
                    c59f.A01 = AbstractC22358AkJ.A04(c41681s62.A0C) == 2 ? 15 : 7;
                    interfaceC44603KzNACS = c59f.ACS();
                    c41681s62.A0U(cXz, interfaceC44603KzNACS, strA0O, 0);
                }
                C18O.A1P(interfaceC77103i2, 1, emojiSet);
                Context context = c41681s62.A0C;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
                C2IM c2imA05 = C2IK.A05(c41681s62, 0);
                c2imA05.A0G();
                c2imA05.A2W();
                c2imA05.A2r(2132035669);
                c2imA05.A2o(AbstractC22353AkE.A03(context, EnumC41571rt.A0e));
                c2imA05.A2t(C01882._name_removed__res_0x7f190031);
                c2imA05.A0T();
                c2imA05.A31(EnumC49722Gy.A03);
                C2IK c2ikA2N = c2imA05.A2N();
                AbstractC22352AkD.A1I(c41681s62);
                C25620BzY c25620BzY = new C25620BzY();
                c25620BzY.A01 = fbUserSessionA0G;
                c25620BzY.A03 = interfaceC77103i2;
                c25620BzY.A05 = emojiSet.A03.A01;
                c25620BzY.A06 = z;
                c25620BzY.A00 = i2;
                c25620BzY.A04 = num;
                C1GB c1gb = c41681s62.A02;
                if (c1gb == null || (c89744Gn2 = ((C25472BxA) c1gb).A03) == null) {
                    throw AnonymousClass001.A0O();
                }
                c25620BzY.A02 = c89744Gn2;
                C29Y c29y = C29X.A02;
                C29X c29xA0f = AbstractC22362AkN.A0f(null, C0RG.A00, 0);
                C24658BjL c24658BjL = new C24658BjL();
                c24658BjL.A04 = c25620BzY;
                c24658BjL.A02 = c2ikA2N;
                c24658BjL.A05 = interfaceC44603KzNACS;
                c24658BjL.A00 = 2063597567;
                c24658BjL.A01 = -1;
                c24658BjL.A03 = c29xA0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24658BjL;
            case 1979419168:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                int i3 = ((C27076CoT) obj).A00;
                C24750yX.A0G(c41681s63, 0);
                C1GB c1gb2 = c41681s63.A02;
                if (c1gb2 != null && (c89744Gn3 = ((C25472BxA) c1gb2).A03) != null) {
                    SelectedEmojiPageChanged selectedEmojiPageChanged2 = new SelectedEmojiPageChanged();
                    selectedEmojiPageChanged2.A00 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn3, selectedEmojiPageChanged2);
                }
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s63, -892020616, "view_pager_key");
                if (eventTrigger != null) {
                    C27076CoT c27076CoT = new C27076CoT();
                    c27076CoT.A00 = i3;
                    AbstractC22352AkD.A1J(eventTrigger, c27076CoT);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C70D c70d = this.A05;
        EnumSet enumSet = this.A07;
        boolean z = this.A09;
        int i = this.A01;
        int i2 = this.A00;
        Integer num = this.A06;
        String strA0O = c41681s6.A0O();
        CY0 cy0 = new CY0();
        cy0.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44603KzN interfaceC44603KzN = (InterfaceC44603KzN) c41681s6.A0N(cy0, strA0O, 1);
        if (interfaceC44603KzN == null) {
            interfaceC44603KzN = null;
            c41681s6.A0U(cy0, null, strA0O, 1);
        }
        C89744Gn c89744Gn = null;
        C24750yX.A0H(c70d, 1, enumSet);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        String strA0P = c41681s6.A0P(2132019059);
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null) {
            c89744Gn = ((C25472BxA) c1gb).A03;
        }
        ImmutableList immutableList = c70d.A01;
        C24750yX.A0C(immutableList);
        int i3 = c70d.A00;
        C89744Gn c89744GnA0E = c41681s6.A0E(C25472BxA.class, "ComposerEmojiViewPagerComponent", 1979419168);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0e(C0RG.A0C, 1)), C0RG.A00, 0);
        C24750yX.A0G(fbUserSessionA09, 1);
        C24839BmG c24839BmG = new C24839BmG();
        c24839BmG.A04 = fbUserSessionA09;
        c24839BmG.A0C = z;
        c24839BmG.A0B = enumSet;
        c24839BmG.A03 = i3;
        c24839BmG.A08 = immutableList;
        c24839BmG.A02 = i2;
        c24839BmG.A01 = i;
        c24839BmG.A00 = -3355444;
        c24839BmG.A0A = strA0P;
        c24839BmG.A09 = num;
        c24839BmG.A05 = c89744Gn;
        c24839BmG.A06 = c89744GnA0E;
        c24839BmG.A07 = c29xA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BZ2 bz2A06 = C25500Bxc.A06(c41681s6);
        C25500Bxc c25500Bxc = bz2A06.A01;
        c25500Bxc.A00 = i3;
        c25500Bxc.A08 = immutableList;
        bz2A06.A02.set(0);
        c25500Bxc.A01 = AbstractC165627oS.A0U(z ? c24839BmG : null);
        bz2A06.A01.A02 = AbstractC165627oS.A0U(z ? null : c24839BmG);
        bz2A06.A29("view_pager_key");
        if (interfaceC44603KzN != null) {
            bz2A06.A01.A07 = interfaceC44603KzN;
        }
        bz2A06.A01.A04 = c41681s6.A0D(C25472BxA.class, "ComposerEmojiViewPagerComponent", 239582340);
        bz2A06.A01.A05 = c41681s6.A0E(C25472BxA.class, "ComposerEmojiViewPagerComponent", -1120053461);
        bz2A06.A0K();
        C25500Bxc c25500BxcA2N = bz2A06.A2N();
        C24750yX.A0C(c25500BxcA2N);
        return c25500BxcA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, -3355444, this.A05, this.A07, this.A04, Integer.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), Boolean.valueOf(this.A08), C18N.A0g(), null, null, Boolean.valueOf(this.A09), Integer.valueOf(this.A02)};
    }
}
