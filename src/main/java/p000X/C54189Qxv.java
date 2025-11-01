package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Qxv */
/* loaded from: classes10.dex */
public final class C54189Qxv implements DefaultLifecycleObserver, LifecycleObserver {
    public FbUserSession A00;
    public D51 A01;
    public C52944Pw6 A02;
    public C208509vS A03;
    public C52730PsO A04;

    public void A00() {
        CountDownLatch countDownLatch;
        C52730PsO c52730PsO = this.A04;
        if (c52730PsO != null) {
            QH1 qh1 = c52730PsO.A0C;
            Object objA0n = AbstractC50866Og1.A0n(qh1, QH1.A0F);
            boolean zA1U = AnonymousClass001.A1U(objA0n != null ? objA0n : false);
            Object objA0n2 = AbstractC50866Og1.A0n(qh1, QH1.A0E);
            int iA01 = AnonymousClass001.A01(objA0n2 != null ? objA0n2 : 0);
            c52730PsO.A08.destroy();
            if (!zA1U || (countDownLatch = ((C51665OxI) c52730PsO.A0A).A0B) == null) {
                return;
            }
            try {
                countDownLatch.await(iA01, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 0);
        A00();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
