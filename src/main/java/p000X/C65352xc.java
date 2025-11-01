package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65352xc {
    public final Set A00 = AnonymousClass001.A0x();

    public final void A00() {
        Iterator it = this.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onSendCoPresenceEvent");
        }
    }
}
