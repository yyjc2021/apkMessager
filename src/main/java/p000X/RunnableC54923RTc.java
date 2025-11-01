package p000X;

import com.facebook.papaya.client.PapayaJNI;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.RTc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class RunnableC54923RTc implements Runnable {
    public static final String __redex_internal_original_name = "Papaya$$ExternalSyntheticLambda5";
    public final /* synthetic */ InterfaceC164607mT A00;
    public final /* synthetic */ C118685iS A01;
    public final /* synthetic */ SettableFuture A02;

    public /* synthetic */ RunnableC54923RTc(InterfaceC164607mT interfaceC164607mT, C118685iS c118685iS, SettableFuture settableFuture) {
        this.A01 = c118685iS;
        this.A00 = interfaceC164607mT;
        this.A02 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C118685iS c118685iS = this.A01;
        InterfaceC164607mT interfaceC164607mT = this.A00;
        SettableFuture settableFuture = this.A02;
        c118685iS.A00.A00();
        PapayaJNI.submitExecutor(interfaceC164607mT.getName(), "federated");
        settableFuture.set(AnonymousClass001.A0K());
    }
}
