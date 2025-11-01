package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LBX implements InterfaceC44376Kve {
    public final Context A00;
    public final FbUserSession A01;
    public final Integer A02;

    public LBX(Context context, FbUserSession fbUserSession, Integer num) {
        C24750yX.A0J(context, num);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = num;
    }

    @Override // p000X.InterfaceC44376Kve
    public void ATb(LEF lef, C36934Hfk c36934Hfk, String str, Map map, Executor executor) {
        Object l9c;
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        c58472jeA0H.A0A("app_id", str);
        c58472jeA0H.A0A("bloks_versioning_id", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
        if (!map.isEmpty()) {
            c58472jeA0H.A0A("params", C24750yX.A03(AnonymousClass001.A15().put("params", new JSONObject(map))));
        }
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72342724031816755L);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "params");
        graphQlQueryParamSetA0U.A01(c84883x4.A00(), "nt_context");
        graphQlQueryParamSetA0U.A04("use_new_wire_protocol", Boolean.valueOf(zA1X));
        C84783ws c84783ws = new C84783ws(C36923HfZ.class, null, "FbBloksAsyncComponentsQuery", null, "fbandroid", null, -385992091, 0, 1105030459L, 1105030459L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        C24750yX.A0K(c84793wtA07, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLRequest<com.facebook.bloks.facebook.graphql.FbBloksAsyncComponentsQueryResponse>");
        AbstractC93754aD.A1B(c84793wtA07, false);
        c84793wtA07.A0A = AbstractC10760Rg.A0b(c84793wtA07.A0A, str, '-');
        AbstractC93734aB.A1N(c84793wtA07, 305674757130471L);
        ((AbstractC91064Mx) c84793wtA07).A01 = lef != LEF.A04 ? 2 : 1;
        if (zA1X) {
            N7K n7k = N7K.A00;
            C24750yX.A0G(n7k, 1);
            C0BN c0bn = new C0BN();
            c0bn.element = true;
            l9c = new HTP(7, c36934Hfk, n7k, map, AbstractC22352AkD.A0x(), C18N.A10(), c0bn);
        } else {
            l9c = new L9C(c36934Hfk, 33);
        }
        L9C l9c2 = new L9C(c36934Hfk, 32);
        if (this.A02 == C0RG.A00) {
            if (((AnonymousClass497) C272118f.A01(65648)).BRa() && !((FbUserSessionImpl) fbUserSession).A04) {
                AbstractC36438HSt.A0f(fbUserSession).ASc(new C49374Nmy(l9c2, 0), new C44962LEl(l9c, 1), c84793wtA07, executor);
                return;
            }
        }
        C65602y5.A01((C65602y5) AbstractC272018e.A05(131283), new C49374Nmy(l9c2, 0), new C44962LEl(l9c, 1), c84793wtA07, executor);
    }
}
