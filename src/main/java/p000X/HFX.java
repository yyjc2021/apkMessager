package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import java.util.Set;

/* loaded from: classes7.dex */
public final class HFX implements Runnable {
    public static final String __redex_internal_original_name = "FBMetricsEngageViewUtil$startPollingForEngageView$pollForEngagedView$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C34044G1o A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ C0CN A09;

    public HFX(Handler handler, C34044G1o c34044G1o, FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, String str6, C0CN c0cn) {
        this.A01 = c34044G1o;
        this.A05 = str;
        this.A09 = c0cn;
        this.A02 = fbUserSession;
        this.A03 = str2;
        this.A08 = str3;
        this.A04 = str4;
        this.A07 = str5;
        this.A06 = str6;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C34044G1o c34044G1o = this.A01;
        Set set = c34044G1o.A02;
        String str = this.A05;
        Integer numValueOf = Integer.valueOf(str.hashCode());
        boolean zContains = set.contains(numValueOf);
        C0CN c0cn = this.A09;
        if (c0cn.element <= 60) {
            if (!zContains) {
                FbUserSession fbUserSession = this.A02;
                String str2 = this.A03;
                String str3 = this.A08;
                String str4 = this.A04;
                String str5 = this.A07;
                String str6 = this.A06;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "ad_id");
                C06T.A00(c06tA0Q, str3, TraceFieldType.VideoId);
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "ad_client_token");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C273418w.A0J(c34044G1o.A00, new H8Q(c34044G1o, str, str4, str5, str6, str2), ((C1OB) AbstractC29061Hl.A06(fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C30658EZt.class, null, "AndroidAppInstallAdEngagedView", null, "fbandroid", null, -674710425, 0, 3104231105L, 3104231105L, false, true))));
                this.A00.postDelayed(this, 10000L);
                c0cn.element += 10;
                return;
            }
        } else if (!zContains) {
            return;
        }
        set.remove(numValueOf);
    }
}
