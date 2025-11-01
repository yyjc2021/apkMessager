package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25395Bvv extends AbstractC63432tz {
    public static final MigColorScheme A06 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A05;

    public C25395Bvv() {
        super("Interstitial");
        this.A01 = A06;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.56z] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.7iU] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.5DQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.26u, X.4Cm] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass576 anonymousClass576A00;
        ?? A00;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A04;
        CharSequence charSequence2 = this.A03;
        ImmutableList immutableList = this.A02;
        List list = this.A05;
        MigColorScheme migColorScheme = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC93764aE.A0k(2, charSequence, charSequence2, immutableList);
        C24750yX.A0G(migColorScheme, 6);
        ?? A0X = AbstractC22354AkF.A0X(c41681s6);
        C28u c28u = C28u.STRETCH;
        A0X.A2R(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C18O.A13(A0X, enumC45451zD, anonymousClass277);
        if (list != null) {
            C56842ge c56842geA05 = C56832gd.A05(c41681s6);
            c56842geA05.A2T(fbUserSession);
            AbstractC22356AkH.A1M(c56842geA05, null, list);
            c56842geA05.A2W(zA0Q);
            c56842geA05.A2U(migColorScheme);
            c56842geA05.A2R(56.0f);
            c56842geA05.A2P(3.0f);
            AbstractC165617oR.A1J(c56842geA05, EnumC45451zD.A06, AnonymousClass277.LEFT);
            AbstractC165617oR.A1J(c56842geA05, EnumC45451zD.A04, anonymousClass277);
            A0X.A2O(c56842geA05);
        }
        C58H c58hA05 = C58G.A05(c41681s6);
        String string = charSequence.toString();
        C24750yX.A0G(string, 0);
        String string2 = charSequence2.toString();
        C1086058h c1086058h = new C1086058h();
        c1086058h.A02 = 0L;
        c1086058h.A07 = string;
        c1086058h.A01 = 2;
        c1086058h.A08 = zA0Q;
        c1086058h.A05 = string2;
        c1086058h.A00 = 10;
        c1086058h.A06 = null;
        c1086058h.A03 = null;
        c1086058h.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58hA05.A2P(c1086058h);
        A0X.A2O(c58hA05);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C209369xS c209369xS = (C209369xS) c4ggA0e.next();
            EnumC34141dR enumC34141dR = c209369xS.A00;
            if (enumC34141dR == null) {
                anonymousClass576A00 = null;
            } else {
                if (enumC34141dR == EnumC34141dR.A1v) {
                    throw C18N.A0k();
                }
                anonymousClass576A00 = DAC.A00(enumC34141dR, C2JK.SIZE_32, DSI.A01(c209369xS, 85), migColorScheme, c209369xS.A02);
            }
            C58H c58hA052 = C58G.A05(c41681s6);
            DAl dAlA01 = DAl.A01();
            if (c209369xS.A03) {
                String str = c209369xS.A02;
                C24750yX.A0C(str);
                A00 = new C5DQ();
                A00.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                A00 = AbstractC1083856y.A00(c209369xS.A02);
                if (A00 == 0) {
                    throw AnonymousClass001.A0O();
                }
            }
            dAlA01.A01 = A00;
            dAlA01.A05 = anonymousClass576A00;
            dAlA01.A06(C57A.A09.A00(new DRA(c209369xS, 9), null));
            dAlA01.A07 = migColorScheme;
            c58hA052.A2P(dAlA01.A05());
            c58hA052.A1o(c28u);
            A0X.A2P(c58hA052.A2N());
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A15(migColorScheme.AeB());
        AbstractC165617oR.A1B(A0X, enumC45451zD);
        AbstractC22352AkD.A1H(A0X, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, null, this.A03, this.A04, this.A05};
    }
}
