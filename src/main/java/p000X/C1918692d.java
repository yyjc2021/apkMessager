package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.92d */
/* loaded from: classes5.dex */
public final class C1918692d extends AD0 implements InterfaceC22106Afo {
    public final C273418w A00 = C273318u.A00(66848);
    public final C273418w A01 = C273318u.A00(132786);

    @NeverInline
    public C1918692d() {
    }

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "coplay";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C196599Od c196599Od = new C196599Od(context, null);
        AbstractC272018e.A05(69222);
        String strA01 = C8J1.A01(c196599Od);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(c196599Od, "CoplayDrawerPluginView");
        Context context2 = c196599Od.getContext();
        C24750yX.A0J(fbUserSessionA01, context2);
        C197359Ri c197359Ri = new C197359Ri(strA01);
        c197359Ri.A01 = fbUserSessionA01;
        c197359Ri.A00 = context2;
        c197359Ri.A0D = new AtomicBoolean(false);
        c197359Ri.A05 = C273318u.A00(69220);
        c197359Ri.A02 = AbstractC93734aB.A0W();
        c197359Ri.A03 = C273318u.A01(context2, 83310);
        c197359Ri.A07 = (C8IE) C1C7.A02(null, fbUserSessionA01, 67894);
        c197359Ri.A04 = C273318u.A00(66760);
        c197359Ri.A06 = AbstractC165607oQ.A0K();
        c197359Ri.A0A = new C9RB(c197359Ri, 0);
        c197359Ri.A08 = new C21177ABh(c197359Ri);
        c197359Ri.A09 = new C208719vt(c197359Ri);
        c197359Ri.A0B = new C9RI(c197359Ri, 0);
        c197359Ri.A0C = new AD8(c197359Ri);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196599Od.A01 = c197359Ri;
        C41681s6 c41681s6 = ((LithoView) c196599Od).A0A;
        if (c41681s6 != null) {
            AbstractC165627oS.A1J(new AnonymousClass209(c41681s6), c196599Od, false);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196599Od;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C273418w.A09(this.A01), 36317474656236101L)) {
            boolean zA00 = ((C8IE) C1C7.A05(fbUserSession, 67894)).A00();
            C29931Lm c29931Lm = new C29931Lm(fbUserSession, 65974);
            if (zA00 && ((C8II) c29931Lm.get()).A06.size() > 1) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return CLC.A04 == ((C8II) C1C7.A05(fbUserSession, 65974)).A01();
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 11;
    }
}
