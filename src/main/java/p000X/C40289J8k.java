package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* renamed from: X.J8k */
/* loaded from: classes8.dex */
public final class C40289J8k {
    public C40964JZt A00;
    public InterfaceC44243KtP A01;
    public InterfaceC44244KtQ A02;
    public C1GB A03;
    public C41681s6 A04;
    public Integer A05;
    public Long A06;

    public final void A00() {
        C40964JZt c40964JZt = this.A00;
        if (c40964JZt.A0A) {
            c40964JZt.A00();
        }
    }

    public final void A01() {
        C41681s6 c41681s6 = this.A04;
        C1GB c1gb = this.A03;
        C24750yX.A0G(c41681s6, 1);
        Context context = c41681s6.A0C;
        C37295Hmh c37295Hmh = new C37295Hmh(context, null);
        LithoView lithoView = new LithoView(c41681s6);
        c37295Hmh.A00 = lithoView;
        AbstractC165627oS.A1J(ComponentTree.A01(c1gb, c41681s6), lithoView, false);
        c37295Hmh.addView(lithoView);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zA00 = AbstractC879047q.A00(c37295Hmh.getContext());
        C40964JZt c40964JZt = this.A00;
        if (zA00) {
            c40964JZt.A00 = C0RG.A00.intValue() != 0 ? 5000 : 0;
            Long l = this.A06;
            AbstractC49542Gf.A05(c37295Hmh, l != null ? l.longValue() : 500L);
        } else {
            C24750yX.A0C(context);
            int iMax = C0RG.A01.intValue() != 0 ? 5000 : 0;
            C40168J3h c40168J3h = (C40168J3h) AbstractC29061Hl.A06(C18P.A0K(), 115142);
            String strBGH = C273418w.A0B(c40168J3h.A01).BGH(C28061Ce.A01.A03(C28081Cg.A02(AbstractC28041Cc.A0C, "usf/").A06(C24750yX.A04("NOTIFICATION_TIMING")), ((FbUserSessionImpl) c40168J3h.A00).A00));
            if (strBGH != null) {
                iMax = Math.max(iMax, Integer.parseInt(strBGH));
            }
            c40964JZt.A00 = iMax;
        }
        c40964JZt.A02(c37295Hmh);
        c40964JZt.A02 = this.A01;
        c40964JZt.A03 = this.A02;
        Integer num = this.A05;
        if (num == null) {
            num = C0RG.A00;
        }
        c40964JZt.A04 = num;
        c40964JZt.A01();
        if (C18N.A1X(C41868Jqo.A00(), 72341886514962281L)) {
            AbstractC41812Jo5.A02(c37295Hmh, C0RG.A02);
        }
    }
}
