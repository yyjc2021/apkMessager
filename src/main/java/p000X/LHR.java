package p000X;

import android.database.ContentObserver;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LHR extends ContentObserver {
    public final /* synthetic */ C48692NKt A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHR(C48692NKt c48692NKt) {
        super(null);
        this.A00 = c48692NKt;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        C48692NKt c48692NKt = this.A00;
        synchronized (c48692NKt.A02) {
            c48692NKt.A05 = null;
            LFu.A06.incrementAndGet();
        }
        synchronized (c48692NKt) {
            Iterator it = c48692NKt.A03.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("zza");
            }
        }
    }
}
