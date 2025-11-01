package p000X;

import android.os.ConditionVariable;
import java.util.Map;

/* renamed from: X.0yr */
/* loaded from: classes.dex */
public abstract class AbstractC24920yr {
    public static final ConditionVariable A00 = new ConditionVariable(true);
    public static final Map A01 = AnonymousClass001.A0w();

    public static void A00() {
        String str;
        ConditionVariable conditionVariable = A00;
        boolean zBlock = conditionVariable.block(-1L);
        Object[] objArrA1Z = AnonymousClass001.A1Z(conditionVariable.hashCode());
        if (zBlock) {
            str = "Not blocking Provider (%s)";
        } else {
            C18960nH.A0O("InitStatus", "Blocking Provider (%s)", objArrA1Z);
            conditionVariable.block();
            objArrA1Z = AnonymousClass001.A1Z(conditionVariable.hashCode());
            str = "Unblocked Provider (%s)";
        }
        C18960nH.A0O("InitStatus", str, objArrA1Z);
    }
}
