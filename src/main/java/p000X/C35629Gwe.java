package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.Gwe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35629Gwe implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C89764Gp A01;

    public C35629Gwe(C89764Gp c89764Gp, long j) {
        this.A00 = j;
        this.A01 = c89764Gp;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        G31 g31 = (G31) obj;
        Number number = g31.A02;
        Long lA0Y = number != null ? AbstractC93744aC.A0Y(number) : null;
        Number number2 = g31.A01;
        Long lA0Y2 = number2 != null ? AbstractC93744aC.A0Y(number2) : null;
        Number number3 = g31.A03;
        Long lA0Y3 = number3 != null ? AbstractC93744aC.A0Y(number3) : null;
        if (lA0Y == null || lA0Y2 == null || lA0Y3 == null) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, true, "is_e2ee");
        String string = lA0Y.toString();
        C24750yX.A0G(string, 0);
        C06T.A00(c06tA0Q, string, "sender_otid");
        String string2 = lA0Y2.toString();
        C24750yX.A0G(string2, 0);
        C06T.A00(c06tA0Q, string2, "msg_timestamp_ms");
        String string3 = lA0Y3.toString();
        C24750yX.A0G(string3, 0);
        C06T.A00(c06tA0Q, string3, "thread_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, String.valueOf(this.A00), "message_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31253EjZ.class, "MessengerContentReplyNotifMutation", null, null, "fbandroid", -1509894773, 0, 565912264L, 565912264L, false, true));
        C89764Gp c89764Gp = this.A01;
        C273418w.A0J(c89764Gp.A0H, new H8A(6), ((C1OB) AbstractC29061Hl.A06(c89764Gp.A00, 16586)).A06(c99824lLA02));
    }
}
