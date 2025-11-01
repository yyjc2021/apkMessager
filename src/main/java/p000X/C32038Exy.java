package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32038Exy extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;
    public C52052Sj A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HRK A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36379HQe A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34175GAv A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0C;

    public C32038Exy() {
        super("PreJoinLobbyLayout");
    }

    public static C31876Eut A05(C41681s6 c41681s6) {
        C32038Exy c32038Exy = new C32038Exy();
        C31876Eut c31876Eut = new C31876Eut(c32038Exy, c41681s6, 0, 0);
        c31876Eut.A03 = new String[]{"actionButtonComponent", "audienceComponent", "backClickedListener", "colorScheme", "dataViewModel", "leaveClickedListener", "microphoneToggleClickedListener", "openReportDialogClickedListener", "privacyDisclosureClickListener", "userSession", "videoControlsListener", "videoSettings"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        c31876Eut.A02 = bitSetA1D;
        c31876Eut.A01 = c32038Exy;
        c31876Eut.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31876Eut;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32077Eyb c32077Eyb = (C32077Eyb) AbstractC165617oR.A0K(c41681s6);
        HRK hrk = this.A04;
        InterfaceC36379HQe interfaceC36379HQe = this.A05;
        C34175GAv c34175GAv = this.A06;
        S2B s2b = this.A07;
        S2B s2b2 = this.A08;
        S2B s2b3 = this.A09;
        S2B s2b4 = this.A0A;
        S2B s2b5 = this.A0B;
        MigColorScheme migColorScheme = this.A0C;
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A02;
        C1GB c1gb2 = this.A01;
        boolean z = c32077Eyb.A00;
        AbstractC165637oT.A1P(hrk, interfaceC36379HQe, s2b);
        C24750yX.A0G(s2b2, 5);
        C24750yX.A0G(s2b5, 8);
        C24750yX.A0G(migColorScheme, 9);
        C24750yX.A0G(fbUserSession, 10);
        if (z) {
            C26u c26uA00 = C26D.A00(c41681s6);
            C33876FxQ c33876FxQ = new C33876FxQ(c41681s6);
            ImmutableList immutableListAXQ = hrk.AXQ();
            if (immutableListAXQ == null) {
                immutableListAXQ = C18N.A0c();
            }
            EvY evY = new EvY();
            evY.A02 = migColorScheme;
            evY.A03 = immutableListAXQ;
            evY.A01 = c33876FxQ;
            evY.A00 = fbUserSession;
            return AbstractC165617oR.A0G(c26uA00, evY);
        }
        C32002ExO c32002ExO = new C32002ExO();
        C31845EuK c31845EuK = new C31845EuK(c32002ExO, c41681s6, 0, 0);
        c31845EuK.A03 = new String[]{"actionButtonComponent", "audienceComponent", "colorScheme", "dataViewModel", "fbUserSession", "leaveClickedListener", "microphoneToggleClickedListener", "openReportDialogClickedListener", "privacyDisclosureClickListener", "videoControlsListener", "videoSettings"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(11);
        c31845EuK.A02 = bitSetA1D;
        c31845EuK.A01 = c32002ExO;
        c31845EuK.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32002ExO.A00 = fbUserSession;
        bitSetA1D.set(4);
        c32002ExO.A03 = hrk;
        bitSetA1D.set(3);
        c32002ExO.A04 = interfaceC36379HQe;
        bitSetA1D.set(10);
        c32002ExO.A05 = c34175GAv;
        bitSetA1D.set(9);
        c32002ExO.A07 = s2b3;
        bitSetA1D.set(6);
        c32002ExO.A06 = s2b2;
        bitSetA1D.set(5);
        c32002ExO.A09 = s2b5;
        bitSetA1D.set(8);
        c32002ExO.A08 = s2b4;
        bitSetA1D.set(7);
        c32002ExO.A0A = migColorScheme;
        bitSetA1D.set(2);
        c32002ExO.A02 = AbstractC165627oS.A0U(c1gb);
        c31845EuK.A02.set(1);
        c31845EuK.A01.A01 = AbstractC165627oS.A0U(c1gb2);
        BitSet bitSet = c31845EuK.A02;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c31845EuK.A03, 11);
        c31845EuK.A0D();
        C32002ExO c32002ExO2 = c31845EuK.A01;
        C24750yX.A0C(c32002ExO2);
        return c32002ExO2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32077Eyb();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 1162665647) {
            C41681s6 c41681s6 = c52052Sj.A00;
            boolean z = ((C33875FxP) obj).A00;
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, z), AbstractC22351AkC.A00(773));
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A03;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32077Eyb) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A07, this.A0C, this.A04, this.A08, this.A09, this.A0A, this.A0B, this.A00, this.A06, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C32038Exy c32038Exy = (C32038Exy) super.makeShallowCopy();
        C1GB c1gb = c32038Exy.A01;
        c32038Exy.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c32038Exy.A02;
        c32038Exy.A02 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c32038Exy;
    }
}
