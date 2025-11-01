package p000X;

import android.database.ContentObserver;

/* loaded from: classes9.dex */
public final class LHP extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        LFu.A06.incrementAndGet();
    }
}
