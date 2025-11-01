package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Task;

/* renamed from: X.IrQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39574IrQ extends AbstractC37459Hr4 {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public ContextualTaskParams A02;
    public String A03;
    public InterfaceC880948m A04;
    public C0WC A05;
    public C0WF A06;

    public static final void A00(Task task, C39574IrQ c39574IrQ) {
        InterfaceC880948m interfaceC880948m;
        String str = c39574IrQ.A03;
        Context context = c39574IrQ.A00;
        LifecycleCoroutineScope lifecycleCoroutineScope = c39574IrQ.A01;
        AnonymousClass473 anonymousClass473 = ((AbstractC37459Hr4) c39574IrQ).A00;
        ContextualTaskParams contextualTaskParams = c39574IrQ.A02;
        long j = contextualTaskParams.A01;
        boolean z = contextualTaskParams.A07;
        if (!str.equals("IMPLEMENTATION")) {
            throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
        }
        boolean zA0Q = C24750yX.A0Q(0, task, context);
        int iA0A = AbstractC165627oS.A0A(lifecycleCoroutineScope, anonymousClass473, 2);
        C0VW c0vwA00 = AbstractC07270Ab.A00(KOF.A00);
        String str2 = z ? "ONE_TO_ONE" : "GROUP";
        String strValueOf = String.valueOf(j);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(151);
        c58472jeA0H.A0A("param", "messages");
        c58472jeA0H.A0A("thread_id", strValueOf);
        c58472jeA0H.A0A("thread_type", str2);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA0H = ECI.A0H(anonymousClass067, c58472jeA0H, "messenger_thread");
        if (!task.equals(Task.AnalyzeMessages.A00)) {
            if (!(task instanceof Task.MetaAI)) {
                throw C18N.A16();
            }
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, ((Task.MetaAI) task).A00, "value");
            C06T.A00(c06tA0Q, "user_prompt", "param");
            c06tA0H.A0I(c06tA0Q, "input_field");
        }
        C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, "MESSENGER", "surface_type");
        C06T.A00(c06tA0Q2, task.A00, "task_name");
        c06tA0Q2.A0I(c06tA0H, "task_context");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "params");
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C22684Apk(c0vwA00, context, anonymousClass473, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23626BFn.class, "GenAIMagicalMessengerTaskExecuteQuery", null, null, "fbandroid", 284677553, 0, 2524116882L, 2524116882L, false, zA0Q)), null, 42), lifecycleCoroutineScope, 2);
        InterfaceC880948m interfaceC880948m2 = c39574IrQ.A04;
        if (interfaceC880948m2 != null && interfaceC880948m2.BV1() == zA0Q && (interfaceC880948m = c39574IrQ.A04) != null) {
            interfaceC880948m.ADv(null);
        }
        c39574IrQ.A04 = AbstractC42681u7.A02(null, null, new C36564HYr(c0vwA00, c39574IrQ, (InterfaceC09350Kg) null, 19), c39574IrQ.A01, iA0A);
    }
}
