package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGP implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32898FeI A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public HGP(FbUserSession fbUserSession, C32898FeI c32898FeI, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A01 = c32898FeI;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = z;
        this.A07 = z2;
        this.A05 = str3;
        this.A02 = str4;
        this.A00 = fbUserSession;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A03, "page_id");
        C06T.A00(c06tA0Q, this.A04, "token");
        C06T.A00(c06tA0Q, Boolean.valueOf(this.A06), AbstractC76793hO.A00(599));
        C06T.A00(c06tA0Q, Boolean.valueOf(this.A07), AbstractC76793hO.A00(653));
        C06T.A00(c06tA0Q, this.A05, "user_response");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A02, "ad_impression_client_token");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        return ECI.A0p(C1O9.A02(this.A00), AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30660EZv.class, "MessageSendCTAAdsForApplicationsMutation", null, "input", "fbandroid", 795027817, 384, 3338142325L, 3338142325L, false, true)), 722965985181071L);
    }
}
