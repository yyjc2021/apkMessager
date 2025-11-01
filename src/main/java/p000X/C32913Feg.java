package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.service.model.EditDisplayNameResult;
import com.facebook.user.model.Name;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Feg */
/* loaded from: classes7.dex */
public final class C32913Feg {
    public Context A00;
    public C1Ae A01;
    public C117625fw A02;
    public Executor A03;

    public final EditDisplayNameResult A00(FbUserSession fbUserSession, Name name) {
        HT4 ht4A0J;
        HT4 ht4;
        C24750yX.A0I(fbUserSession, name);
        C30650EZl c30650EZl = new C30650EZl();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, name.firstName, "first_name");
        C06T.A00(c06tA0Q, name.lastName, "last_name");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30650EZl).A00, "input");
        HT4 ht42 = (HT4) AbstractC119455kA.A00(ECI.A0p(C1O9.A02(fbUserSession), new C99824lL(c30650EZl), 612618412962237L)).get();
        if (ht42 == null || (ht4A0J = C18N.A0J(ht42, C58462jc.class, -1427676685, 1539885349)) == null || (ht4 = (HT4) ht4A0J.A0V(C58462jc.class, 1876274659)) == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0t = ht4.A0t(-160985414);
        String strA0t2 = ht4.A0t(2013122196);
        EditDisplayNameResult editDisplayNameResult = new EditDisplayNameResult();
        editDisplayNameResult.A00 = strA0t;
        editDisplayNameResult.A01 = strA0t2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return editDisplayNameResult;
    }
}
