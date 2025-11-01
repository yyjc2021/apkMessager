package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Optional;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class KJC implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2438$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public KJC(Object obj, Object obj2, String str, int i) {
        this.f2438$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        if (this.f2438$t == 0) {
            InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
            if (interfaceC22266Aim == null) {
                return AbstractC165617oR.A0h(AnonymousClass001.A0P("Cannot update state sync topic for an ended ConferenceCall"));
            }
            String str = this.A02;
            Optional optional = (Optional) this.A00;
            C24750yX.A0G(optional, 1);
            ((C8LA) interfaceC22266Aim).A00.DJK(optional, str);
            ListenableFuture listenableFuture = C1FJ.A01;
            C24750yX.A0C(listenableFuture);
            return listenableFuture;
        }
        J3T j3t = (J3T) obj;
        ThreadKey threadKey = j3t.A00;
        if (threadKey == null) {
            return C1E6.A09(GSH.error(FN3.A0T));
        }
        C38823Iad c38823Iad = (C38823Iad) this.A00;
        String str2 = this.A02;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
        boolean z = j3t.A01;
        threadKey.A0z();
        SettableFuture settableFutureA0f = C18N.A0f();
        try {
            C119495kE c119495kEALp = ((C119475kC) C1C7.A04(anonymousClass473, 82895)).ALp();
            String strA0z = threadKey.A0z();
            SettableFuture settableFutureA0f2 = C18N.A0f();
            new C119525kH(new KAR(), c119495kEALp).A00(new C42332K3l(c38823Iad, settableFutureA0f2, strA0z, 0));
            C1E6.A0C(c38823Iad.A01, new KJT(c38823Iad, c119495kEALp, settableFutureA0f, threadKey, anonymousClass473, str2, 0, z), settableFutureA0f2);
            return settableFutureA0f;
        } catch (Exception e) {
            C18960nH.A0Q("ShareLocationRequestHandler", e, "\u1f527 [stopLiveLocationForRecipient] Error in stop live location orchestration");
            GSH.A02(FN3.A0T, settableFutureA0f);
            return settableFutureA0f;
        }
    }
}
