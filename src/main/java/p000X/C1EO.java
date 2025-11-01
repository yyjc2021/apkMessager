package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.profilo.provider.constants.ExternalProviders;

/* renamed from: X.1EO */
/* loaded from: classes2.dex */
public abstract class C1EO {
    public static C1ER A00(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, BlueServiceOperationFactory blueServiceOperationFactory, String str, int i) {
        return A01(bundle, fbUserSession, callerContext, blueServiceOperationFactory, str, 1, i);
    }

    public static C1ER A01(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, BlueServiceOperationFactory blueServiceOperationFactory, String str, int i, int i2) {
        ExternalProviders.A07.A00().A01(6, 20, i2, 0, 0L);
        return blueServiceOperationFactory.newInstance(str, bundle, i, callerContext, fbUserSession);
    }
}
