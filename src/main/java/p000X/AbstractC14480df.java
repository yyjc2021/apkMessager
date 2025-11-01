package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.lang.reflect.Method;

/* renamed from: X.0df */
/* loaded from: classes.dex */
public abstract class AbstractC14480df {
    static {
        if (AbstractC12600aO.A03) {
            Method method = AbstractC12600aO.A02;
            if (method != null) {
                AbstractC12600aO.A00(method, true);
            } else {
                C0OO.A00(method);
                throw C0RU.createAndThrow();
            }
        }
    }

    public static final void A01(String str) {
        C24750yX.A0G(str, 0);
        if (str.length() > 127) {
            str = str.substring(0, StringTreeSet.OFFSET_BASE_ENCODING);
            C24750yX.A0C(str);
        }
        C0T6.A01(str, -300147841);
    }

    public static final void A00() {
        C0T6.A00(421658229);
    }
}
