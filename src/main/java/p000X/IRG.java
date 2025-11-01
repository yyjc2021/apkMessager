package p000X;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes8.dex */
public final class IRG extends C1H4 {
    public static final long A06 = AbstractC165627oS.A0E();
    public CZP A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public static final IQN A05(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, String str, boolean z) {
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, z ? EnumC40033Iyx.A1T : EnumC40033Iyx.A1U, null);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 0.0f, 1);
        long jA0D = AbstractC165627oS.A0D();
        return new IQN(AbstractC165637oT.A0U(C61682qx.A00(C61682qx.A00(c29xA002, C0RG.A00, 0, jA0D), num, 0, jA0D), str, 0), enumC40032Iyw, null, null, Integer.valueOf(iA03), str, null, 12, true);
    }

    public static final void A06(C41681s6 c41681s6, String str) {
        Object systemService = c41681s6.A0C.getSystemService("accessibility");
        C24750yX.A0K(systemService, C18M.A00(50));
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (AbstractC879047q.A02(accessibilityManager, true)) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
            accessibilityEventObtain.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long j;
        Integer num;
        C41681s6 c41681s6;
        EnumC40032Iyw enumC40032Iyw;
        int i;
        EnumC40032Iyw enumC40032Iyw2;
        int i2;
        EnumC40032Iyw enumC40032Iyw3;
        String strA08;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, c28u, 1));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (this.A04) {
            boolean z = this.A05;
            j = A06;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0B, 0, j);
            C22400Al0 c22400Al0 = new C22400Al0(36, this, c2h4A0V, z);
            num = C0RG.A1G;
            C29X c29xA0T = AbstractC165637oT.A0T(c29xA00, num, c22400Al0);
            c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            if (z) {
                enumC40032Iyw3 = EnumC40032Iyw.A09;
                strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026795);
            } else {
                enumC40032Iyw3 = EnumC40032Iyw.A08;
                strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026794);
            }
            AbstractC165627oS.A1H(A05(c2h4A0V2, enumC40032Iyw3, strA08, true), c41681s6, c2h4A0V2, c2h4A0V, c29xA0T);
        } else {
            boolean z2 = this.A02;
            boolean z3 = this.A01;
            j = A06;
            C29X c29xA002 = C61682qx.A00(null, C0RG.A0B, 0, j);
            C43777Kkz c43777Kkz = new C43777Kkz(2, this, c2h4A0V, z3, z2);
            num = C0RG.A1G;
            C29X c29xA01 = C61692qy.A01(c29xA002, num, c43777Kkz, 2);
            c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            if (z2) {
                enumC40032Iyw = EnumC40032Iyw.A02;
                i = 2132026842;
            } else {
                enumC40032Iyw = EnumC40032Iyw.A03;
                i = 2132026808;
            }
            AbstractC165627oS.A1H(A05(c2h4A0V3, enumC40032Iyw, AbstractC480029j.A08(c2h4A0V3, i), z3), c41681s6, c2h4A0V3, c2h4A0V, c29xA01);
        }
        boolean z4 = this.A03;
        boolean z5 = this.A01;
        C29X c29xA012 = C61692qy.A01(null, num, new C43777Kkz(3, this, c2h4A0V, z5, z4), 2);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
        if (z4) {
            enumC40032Iyw2 = EnumC40032Iyw.A2H;
            i2 = 2132026841;
        } else {
            enumC40032Iyw2 = EnumC40032Iyw.A2G;
            i2 = 2132026807;
        }
        AbstractC165627oS.A1H(A05(c2h4A0V4, enumC40032Iyw2, AbstractC480029j.A08(c2h4A0V4, i2), z5), c41681s6, c2h4A0V4, c2h4A0V, c29xA012);
        C29X c29xA013 = C61692qy.A01(C61682qx.A00(null, C0RG.A09, 0, j), num, C43982KoZ.A00(this, 25), 2);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
        AbstractC165627oS.A1H(A05(c2h4A0V5, EnumC40032Iyw.A0T, AbstractC480029j.A08(c2h4A0V5, 2132026840), true), c41681s6, c2h4A0V5, c2h4A0V, c29xA013);
        return C2H5.A0W(c41681s62, c2h4A0V, c29xA0d);
    }
}
