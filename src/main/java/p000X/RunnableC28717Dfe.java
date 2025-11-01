package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dfe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28717Dfe implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedThemeCreationFragment$maybeGenerateTheme$1";
    public final /* synthetic */ GeneratedThemeCreationFragment A00;
    public final /* synthetic */ String A01;

    public RunnableC28717Dfe(GeneratedThemeCreationFragment generatedThemeCreationFragment, String str) {
        this.A00 = generatedThemeCreationFragment;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        GeneratedThemeCreationFragment generatedThemeCreationFragment = this.A00;
        GeneratedThemeCreationFragment.A0J(generatedThemeCreationFragment);
        C27277Crq c27277Crq = (C27277Crq) C273418w.A0D(generatedThemeCreationFragment.A0j);
        FbUserSession fbUserSession = generatedThemeCreationFragment.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String str = this.A01;
        int i = generatedThemeCreationFragment.A00;
        String str2 = generatedThemeCreationFragment.A0R;
        String str3 = generatedThemeCreationFragment.A0S;
        C24750yX.A0G(str, 1);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt");
        C06T.A00(c06tA0Q, "MESSENGER", "caller");
        C06T.A00(c06tA0Q, 1, "num_themes");
        C06T.A00(c06tA0Q, 0, "max_retries");
        C06T.A00(c06tA0Q, Integer.valueOf(i), "variant_index");
        C06T.A00(c06tA0Q, str2, "prompt_session_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str3, "thread_session_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BC3.class, "GenerateAIThemesFromPromptMutation", null, null, "fbandroid", -816922161, 0, 3645700592L, 3645700592L, false, true));
        C273418w.A0C(c27277Crq.A02).markerStart(416682160, str.hashCode());
        C2AH c2ahA02 = C2AA.A02(new C28510Dc0((Function1) new C29706Dwz(32, fbUserSession, c27277Crq), 4), ((C1OB) AbstractC93754aD.A0m(c27277Crq.A00, fbUserSession, 16586)).A06(c99824lLA02), C273418w.A0E(c27277Crq.A03));
        C1E6.A0D(new C49921O4g(str, c27277Crq, 4), c2ahA02);
        generatedThemeCreationFragment.A0M = c2ahA02;
        B6H b6h = generatedThemeCreationFragment.A0B;
        if (b6h == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w.A0J(generatedThemeCreationFragment.A0p, b6h, c2ahA02);
    }
}
