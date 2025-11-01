package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.JVk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40858JVk {
    public final ImmutableMap A00;

    public C40858JVk() {
        Set setA0A = AbstractC272018e.A0A(16973);
        C24750yX.A0C(setA0A);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator it = setA0A.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("getTargetAttachmentStyle");
        }
        this.A00 = builderA0O.build();
    }

    public final void A00(ImmutableList immutableList) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            ImmutableMap immutableMap = this.A00;
            if (immutableMap.containsKey(next)) {
                immutableMap.get(next);
                return;
            }
        }
    }
}
