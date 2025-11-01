package org.webrtc;

import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class MediaConstraints {
    public final List mandatory = AnonymousClass001.A0t();
    public final List optional = AnonymousClass001.A0t();

    public String toString() {
        List list = this.mandatory;
        StringBuilder sbA0o = AnonymousClass001.A0o("[");
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            sbA0o.length();
            throw AnonymousClass001.A0R("toString");
        }
        String strA0Z = AbstractC10760Rg.A0Z("[", "]");
        List list2 = this.optional;
        StringBuilder sbA0o2 = AnonymousClass001.A0o("[");
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            return AbstractC10760Rg.A0x("mandatory: ", strA0Z, ", optional: ", AbstractC10760Rg.A0Z("[", "]"));
        }
        it2.next();
        sbA0o2.length();
        throw AnonymousClass001.A0R("toString");
    }
}
