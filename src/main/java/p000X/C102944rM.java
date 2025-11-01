package p000X;

import java.util.concurrent.locks.LockSupport;

/* renamed from: X.4rM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102944rM extends AbstractC63412tu {
    public final AbstractC42781uH A00;
    public final Thread A01;

    public C102944rM(Thread thread, InterfaceC09530Lf interfaceC09530Lf, AbstractC42781uH abstractC42781uH) {
        super(interfaceC09530Lf, true);
        this.A01 = thread;
        this.A00 = abstractC42781uH;
    }

    @Override // p000X.AbstractC879847y
    public void A0L(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.A01;
        if (C24750yX.areEqual(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }

    @Override // p000X.AbstractC879847y
    public boolean A0S() {
        return true;
    }
}
