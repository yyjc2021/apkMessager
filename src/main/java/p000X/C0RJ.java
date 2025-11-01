package p000X;

import android.os.ConditionVariable;

/* renamed from: X.0RJ */
/* loaded from: classes.dex */
public abstract class C0RJ {
    public static final ConditionVariable A00 = new ConditionVariable(true);

    public static final void A00() {
        StringBuilder sbA0n;
        ConditionVariable conditionVariable = A00;
        if (conditionVariable.block(-1L)) {
            sbA0n = AnonymousClass001.A0k();
            sbA0n.append("Not blocking Service (");
        } else {
            C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("Blocking Service (", ')', conditionVariable.hashCode()));
            AbstractC14480df.A01("ServiceWaitForInit");
            try {
                conditionVariable.block();
                AbstractC14480df.A00();
                sbA0n = AnonymousClass001.A0n("Unblocked Service (");
            } catch (Throwable th) {
                AbstractC14480df.A00();
                C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("Unblocked Service (", ')', conditionVariable.hashCode()));
                throw th;
            }
        }
        sbA0n.append(conditionVariable.hashCode());
        C18960nH.A0F("InitStatus", AnonymousClass001.A0g(sbA0n, ')'));
    }
}
