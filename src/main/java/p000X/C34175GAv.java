package p000X;

import android.app.Activity;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.GAv */
/* loaded from: classes7.dex */
public final class C34175GAv {
    public final /* synthetic */ InterfaceC36379HQe A00;
    public final /* synthetic */ HPJ A01;
    public final /* synthetic */ LobbyRootView A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ String A04;

    public C34175GAv(InterfaceC36379HQe interfaceC36379HQe, HPJ hpj, LobbyRootView lobbyRootView, Boolean bool, String str) {
        this.A02 = lobbyRootView;
        this.A01 = hpj;
        this.A00 = interfaceC36379HQe;
        this.A03 = bool;
        this.A04 = str;
    }

    public void A00() {
        ListenableFuture listenableFutureA02;
        C0M4 c0m4;
        Executor executor;
        int i;
        boolean z = !this.A00.BYq();
        Integer numAQk = this.A01.AQk(z);
        Integer num = C0RG.A00;
        LobbyRootView lobbyRootView = this.A02;
        if (numAQk == num) {
            C273418w.A0G(lobbyRootView.A0J);
            listenableFutureA02 = ((C8GQ) C273418w.A0D(lobbyRootView.A0A)).A03((Activity) AnonymousClass039.A00(lobbyRootView.getContext(), Activity.class), null, "lobby_rootview_toggle", false, false);
            c0m4 = lobbyRootView.A0P.A00;
            executor = (Executor) c0m4.get();
            i = 63;
        } else {
            C273418w.A0G(lobbyRootView.A0S);
            listenableFutureA02 = ((C8GQ) C273418w.A0D(lobbyRootView.A0A)).A02("lobby_rootview_toggle");
            c0m4 = lobbyRootView.A0P.A00;
            executor = (Executor) c0m4.get();
            i = 64;
        }
        EDM.A02(listenableFutureA02, lobbyRootView, executor, i);
        C2AA.A02(ECW.A01(new C22409Al9(9, this, z), 33), listenableFutureA02, (Executor) c0m4.get());
    }
}
