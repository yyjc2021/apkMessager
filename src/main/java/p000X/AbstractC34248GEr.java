package p000X;

import android.content.Context;
import com.facebook.user.model.User;
import java.util.HashSet;

/* renamed from: X.GEr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34248GEr {
    public static final C34219GDc A00(Context context, User user) {
        boolean zA0Q = C24750yX.A0Q(0, context, user);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA0u = ECH.A0u(context, 2132035311);
        return new C34219GDc(user.A0C() ? EnumC34131dQ.A0N : EnumC34131dQ.A0J, ECH.A0v(context, 2132020747), strA0u, AbstractC93764aE.A0e("icon", hashSetA0x, hashSetA0x), zA0Q ? 1 : 0, false);
    }

    public static final boolean A01(User user) {
        C24750yX.A0G(user, 1);
        if (user.A2E || user.A05) {
            return false;
        }
        if (((C1YA) C272118f.A01(67656)).A00() || user.A07) {
            return false;
        }
        return (((C34421dv) C272118f.A01(67655)).A01() || user.A0B()) ? false : true;
    }
}
