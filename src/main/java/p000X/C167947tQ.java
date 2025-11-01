package p000X;

import android.os.Bundle;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;

/* renamed from: X.7tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167947tQ implements InterfaceC22131AgH {
    @Override // p000X.InterfaceC22131AgH
    public void ATd(ComposerEvent composerEvent, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, EC8 ec8, EC8 ec82, WeakReference weakReference) {
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0D(bundle);
        ListenableFuture listenableFutureAWD = interfaceC146526si.AWD(bundle);
        ATq(listenableFutureAWD, C0RG.A00, "", weakReference);
        ListenableFuture listenableFutureAWD2 = interfaceC146526si2.AWD(bundle);
        ATq(listenableFutureAWD2, C0RG.A15, "", weakReference);
        ListenableFuture listenableFutureAWD3 = ec8.AWD(bundle);
        ATq(listenableFutureAWD3, C0RG.A0N, "", weakReference);
        ListenableFuture listenableFutureAWD4 = ec82.AWD(bundle);
        ATq(listenableFutureAWD4, C0RG.A0Y, "", weakReference);
        if (composerEvent != null) {
            C1E6.A0D(new AnonymousClass949(weakReference, composerEvent, 10), C1E6.A02(listenableFutureAWD, listenableFutureAWD2, listenableFutureAWD3, listenableFutureAWD4));
        }
    }

    @Override // p000X.InterfaceC22131AgH
    public void ATq(ListenableFuture listenableFuture, Integer num, String str, WeakReference weakReference) {
        C18P.A1I(str, num);
        C24750yX.A0G(listenableFuture, 3);
        C1E6.A0D(new C3VN(num, weakReference, str, 3), listenableFuture);
    }
}
