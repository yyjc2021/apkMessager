package p000X;

import android.view.View;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DS8 implements S2B {
    public final /* synthetic */ InterfaceC881248q A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C24479BgS A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public DS8(InterfaceC881248q interfaceC881248q, C2JG c2jg, C24479BgS c24479BgS, String str, boolean z) {
        this.A04 = z;
        this.A02 = c24479BgS;
        this.A03 = str;
        this.A00 = interfaceC881248q;
        this.A01 = c2jg;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        if (!this.A04) {
            this.A01.A01();
            return;
        }
        C24479BgS c24479BgS = this.A02;
        C26783CjU c26783CjU = c24479BgS.A01;
        String str = this.A03;
        C24750yX.A0G(str, 0);
        c26783CjU.A00.A02 = str;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "school_email"), graphQlQueryParamSetA0U, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23491BAi.class, "MatchEmailToSchool", null, null, "fbandroid", -692874217, 0, 548159541L, 548159541L, false, true));
        C1OB c1obA0M = AbstractC22353AkE.A0M(c24479BgS.A00);
        Object objA01 = C272118f.A01(16424);
        C1E6.A0E(new C28520DcA(1, objA01, c24479BgS, view), c1obA0M.A06(c99824lLA02), new ExecutorC28915Diq(objA01, 1));
    }
}
