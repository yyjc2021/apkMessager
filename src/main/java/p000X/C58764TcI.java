package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.google.common.base.Preconditions;

/* renamed from: X.TcI */
/* loaded from: classes11.dex */
public final class C58764TcI implements LifecycleOwner {
    public final /* synthetic */ ChatHeadsFullView A00;

    public C58764TcI(ChatHeadsFullView chatHeadsFullView) {
        this.A00 = chatHeadsFullView;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = this.A00.A0L;
        Preconditions.checkNotNull(lifecycleRegistry);
        return lifecycleRegistry;
    }
}
