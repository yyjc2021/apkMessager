package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGQ implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32898FeI A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public HGQ(FbUserSession fbUserSession, C32898FeI c32898FeI, String str, String str2, String str3, String str4, int i, boolean z) {
        this.A02 = c32898FeI;
        this.A05 = str;
        this.A03 = str2;
        this.A06 = str3;
        this.A00 = i;
        this.A07 = z;
        this.A04 = str4;
        this.A01 = fbUserSession;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A05, "page_id");
        C06T.A00(c06tA0Q, this.A03, "ad_id");
        C06T.A00(c06tA0Q, "MESSENGER_DESTINATION_ADS", "entrypoint");
        C06T.A00(c06tA0Q, this.A06, "user_response");
        C06T.A00(c06tA0Q, Integer.valueOf(this.A00), "photo_index");
        C06T.A00(c06tA0Q, Boolean.valueOf(this.A07), "is_ctm_from_inbox");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A04, "ad_impression_client_token");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        return ECI.A0p(C1O9.A02(this.A01), AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30659EZu.class, "CtaMessageSendMutation2", null, "input", "fbandroid", -84816544, 384, 2505084925L, 2505084925L, false, true)), 722965985181071L);
    }
}
