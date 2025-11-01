package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fpg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33441Fpg {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        AbstractC93764aE.A13(capabilities, threadSummary, fbUserSession);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36321499040269966L) || mobileConfigUnsafeContext.Ac4(36325325856069902L)) {
            return false;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        EnumC28011By enumC28011By = threadSummary.A0c;
        return (ThreadKey.A0m(threadKeyA0b) || ThreadKey.A0o(threadKeyA0b)) && threadSummary.A2W && capabilities.A00(32) && !(enumC28011By != null ? C18O.A1W(enumC28011By, EnumC28011By.A09) : false);
    }
}
