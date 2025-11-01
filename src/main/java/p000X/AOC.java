package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* loaded from: classes5.dex */
public final class AOC implements InterfaceC878647k {
    public final /* synthetic */ C8LM A00;
    public final /* synthetic */ Collection A01;

    public AOC(C8LM c8lm, Collection collection) {
        this.A00 = c8lm;
        this.A01 = collection;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
        if (interfaceC22266Aim == null) {
            return AbstractC165617oR.A0h(AnonymousClass001.A0P("Cannot remove participant on an ended ConferenceCall"));
        }
        Collection collection = this.A01;
        C24750yX.A0G(collection, 0);
        ((C8LA) interfaceC22266Aim).A00.CpN(AnonymousClass001.A0v(collection));
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }
}
