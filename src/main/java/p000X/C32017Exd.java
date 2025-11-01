package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exd */
/* loaded from: classes7.dex */
public final class C32017Exd extends AbstractC63432tz {
    public static final MigColorScheme A06 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BroadcastFlowMnetItem A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35456Gsa A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FKH A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36383HQi A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C32017Exd() {
        super("AddToStoryRowComponent");
        this.A05 = A06;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InterfaceC162277iT interfaceC162277iTA00;
        FbUserSession fbUserSession = this.A00;
        InterfaceC36383HQi interfaceC36383HQi = this.A04;
        C35456Gsa c35456Gsa = this.A02;
        FKH fkh = this.A03;
        MigColorScheme migColorScheme = this.A05;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, interfaceC36383HQi, c35456Gsa);
        C24750yX.A0G(migColorScheme, 5);
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -579034293L;
        c1083656wA0c.A08 = c36571hz.A0K(userKeyA0a);
        c1083656wA0c.A08(c41681s6.A0P(2132018009));
        c1083656wA0c.A02 = AbstractC22743Aqr.A00(c41681s6.A0P(2132018010));
        c1083656wA0c.A05(migColorScheme);
        G1S g1s = (G1S) AbstractC272018e.A05(99810);
        C34168GAj c34168GAj = (C34168GAj) AbstractC272018e.A05(99811);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (fkh == FKH.INCOMPLETE) {
            if (ECG.A1a(AbstractC165617oR.A0Q(((C31351Sk) C272118f.A01(68201)).A03), 72340937325811892L)) {
                builder.add((Object) DAC.A00(EnumC34141dR.A3A, C2JK.SIZE_36, new Gw3(interfaceC36383HQi, 11), migColorScheme, c41681s6.A0C.getString(2132027007)));
            }
        }
        if (C18N.A1X(ECG.A0d(68201), 36323002280922847L)) {
            CxC cxC = (CxC) AbstractC272018e.A05(82015);
            if (fkh == FKH.COMPLETE) {
                cxC.A03 = c41681s6.A0P(2132018035);
                cxC.A05 = false;
                cxC.A01 = migColorScheme;
            } else {
                cxC.A03 = c41681s6.A0P(2132017953);
                cxC.A01 = migColorScheme;
                cxC.A00 = new Gw9(1, fbUserSession, broadcastFlowMnetItem, interfaceC36383HQi, c35456Gsa);
            }
            interfaceC162277iTA00 = cxC.A00();
        } else if (fkh == FKH.COMPLETE) {
            String strA0P = c41681s6.A0P(2132018035);
            g1s.A01 = strA0P;
            g1s.A00 = migColorScheme;
            S2B s2b = S2B.A01;
            C5B9 c5b9 = new C5B9();
            c5b9.A02 = strA0P;
            c5b9.A01 = migColorScheme;
            c5b9.A03 = "";
            c5b9.A00 = s2b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC162277iTA00 = c5b9;
        } else {
            c34168GAj.A03 = c41681s6.A0P(2132017953);
            c34168GAj.A01 = migColorScheme;
            c34168GAj.A00 = new Gw9(1, fbUserSession, broadcastFlowMnetItem, interfaceC36383HQi, c35456Gsa);
            interfaceC162277iTA00 = c34168GAj.A00();
        }
        c1083656wA0c.A06(AbstractC22358AkJ.A0r(builder, interfaceC162277iTA00));
        return AbstractC22359AkK.A0R(c41681s6, AbstractC22353AkE.A0W(c1083656wA0c));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A05, this.A00, this.A01, this.A02, this.A04};
    }
}
