package p000X;

import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.simplejni.NativeHolder;
import java.util.concurrent.Executor;

/* renamed from: X.4Dp */
/* loaded from: classes3.dex */
public abstract class AbstractC89134Dp extends MailboxObservableImpl implements InterfaceC90664Ky {
    public NativeHolder A00;
    public boolean A01;

    public AbstractC89134Dp(Executor executor) {
        super(new C63132tN(executor, false));
    }

    public abstract C4AO A00();

    public synchronized void A01(NativeHolder nativeHolder) {
        if (nativeHolder == null) {
            C1RM.A00(nativeHolder);
            throw C0RU.createAndThrow();
        }
        this.A00 = nativeHolder;
    }

    @Override // p000X.InterfaceC90664Ky
    public final synchronized C4AO DGk() {
        this.A01 = true;
        removeAllResultCallbacks();
        this.mResult = null;
        this.mSetResult = false;
        return A00();
    }

    @Override // com.facebook.msys.mca.MailboxObservableImpl
    public final synchronized boolean isDisabled() {
        return this.A01;
    }
}
