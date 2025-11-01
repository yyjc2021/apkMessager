package p000X;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.3jP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77783jP {
    public final Set A00;

    public C77783jP() {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        if (setNewSetFromMap == null) {
            C24750yX.A0K(setNewSetFromMap, "null cannot be cast to non-null type java.util.Set<com.facebook.messaging.threadlist.threaditem.contentlistener.dismissable.Dismissible>");
            throw C0RU.createAndThrow();
        }
        this.A00 = setNewSetFromMap;
    }

    public final void A00(InterfaceC93394Yz interfaceC93394Yz) {
        C24750yX.A0G(interfaceC93394Yz, 0);
        this.A00.add(interfaceC93394Yz);
    }
}
