package p000X;

import com.facebook.xapp.messaging.composer.text.event.ContentChangedEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.71j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC1511171j implements Runnable {
    public static final String __redex_internal_original_name = "HasContentChangedDelegate";
    public AtomicBoolean A00 = new AtomicBoolean(false);
    public final WeakReference A01;

    public RunnableC1511171j(WeakReference weakReference) {
        this.A01 = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        C137236bs c137236bs = (C137236bs) this.A01.get();
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, ContentChangedEvent.A03);
            this.A00.set(false);
        }
    }
}
