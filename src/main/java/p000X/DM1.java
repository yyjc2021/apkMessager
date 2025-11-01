package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class DM1 implements InterfaceC75783dc {
    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            UserKey userKey = (UserKey) it.next();
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A01(userKey.type, userKey.f3830id);
            arrayListA1R.add(new User(c1cpA0g));
        }
        ListenableFuture listenableFutureA09 = C1E6.A09(AbstractC07670Bu.A00(arrayListA1R));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
