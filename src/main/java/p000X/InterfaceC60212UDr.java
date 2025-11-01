package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.io.Closeable;

/* renamed from: X.UDr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC60212UDr extends Closeable, LifecycleObserver {
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();
}
