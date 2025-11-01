package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.7UI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UI {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Intent intentA0E = C18N.A0E(context, MsysThreadViewActivity.class);
        AbstractC145366qZ.A02(context, intentA0E, C120185lX.A00.A01(context, C1CL.A02(fbUserSession), threadKey));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (mobileConfigUnsafeContext.Ac4(36320678702432986L)) {
            AbstractC145366qZ.A02(context, intentA0E, AbstractC145226qF.A00(context, fbUserSession, new MailboxThreadSourceKey(threadKey, C5NS.A01(threadKey))));
        }
        if (mobileConfigUnsafeContext.Ac4(36320678702367449L)) {
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            HeterogeneousMap heterogeneousMapA02 = C35811gf.A02();
            C24750yX.A0G(heterogeneousMapA02, 3);
            AbstractC145366qZ.A02(context, intentA0E, AnonymousClass733.A00(context, fbUserSession, heterogeneousMapA02, new MailboxThreadSourceKey(threadKey, C5NS.A01(threadKey))));
        }
    }
}
