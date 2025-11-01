package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC171517zU {
    public static C9HG A00;
    public static User A01;
    public static final C273418w A03 = C273518x.A00(16398);
    public static final C273418w A02 = C273518x.A00(66947);

    public static final String A00(Context context, int i) {
        if (i == 0) {
            return "";
        }
        Resources resources = context.getResources();
        String string = i != 1 ? String.format(AbstractC93744aC.A0k(resources, 2132033241), Arrays.copyOf(AnonymousClass001.A1Z(i), 1)) : resources.getString(2132033240);
        C24750yX.A0C(string);
        return string;
    }

    public static final void A01(Context context, FbUserSession fbUserSession, String str, Function0 function0) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 0);
        A00 = null;
        if (str == null || !C18N.A1X(C273418w.A09(A02), 36323148307714006L)) {
            function0.invoke();
            return;
        }
        C199879cd c199879cd = (C199879cd) AbstractC272018e.A07(context, 67290);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("thread_id", str);
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9FM.class, "MSGQuickPromotionFriendingMutation", null, null, "fbandroid", -86453105, 0, 2750337740L, 2750337740L, false, true));
        C273418w.A0G(c199879cd.A01);
        C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, c99824lLA02));
        C273418w.A0J(A03, new C190818yd(iA04, context, fbUserSession, function0), c2ahA00);
    }

    public static final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A1L() || threadKey.A11()) {
                if (C2P5.A05(threadKey, threadSummary).size() <= C1Vd.A00(C88X.A00, C273418w.A09(A02), 5)) {
                    return true;
                }
            }
        }
        return false;
    }
}
