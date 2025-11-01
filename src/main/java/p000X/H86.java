package p000X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class H86 implements C4LW {
    public C34139G8q A00;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H("BlockedPeopleFetcher", "Query to get a list blocked people failed", th);
        C34139G8q c34139G8q = this.A00;
        if (c34139G8q != null) {
            c34139G8q.A00(th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableCollection immutableCollection = (ImmutableCollection) obj;
        if (immutableCollection == null) {
            onFailure(AnonymousClass001.A0L(AbstractC93724aA.A00(812)));
            return;
        }
        C34139G8q c34139G8q = this.A00;
        if (c34139G8q != null) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableCollection);
            while (c4ggA0e.hasNext()) {
                GLB glb = (GLB) c4ggA0e.next();
                if (glb.A09) {
                    builderA0x.add((Object) glb);
                } else {
                    builderA0x2.add((Object) glb);
                }
                builderA0x3.add((Object) glb);
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC16250gj.A1H(builderA0x3.build(), builderA0x2.build(), builderA0x.build()));
            C34664GdI c34664GdI = c34139G8q.A00;
            Object obj2 = arrayListA0v.get(0);
            C24750yX.A0C(obj2);
            ListenableFuture listenableFutureA00 = EDO.A00(ECH.A0p(c34664GdI.A08), (ImmutableList) obj2, c34664GdI, 12);
            C24750yX.A0C(listenableFutureA00);
            Object obj3 = arrayListA0v.get(1);
            C24750yX.A0C(obj3);
            ListenableFuture listenableFutureA002 = EDO.A00(ECH.A0p(c34664GdI.A08), (ImmutableList) obj3, c34664GdI, 12);
            C24750yX.A0C(listenableFutureA002);
            Object obj4 = arrayListA0v.get(2);
            C24750yX.A0C(obj4);
            ListenableFuture listenableFutureA003 = EDO.A00(ECH.A0p(c34664GdI.A08), (ImmutableList) obj4, c34664GdI, 12);
            C24750yX.A0C(listenableFutureA003);
            C2XC c2xcA01 = C1E6.A01(AnonymousClass001.A0v(AbstractC16250gj.A1H(listenableFutureA00, listenableFutureA002, listenableFutureA003)));
            C273418w.A0J(c34664GdI.A0A, ED8.A00(c34139G8q, c34664GdI, 68), c2xcA01);
        }
    }
}
