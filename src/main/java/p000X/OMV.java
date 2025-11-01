package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class OMV extends C0L1 implements C08Q {
    public OMV(Object obj) {
        super(4, obj, C81603qZ.class, "onMentionClickAction", "onMentionClickAction(Lcom/facebook/auth/usersession/FbUserSession;Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        Context context = (Context) obj2;
        String str = (String) obj3;
        Function0 function0 = (Function0) obj4;
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(str, 2);
        C29978E3t c29978E3t = new C29978E3t(19, context, fbUserSession);
        UserKey userKeyA0a = C18N.A0a(str);
        C2BR c2br = (C2BR) AbstractC272018e.A07(context, 66826);
        C24750yX.A0F(userKeyA0a);
        c2br.A00(context, fbUserSession, userKeyA0a).A02(new AnonymousClass969(userKeyA0a, c29978E3t, 2));
        if (function0 != null) {
            function0.invoke();
        }
        return C0Es.A00;
    }
}
