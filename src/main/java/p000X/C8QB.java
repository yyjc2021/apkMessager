package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.8QB */
/* loaded from: classes5.dex */
public final class C8QB implements InterfaceC21966AdP {
    public final /* synthetic */ C8QA A00;

    public C8QB(C8QA c8qa) {
        this.A00 = c8qa;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0055  */
    @Override // p000X.InterfaceC21966AdP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CWM(C21312AGs c21312AGs) {
        EnumC198539Zk enumC198539Zk;
        C21314AGu c21314AGu;
        C78353kW c78353kW = C78343kV.A03;
        C8QA c8qa = this.A00;
        c78353kW.A05("CoplayPlayerSharedState", "onStateReceived. currentState: %s,\n newState: %s", c8qa.A02, c21312AGs);
        C21312AGs c21312AGs2 = c8qa.A02;
        if (c21312AGs2 == null || !c21312AGs2.equals(c21312AGs)) {
            C21312AGs c21312AGs3 = c8qa.A02;
            C21314AGu c21314AGu2 = c21312AGs.matchState;
            if (c21314AGu2 != null && (enumC198539Zk = c21314AGu2.matchStatus) != null && enumC198539Zk != EnumC198539Zk.ABANDONED && enumC198539Zk != EnumC198539Zk.CONCLUDED) {
                if (c21312AGs3 == null || (c21314AGu = c21312AGs3.matchState) == null) {
                    AbstractC165607oQ.A1T(c78353kW, "CoplayPlayerSharedState", "Fetch new match info from server side");
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    String string = c21312AGs.matchState.matchId.toString();
                    C24750yX.A0G(string, 0);
                    graphQlQueryParamSetA0U.A06("id", string);
                    C273418w.A0J(c8qa.A0D, new AnonymousClass949(c8qa, this, 6), AbstractC93744aC.A0T(c8qa.A0A, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9F1.class, null, "CoplayMatchInfoQuery", null, "fbandroid", null, 730369937, 0, 1715104030L, 1715104030L, false, true))));
                } else if (!C24750yX.areEqual(c21314AGu2.matchId, c21314AGu.matchId)) {
                }
            }
        }
        C273418w.A07(c8qa.A0B).A06(new RunnableC21615ATn(c21312AGs, this, c8qa));
    }
}
