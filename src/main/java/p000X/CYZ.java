package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes6.dex */
public final class CYZ {
    public LiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public C273418w A03;
    public C273418w A04;
    public C120855mo A05;
    public PromptArgs A06;

    public final ThreadKey A00() {
        PromptArgs promptArgs = this.A06;
        if (promptArgs != null) {
            return promptArgs.A01;
        }
        C24750yX.A0O("promptArgs");
        throw C0RU.createAndThrow();
    }

    public final void A01(FbUserSession fbUserSession, String str, String str2) {
        String str3 = str2;
        C24750yX.A0G(str, 0);
        if (this.A06 != null) {
            CTg cTg = (CTg) C273418w.A0D(this.A04);
            PromptArgs promptArgs = this.A06;
            if (promptArgs != null) {
                boolean z = promptArgs.A06;
                C29067Dmc c29067Dmc = new C29067Dmc(this, 9);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "submission_id");
                if (str2 == null) {
                    str3 = "";
                }
                C06T.A00(c06tA0Q, str3, "reaction");
                C06T.A00(c06tA0Q, Boolean.valueOf(z), "perform_action_as_page");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                ListenableFuture listenableFutureA0t = AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BNL.class, "MessengerBroadcastChannelPromptSubmissionUpdateReactionMutation", null, null, "fbandroid", -815772663, 0, 3748361909L, 3748361909L, false, true)));
                C273418w.A0J(cTg.A01, new KJJ(str, c29067Dmc, 2), listenableFutureA0t);
                return;
            }
        }
        C24750yX.A0O("promptArgs");
        throw C0RU.createAndThrow();
    }
}
