package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Ni */
/* loaded from: classes2.dex */
public final class C30371Ni implements InterfaceC36387HQm {
    public final ReentrantLock A00 = new ReentrantLock();

    @Override // p000X.InterfaceC36387HQm
    public boolean BYu() {
        return this.A00.isHeldByCurrentThread();
    }

    @Override // p000X.InterfaceC36387HQm
    public void Bei(String str) {
        C24750yX.A0G(str, 0);
        this.A00.lock();
    }

    @Override // p000X.InterfaceC36387HQm
    public H97 Ben(final CallerContext callerContext) {
        this.A00.lock();
        return new H97(callerContext, this) { // from class: X.30h
            public final CallerContext A00;
            public final /* synthetic */ C30371Ni A01;

            {
                this.A01 = this;
                this.A00 = callerContext;
            }

            @Override // p000X.H97, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.A01.A00.unlock();
                } catch (IllegalMonitorStateException e) {
                    C18960nH.A0H("MessagingLock", "Failed to unlock", e);
                }
            }
        };
    }

    @Override // p000X.InterfaceC36387HQm
    public void DGb() {
        try {
            this.A00.unlock();
        } catch (IllegalMonitorStateException e) {
            C18960nH.A0H("MessagingLock", "Failed to unlock", e);
        }
    }

    @Override // p000X.InterfaceC36387HQm
    public boolean DGf(String str) {
        C24750yX.A0G(str, 0);
        ReentrantLock reentrantLock = this.A00;
        if (!reentrantLock.isHeldByCurrentThread()) {
            return false;
        }
        try {
            reentrantLock.unlock();
            return true;
        } catch (IllegalMonitorStateException e) {
            C18960nH.A0H("MessagingLock", "Failed to unlock", e);
            return false;
        }
    }
}
