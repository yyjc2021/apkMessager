package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6XT */
/* loaded from: classes4.dex */
public final class C6XT {
    public final InterfaceC162647j4 A00 = new C8s9(this, 3);
    public final ImmutableMap A01;

    public C6XT() {
        Set setA0A = AbstractC272018e.A0A(140);
        C24750yX.A0C(setA0A);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        Iterator it = setA0A.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("logger");
        }
        this.A01 = builder.build();
    }
}
