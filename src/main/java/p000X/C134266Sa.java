package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134266Sa implements LifecycleOwner {
    public boolean A00;
    public boolean A01;
    public ThreadKey A02;
    public final LifecycleRegistry A03 = new LifecycleRegistry(this);
    public final InterfaceC163687kr A04;

    public C134266Sa(InterfaceC163687kr interfaceC163687kr) {
        this.A04 = interfaceC163687kr;
    }

    public static final void A00(C134266Sa c134266Sa) {
        C02M.A05("ThreadLifecycleAdapter.dispatchInvisible", 1570109901);
        try {
            c134266Sa.A03.setCurrentState(Lifecycle.State.CREATED);
            InterfaceC163687kr interfaceC163687kr = c134266Sa.A04;
            ThreadKey threadKey = c134266Sa.A02;
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC163687kr.CZx(threadKey);
            C02M.A00(-1641923937);
        } catch (Throwable th) {
            C02M.A00(1130561021);
            throw th;
        }
    }

    public static final void A01(C134266Sa c134266Sa) {
        C02M.A05("ThreadLifecycleAdapter.dispatchVisible", 1364140443);
        try {
            InterfaceC163687kr interfaceC163687kr = c134266Sa.A04;
            ThreadKey threadKey = c134266Sa.A02;
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC163687kr.CZw(threadKey);
            c134266Sa.A03.setCurrentState(Lifecycle.State.RESUMED);
            C02M.A00(-1342914744);
        } catch (Throwable th) {
            C02M.A00(-1343883276);
            throw th;
        }
    }

    public final void A02() {
        int i;
        C02M.A05("ThreadLifecycleAdapter.onThreadUnset", 1799350608);
        try {
            if (this.A01) {
                this.A01 = false;
                if (this.A00) {
                    A00(this);
                }
                this.A02 = null;
                i = 1025397752;
            } else {
                i = 315551303;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1745075487);
            throw th;
        }
    }

    public final void A03(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C02M.A05("ThreadLifecycleAdapter.onThreadKeySet", 963366090);
        try {
            if (this.A01) {
                throw C18N.A0k();
            }
            this.A01 = true;
            this.A02 = threadKey;
            if (this.A00) {
                A01(this);
            }
            C02M.A00(508342067);
        } catch (Throwable th) {
            C02M.A00(-1758198504);
            throw th;
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A03;
    }
}
