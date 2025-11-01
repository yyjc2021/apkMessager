package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuHandleBarRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSendMessageRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Art */
/* loaded from: classes6.dex */
public final class C22801Art extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC77883jb A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C136926bK A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PlatformMenuHandleBarRow A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PlatformMenuSendMessageRow A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22802Aru A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    public C22801Art() {
        super("PlatformMenuRootComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A08;
        C136926bK c136926bK = this.A03;
        EnumC77883jb enumC77883jb = this.A02;
        MigColorScheme migColorScheme = this.A07;
        C22802Aru c22802Aru = this.A06;
        C52082Sn c52082Sn = this.A01;
        PlatformMenuHandleBarRow platformMenuHandleBarRow = this.A04;
        PlatformMenuSendMessageRow platformMenuSendMessageRow = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22363AkO.A1V(immutableList, c136926bK, enumC77883jb, migColorScheme, c22802Aru);
        C24750yX.A0G(c52082Sn, 7);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A1T(new C22796Aro(c41681s6, 0));
        c26uA00.A2G(zA0Q);
        c26uA00.A2F(zA0Q);
        if (!C0BV.A01(migColorScheme.BHB())) {
            c26uA00.A0l(10.0f);
        }
        C1287564u c1287564u = new C1287564u(c41681s6);
        c1287564u.A03(20.0f, 0);
        c1287564u.A03(20.0f, zA0Q ? 1 : 0);
        c1287564u.A03(0.0f, 3);
        c1287564u.A03(0.0f, 2);
        c26uA00.A1U(c1287564u.A01());
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A0K();
        AbstractC22353AkE.A1G(c26uA002, migColorScheme);
        c26uA002.A2E(zA0Q);
        c26uA00.A0K();
        c26uA00.A15(C0BV.A01(migColorScheme.BHB()) ? migColorScheme.Ap2() : migColorScheme.BHB());
        c26uA00.A0s(2.0f);
        c26uA00.A2P(platformMenuHandleBarRow != null ? new C22811As5(migColorScheme) : null);
        c26uA00.A2P(platformMenuSendMessageRow != null ? new C22809As3(fbUserSession, c136926bK, migColorScheme) : null);
        if (enumC77883jb == EnumC77883jb.A02) {
            Preconditions.checkArgument(AbstractC93754aD.A1R(immutableList.size()));
            Preconditions.checkArgument(immutableList.get(0) instanceof PlatformMenuOptionsRow);
            E e = immutableList.get(0);
            C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow");
            PlatformMenuOptionsRow platformMenuOptionsRow = (PlatformMenuOptionsRow) e;
            C26u c26uA003 = C26D.A00(c41681s6);
            c26uA003.A2U();
            c26uA003.A2V();
            c26uA003.A1t(AnonymousClass277.ALL, 8.0f);
            String str = platformMenuOptionsRow.A00.A0I;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            DS3 ds3 = new DS3(platformMenuOptionsRow, c136926bK, 19);
            C24490Bgd c24490Bgd = new C24490Bgd();
            c24490Bgd.A03 = str;
            c24490Bgd.A02 = migColorScheme;
            c24490Bgd.A00 = fbUserSession;
            c24490Bgd.A04 = true;
            c24490Bgd.A01 = ds3;
            c1gbA2N = AbstractC165617oR.A0G(c26uA003, c24490Bgd);
        } else {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            c2SdA05.A2a(zA0Q);
            c2SdA05.A0K();
            c2SdA05.A2X(c52082Sn);
            AbstractC22352AkD.A1I(c41681s6);
            C22810As4 c22810As4 = new C22810As4();
            c22810As4.A00 = fbUserSession;
            c22810As4.A04 = immutableList;
            c22810As4.A01 = c136926bK;
            c22810As4.A02 = c22802Aru;
            c22810As4.A03 = migColorScheme;
            AbstractC22358AkJ.A1K(c22810As4, c2SdA05, 0);
            c1gbA2N = c2SdA05.A2N();
        }
        c26uA00.A2P(c1gbA2N);
        c26uA002.A2O(c26uA00);
        return c26uA002.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A00, this.A06, this.A03, this.A04, this.A08, this.A05, this.A01, this.A02};
    }
}
