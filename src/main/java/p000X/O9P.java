package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes9.dex */
public final class O9P implements Runnable {
    public static final String __redex_internal_original_name = "AttributionLogger$flush$1";
    public final /* synthetic */ C46882MUg A00;

    public O9P(C46882MUg c46882MUg) {
        this.A00 = c46882MUg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C46882MUg c46882MUg = this.A00;
        NCW ncw = c46882MUg.A04;
        if (ncw != null) {
            NCW.A01(NCW.A00("flush", "server_side", null, null), "info", ncw);
        }
        C48092MtV c48092MtV = c46882MUg.A02;
        String strA00 = c46882MUg.A00.A00();
        OJX ojx = new OJX(c46882MUg);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA00, "adid"), graphQlQueryParamSetA0U, "input");
        C48092MtV.A00(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45596Lgd.class, "ReportAdvertiserIDMutation", null, "input", "fbandroid", 2129978634, 384, 605845693L, 605845693L, false, true)), c48092MtV, "reportAdid", ojx);
    }
}
