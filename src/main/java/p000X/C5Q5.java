package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5Q5, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Q5 {
    public static final long A00(ImmutableSet immutableSet) {
        Object next;
        if (immutableSet.isEmpty()) {
            next = AbstractC272018e.A05(66265);
        } else {
            next = immutableSet.iterator().next();
            if (next == null) {
                C24750yX.A0F(next);
            }
        }
        String str = ((User) next).A0n.f3830id;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }
}
