package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.FgA */
/* loaded from: classes7.dex */
public final class C32966FgA {
    public FbUserSession A00;
    public C273418w A01;

    public final void A00(Integer num, Integer num2, String str) {
        EnumC32489FMh enumC32489FMh;
        AbstractC93764aE.A13(str, num, num2);
        Object obj = HTY.A01;
        UB1 ub1NewTreeBuilder = C58482jf.A00().newTreeBuilder("MessagingBlockedInfo", C7H6.class, 998634129);
        C24750yX.A0C(ub1NewTreeBuilder);
        C7BM c7bm = (C7BM) ub1NewTreeBuilder;
        c7bm.setString("user_id", str);
        Integer num3 = C0RG.A01;
        if (num == num3) {
            enumC32489FMh = EnumC32489FMh.UNBLOCKED;
        } else if (num2 == C0RG.A00) {
            enumC32489FMh = EnumC32489FMh.MESSAGE_BLOCKED;
        } else {
            if (num2 != num3) {
                throw AnonymousClass001.A0P("Invalid state reached");
            }
            enumC32489FMh = EnumC32489FMh.FULLY_BLOCKED;
        }
        c7bm.A00(enumC32489FMh, "blocked_by_viewer_status");
        GraphQLConsistency graphQLConsistency = (GraphQLConsistency) C273418w.A0D(this.A01);
        C24750yX.A0G(graphQLConsistency, 0);
        graphQLConsistency.publishBuilderWithFullConsistency(c7bm);
    }

    public final boolean A01(ThreadKey threadKey) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return (ThreadKey.A0i(threadKey) && C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321975781575134L)) || C18N.A1X(interfaceC90164IoA08, 36321975781640671L);
    }
}
