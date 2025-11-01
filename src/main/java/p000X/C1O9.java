package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1O9 */
/* loaded from: classes2.dex */
public abstract class C1O9 {
    public static C95214d3 A00(Context context) {
        if (context == null) {
            C18960nH.A0S("GraphServicesIdentityRefactor", AnonymousClass001.A0L("Null Context Provided, Defaulting to Application Context"), "Null Context Provided, Defaulting to Application Context");
            context = FbInjector.A00();
        }
        return (C95214d3) new C271918d(context, 49558).get();
    }

    public static C65602y5 A01(Context context) {
        if (context == null) {
            C18960nH.A0S("GraphServicesIdentityRefactor", AnonymousClass001.A0L("Null Context Provided, Defaulting to Application Context"), "Null Context Provided, Defaulting to Application Context");
            FbInjector.A00();
        }
        return (C65602y5) new C271918d(131283).get();
    }

    public static C1OB A02(FbUserSession fbUserSession) {
        return (C1OB) C1C7.A04(fbUserSession, 16586);
    }

    public static C271918d A03(Context context) {
        if (context == null) {
            C18960nH.A0S("GraphServicesIdentityRefactor", AnonymousClass001.A0L("Null Context Provided, Defaulting to Application Context"), "Null Context Provided, Defaulting to Application Context");
            context = FbInjector.A00();
        }
        return new C271918d(context, 49557);
    }
}
