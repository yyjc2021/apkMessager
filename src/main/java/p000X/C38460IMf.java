package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.IMf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38460IMf extends C1H4 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43427KfI.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new HTR(11, c2jgA00, this));
        C40602JKt c40602JKt = null;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String str = this.A03;
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("gatekeeper_name", str);
        C1E6.A0D(new EGA(1, c2jgA002, this, c2jgA00), ((C1OB) AbstractC29061Hl.A06(this.A01, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C37967I2m.class, null, "FBDogfoodingAssistantGatekeeperCheckQuery", null, "fbandroid", null, 1272552179, 0, 923648906L, 923648906L, false, true))));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I1F i1fA00 = JCK.A00(c41681s62);
        i1fA00.A0u(str);
        i1fA00.A0t(AbstractC10760Rg.A0Z("Expected: ", this.A04));
        i1fA00.A0v(AbstractC165627oS.A1Y(c2jgA002) ? null : AbstractC10760Rg.A0Z("Current: ", (String) c2jgA00.A00()));
        C41550JjS c41550JjS = C41550JjS.A00;
        SY2 sy2 = AbstractC165627oS.A1Y(c2jgA002) ? SY2.A5E : SY2.A6c;
        EnumC41571rt enumC41571rt = AbstractC165627oS.A1Y(c2jgA002) ? EnumC41571rt.A1G : EnumC41571rt.A0z;
        C24750yX.A0G(c41550JjS, 1);
        AbstractC42040JuP.A0F(sy2, i1fA00, enumC41571rt, c41681s62);
        if (!AbstractC165627oS.A1Y(c2jgA002)) {
            I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
            i0oA04.A0t("Open");
            AbstractC42040JuP.A0H(i0oA04, new C43993Koo(14, this, c2h4A0V));
            c40602JKt = new C40602JKt(i0oA04);
        }
        i1fA00.A05 = c40602JKt;
        AbstractC42040JuP.A0C(JIM.A00, i1fA00, c2h4A0V);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
