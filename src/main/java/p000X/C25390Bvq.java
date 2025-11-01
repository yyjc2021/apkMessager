package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvq */
/* loaded from: classes6.dex */
public final class C25390Bvq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25390Bvq() {
        super("LandingPageTitlebarComponent");
    }

    public static BX8 A05(C41681s6 c41681s6) {
        C25390Bvq c25390Bvq = new C25390Bvq();
        BX8 bx8 = new BX8(c25390Bvq, c41681s6, 0, 0);
        bx8.A03 = new String[]{"backButtonClickListener", "colorScheme", "displayName", "fbUserSession", "showFullTitlebar"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bx8.A02 = bitSetA1D;
        bx8.A01 = c25390Bvq;
        bx8.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bx8;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass273 anonymousClass273A00;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        S2B s2b = this.A01;
        boolean z = this.A04;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0I(c41681s6, fbUserSession);
        C18O.A1N(s2b, 3, migColorScheme);
        C273418w c273418wA00 = C273318u.A00(82451);
        if (z) {
            anonymousClass273A00 = AbstractC474926y.A01(c41681s6, null);
            EnumC34121dP enumC34121dP = EnumC34121dP.A02;
            InterfaceC36401HRb interfaceC36401HRb = InterfaceC36401HRb.A01;
            C29Y c29y = C29X.A02;
            anonymousClass273A00.A2P(new C25126Bqt(AbstractC165637oT.A0P(null, C0RG.A00, 0), migColorScheme, EnumC93924aW.A02, enumC34121dP, interfaceC36401HRb, null, str, null, 0, true, true, false, false));
        } else {
            C26772CjJ c26772CjJ = (C26772CjJ) C273418w.A0D(c273418wA00);
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A0a(56.0f);
            anonymousClass273A00.A1t(AnonymousClass277.LEFT, 4.0f);
            anonymousClass273A00.A2U();
            C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
            c94034ahA05.A2T(migColorScheme);
            c94034ahA05.A2P(48.0f);
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(c26772CjJ.A00);
            EnumC34121dP enumC34121dP2 = EnumC34121dP.A02;
            AbstractC22353AkE.A1F(enumC34121dP2.iconName, c45761zkA0D, c94034ahA05);
            c94034ahA05.A2L(c41681s6.A0C.getString(enumC34121dP2.contentDescriptionResId));
            c94034ahA05.A2R(migColorScheme.BOc());
            c94034ahA05.A0I();
            c94034ahA05.A2S(s2b);
            c94034ahA05.A01.A0A = true;
            anonymousClass273A00.A2O(c94034ahA05);
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A03, this.A00, Boolean.valueOf(this.A04)};
    }
}
