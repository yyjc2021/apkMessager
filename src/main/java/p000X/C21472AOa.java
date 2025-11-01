package p000X;

import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler;

/* renamed from: X.AOa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21472AOa implements OXG {
    public final /* synthetic */ P2mBloksAsyncControllerXmaHandler A00;

    public C21472AOa(P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler) {
        this.A00 = p2mBloksAsyncControllerXmaHandler;
    }

    @Override // p000X.OXG
    public void onFailure(Throwable th) {
        P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler = this.A00;
        p2mBloksAsyncControllerXmaHandler.A04 = false;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = p2mBloksAsyncControllerXmaHandler.A01;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
        p2mBloksAsyncControllerXmaHandler.A01 = null;
    }

    @Override // p000X.OXG
    public void onSuccess() {
        P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler = this.A00;
        p2mBloksAsyncControllerXmaHandler.A04 = false;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = p2mBloksAsyncControllerXmaHandler.A01;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
        p2mBloksAsyncControllerXmaHandler.A01 = null;
    }
}
