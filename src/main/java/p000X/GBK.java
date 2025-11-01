package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GBK {
    public Context A00;
    public FbUserSession A01;
    public C49Y A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public String A06;
    public boolean A07;

    public static final void A00(GBK gbk) {
        if (C273418w.A0D(gbk.A04) != null) {
            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(gbk.A04);
            C24750yX.A0F(scheduledExecutorServiceA0z);
            scheduledExecutorServiceA0z.schedule(new RunnableC36006HBa(gbk), 2000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FGQ fgq) {
        boolean z;
        fgq.BiQ("start_config_start");
        FbUserSession fbUserSession = this.A01;
        if (((FbUserSessionImpl) fbUserSession).A04 || !AbstractC59312mB.A04.A02(fbUserSession)) {
            fgq.BiQ("is_logged_out");
            fgq.ARE("start_config_fail");
            return;
        }
        synchronized (this) {
            if (this.A07) {
                fgq.BiQ("already_running");
                fgq.ARE("start_config_fail");
                return;
            }
            this.A07 = true;
            if (C24750yX.areEqual(this.A06, "") || C24750yX.areEqual(this.A06, "-1") || C24750yX.areEqual(((C36881iW) C273418w.A0D(this.A05)).A06(), "")) {
                z = false;
            } else {
                z = true;
                if (C24750yX.areEqual(((C36881iW) C273418w.A0D(this.A05)).A06(), "-1")) {
                }
            }
            C03G c03g = new C03G();
            String strBGH = C273418w.A0B(this.A03).BGH((C28051Cd) C28991He.A14.getValue());
            if (strBGH == null) {
                strBGH = "";
            }
            c03g.element = strBGH;
            boolean z2 = (strBGH.equals("") || strBGH.equals("-1")) ? false : true;
            if (z && z2) {
                fgq.BiQ("dogfood_config_already_exist");
                fgq.ARE("start_config_fail");
                this.A07 = false;
            } else {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A00.A03().A0I(GraphQlCallInput.A02.A02(), "data");
                C1E6.A0E(new EGA(32, fgq, this, c03g), AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(C31609EpY.class, "ZeroEasyDogfoodingStart", null, "data", "fbandroid", -643435186, 128, 91399920L, 91399920L, false, true)), AbstractC93734aB.A1F(16414));
            }
        }
    }
}
