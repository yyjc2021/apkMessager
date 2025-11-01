package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;

/* renamed from: X.71V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71V implements InterfaceC30112E8y {
    public final ThreadKey A00;
    public final C146646su A01;
    public final InterfaceC146526si A02;
    public final InterfaceC146526si A03;
    public final EC8 A04;
    public final ExecutorService A05;

    public C71V(ThreadKey threadKey, C146646su c146646su, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, EC8 ec8, ExecutorService executorService) {
        C24750yX.A0G(executorService, 4);
        this.A01 = c146646su;
        this.A00 = threadKey;
        this.A04 = ec8;
        this.A02 = interfaceC146526si;
        this.A03 = interfaceC146526si2;
        this.A05 = executorService;
    }

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        SettableFuture settableFutureA0f = C18N.A0f();
        SettableFuture settableFutureA0f2 = C18N.A0f();
        InterfaceC146526si interfaceC146526si = this.A02;
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0D(bundle);
        ListenableFuture listenableFutureAWD = interfaceC146526si.AWD(bundle);
        C190818yd c190818yd = new C190818yd(10, settableFutureA0f, this, settableFutureA0f2);
        ExecutorService executorService = this.A05;
        C1E6.A0E(c190818yd, listenableFutureAWD, executorService);
        C1E6.A0E(new AnonymousClass949(settableFutureA0f, this, 11), C1E6.A03(this.A04.AWD(bundle), settableFutureA0f2), executorService);
        return settableFutureA0f;
    }
}
