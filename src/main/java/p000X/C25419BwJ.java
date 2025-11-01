package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.rtc.incall.impl.links.errormessage.LinkNotActiveDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.BitSet;

/* renamed from: X.BwJ */
/* loaded from: classes6.dex */
public final class C25419BwJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Cn5 A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A06;
    public static final MigColorScheme A08 = LightColorScheme.A00();
    public static final float A07 = AbstractC22353AkE.A02();

    public C25419BwJ() {
        super("LinkNotActiveDialogLayout");
        this.A04 = A08;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1287015509) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        Cn5 cn5 = ((C25419BwJ) c89744Gn.A00.A01).A03;
        C24750yX.A0G(cn5, 1);
        LinkNotActiveDialogFragment linkNotActiveDialogFragment = cn5.A00;
        DialogC39082Ift dialogC39082Ift = linkNotActiveDialogFragment.A01;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.A04();
        }
        linkNotActiveDialogFragment.A0z();
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A06;
        CharSequence charSequence2 = this.A05;
        int i = this.A00;
        int i2 = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1O(fbUserSession, 1, migColorScheme);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.STRETCH;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A0K();
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, true);
        AbstractC22355AkG.A1Q(c6g4A0O, migColorScheme);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2R(c28u);
        C28u c28u2 = C28u.CENTER;
        c26uA01.A2Q(c28u2);
        c26uA01.A0K();
        c26uA01.A0q(100.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        float f = A07;
        c26uA01.A1t(anonymousClass277, f);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s6);
        c79063luA0f.A2Y(migColorScheme);
        AbstractC22356AkH.A1K(c79063luA0f);
        c79063luA0f.A0H();
        c79063luA0f.A1a(c41681s6.A0E(C25419BwJ.class, "LinkNotActiveDialogLayout", -1287015509));
        c79063luA0f.A1B(1);
        c79063luA0f.A2L(c41681s6.A0P(2132032187));
        c79063luA0f.A28("android.widget.ImageView");
        c26uA01.A2P(c79063luA0f.A2O());
        BYE byeA05 = C25450Bwo.A05(c41681s6);
        byeA05.A01.A04 = fbUserSession;
        byeA05.A02.set(0);
        byeA05.A11(f);
        byeA05.A0a(100.0f);
        C25450Bwo c25450Bwo = byeA05.A01;
        c25450Bwo.A03 = i;
        BitSet bitSet = byeA05.A02;
        bitSet.set(1);
        c25450Bwo.A02 = i2;
        c25450Bwo.A01 = i2;
        AbstractC88894Cm.A00(bitSet, byeA05.A03);
        byeA05.A0D();
        C25450Bwo c25450Bwo2 = byeA05.A01;
        C24750yX.A0C(c25450Bwo2);
        c26uA01.A2P(c25450Bwo2);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2v(false);
        AbstractC22358AkJ.A1S(c2heA0n, charSequence);
        c2heA0n.A2Q();
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c2heA0n.A1t(anonymousClass2772, f);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0K();
        anonymousClass273A012.A2Q(c28u2);
        anonymousClass273A012.A1o(c28u2);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2v(false);
        AbstractC22358AkJ.A1P(c2heA0n2, charSequence2);
        c2heA0n2.A2Q();
        AbstractC22355AkG.A1O(anonymousClass273A012, c2heA0n2);
        AbstractC165617oR.A1H(anonymousClass273A012, EnumC45451zD.A03);
        anonymousClass273A012.A1s(anonymousClass2772, 50.0f);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A014.A0K();
        anonymousClass273A014.A0a(48.0f);
        anonymousClass273A014.A0q(100.0f);
        anonymousClass273A014.A2S(EnumC49622Gn.SPACE_EVENLY);
        anonymousClass273A014.A2R(c28u2);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2L("");
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A2T(c41681s6.A0P(2132032186));
        AbstractC22354AkF.A1H(c22824AsIA05, c41681s6, C25419BwJ.class, "LinkNotActiveDialogLayout", -1287015509);
        anonymousClass273A014.A2P(c22824AsIA05.A2N());
        AbstractC22352AkD.A1K(anonymousClass273A014, anonymousClass273A013);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        AbstractC165617oR.A1H(anonymousClass273A013, enumC45451zD);
        AbstractC165617oR.A1J(anonymousClass273A013, enumC45451zD, anonymousClass2772);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A013);
        c6g4A0O.A2d(c26uA01.A00);
        c6g4A0O.A2c(-16777216);
        c6g4A0O.A2b(0);
        AbstractC165617oR.A1J(c6g4A0O, EnumC45451zD.A05, anonymousClass277);
        c6g4A0O.A2S(26.0f);
        return AbstractC22352AkD.A0S(c6g4A0O.A2N(), anonymousClass273A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A05, this.A06};
    }
}
