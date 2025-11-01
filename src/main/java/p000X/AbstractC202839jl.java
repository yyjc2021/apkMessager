package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import java.util.HashSet;

/* renamed from: X.9jl */
/* loaded from: classes5.dex */
public abstract class AbstractC202839jl {
    public static final ProfileFragmentParams A00(EnumC28011By enumC28011By, ThreadKey threadKey, User user, ParcelableSecondaryData parcelableSecondaryData, ContextualProfileLoggingData contextualProfileLoggingData) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C2N6.A07(user, "user");
        HashSet hashSetA0e = AbstractC93764aE.A0e("user", hashSetA0x, hashSetA0x);
        String strA0z = threadKey != null ? threadKey.A0z() : null;
        if (!hashSetA0e.contains("loggingData")) {
            hashSetA0e = C18N.A0y(hashSetA0e);
            hashSetA0e.add("loggingData");
        }
        return new ProfileFragmentParams(enumC28011By, null, user, parcelableSecondaryData, contextualProfileLoggingData, strA0z, hashSetA0e);
    }
}
