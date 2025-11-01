package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.H5s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35880H5s implements InterfaceC22036AeY {
    public FbUserSession A00;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC1519178w);
        if (interfaceC1519178w instanceof AbstractC35882H5u) {
            AbstractC35882H5u abstractC35882H5u = (AbstractC35882H5u) interfaceC1519178w;
            boolean zA1W = C18O.A1W(abstractC35882H5u.AX7(), C6FS.A07);
            FSC fsc = (FSC) AbstractC29061Hl.A06(this.A00, 99725);
            String strA00 = abstractC35882H5u.A00();
            C24750yX.A0G(strA00, zA0Q ? 1 : 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("world_id", strA00);
            graphQlQueryParamSetA0U.A06("status", zA1W ? "SUBSCRIBED" : "NOT_SUBSCRIBED");
            graphQlQueryParamSetA0U.A03(AbstractC165597oP.A00(722));
            C1O9.A02(fsc.A00).ASb(C34855GgW.A00, new C34863Gge(), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30667Ea2.class, "UpdateSubscriptionToWorldUpdatesMutation", null, null, "fbandroid", -1356921386, 0, 1053969667L, 1053969667L, false, zA0Q)));
        }
    }
}
