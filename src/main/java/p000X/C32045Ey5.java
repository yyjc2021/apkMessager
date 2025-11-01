package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ey5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32045Ey5 extends AbstractC63432tz {
    public static final MigColorScheme A06 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BroadcastFlowMnetItem A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FKH A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36426HSg A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35465Gsm A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C32045Ey5() {
        super("MoreWaysToShareItemComponent");
        this.A05 = A06;
    }

    public static C31863Eug A05(C41681s6 c41681s6) {
        C32045Ey5 c32045Ey5 = new C32045Ey5();
        C31863Eug c31863Eug = new C31863Eug(c32045Ey5, c41681s6, 0, 0);
        c31863Eug.A03 = new String[]{"broadcastFlowEnvironment", "buttonState", "fbUserSession", "model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c31863Eug.A02 = bitSetA1D;
        c31863Eug.A01 = c32045Ey5;
        c31863Eug.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31863Eug;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C35465Gsm c35465Gsm = this.A04;
        InterfaceC36426HSg interfaceC36426HSg = this.A03;
        FKH fkh = this.A02;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A01;
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c35465Gsm, interfaceC36426HSg);
        C24750yX.A0G(migColorScheme, 6);
        if (!(interfaceC36426HSg instanceof C35456Gsa)) {
            return null;
        }
        if (!C18N.A1X(AbstractC165617oR.A0Q(((C31351Sk) C272118f.A01(68201)).A03), 72340937325484208L) && C18N.A1X(C1CO.A08(), 36323002279677653L)) {
            return null;
        }
        C32017Exd c32017Exd = new C32017Exd();
        EuZ euZ = new EuZ(c32017Exd, c41681s6, 0, 0);
        String[] strArr = {"buttonState", "fbUserSession", "model", "montageEnvironment"};
        euZ.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        euZ.A02 = bitSetA1D;
        euZ.A01 = c32017Exd;
        euZ.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32017Exd.A00 = fbUserSession;
        bitSetA1D.set(1);
        c32017Exd.A04 = c35465Gsm;
        bitSetA1D.set(3);
        c32017Exd.A02 = (C35456Gsa) interfaceC36426HSg;
        bitSetA1D.set(2);
        c32017Exd.A01 = broadcastFlowMnetItem;
        c32017Exd.A03 = fkh;
        bitSetA1D.set(0);
        c32017Exd.A05 = migColorScheme;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 4);
        euZ.A0D();
        return euZ.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A05, this.A00, this.A01, this.A03};
    }
}
