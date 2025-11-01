package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* renamed from: X.42T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42T implements C4Z0 {
    public final C4JT A00;
    public final Integer A01;
    public final ExecutorService A02;
    public final FbUserSession A03;

    @NeverInline
    public C42T(FbUserSession fbUserSession, C4JT c4jt, Integer num, ExecutorService executorService) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c4jt, 2);
        C24750yX.A0G(executorService, 3);
        this.A00 = c4jt;
        this.A02 = executorService;
        this.A03 = fbUserSession;
        this.A01 = num;
    }

    @Override // p000X.C4Z0
    public void B89(U8L u8l, String str) {
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06("projectName", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C91724Pz.class, null, "ACSConfigQuery", null, "fbandroid", null, 786590834, 0, 316187590L, 316187590L, false, true));
        c84793wtA0F.A04 = 0L;
        Integer num = this.A01;
        if (num != null) {
            c84793wtA0F.A04(num.intValue());
        }
        this.A00.ASc(new C58922Tf2(u8l), new C58924Tf6(u8l, this, 0), c84793wtA0F, this.A02);
    }
}
