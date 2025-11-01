package p000X;

import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.GLv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34394GLv {
    public static final boolean A00(User user) {
        C24750yX.A0G(user, 0);
        return !A01(user) && user.A02() == C2MA.BLOCKED_ON_MESSENGER;
    }

    public static final boolean A01(User user) {
        C24750yX.A0G(user, 0);
        return user.A0D() || user.A0C() || user.A0E();
    }

    @NeverInline
    public static final boolean A02(User user) {
        if (user.A02() != C2MA.NOT_BLOCKED) {
            return false;
        }
        Capabilities capabilities = user.A0r;
        return (capabilities.A00(66) || capabilities.A00(1)) ? false : true;
    }
}
