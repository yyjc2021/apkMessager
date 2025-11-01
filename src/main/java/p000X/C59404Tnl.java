package p000X;

import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tnl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59404Tnl implements InterfaceC89484Fk {
    public static final /* synthetic */ C59404Tnl A00 = new C59404Tnl();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        Set setA03 = c49z.A03(AbstractC57057Sd4.class);
        C57112Sef c57112Sef = new C57112Sef();
        c57112Sef.A00 = AnonymousClass001.A0w();
        Iterator it = setA03.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("zzc");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57112Sef;
    }
}
