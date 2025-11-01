package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.inject.FbInjector;

/* renamed from: X.Fhd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33002Fhd {
    public static GraphQLConsistency A00(Context context, FbUserSession fbUserSession) {
        String strA00 = C18M.A00(287);
        if (context == null) {
            C18960nH.A0S(strA00, AnonymousClass001.A0L("Null Context Provided to GraphQLConsistencyInjectionUtil"), "Defaulting to Application Context");
            FbInjector.A00();
        }
        if (fbUserSession == null) {
            C18960nH.A0S(strA00, AnonymousClass001.A0L("Null FbUserSession Provided to GraphQLConsistencyInjectionUtil"), "No Defaults for FbUserSession");
        }
        return (GraphQLConsistency) C1C7.A04(fbUserSession, 132588);
    }
}
