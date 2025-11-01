package p000X;

import android.database.ContentObserver;

/* loaded from: classes9.dex */
public final class LHQ extends ContentObserver {
    public final /* synthetic */ C49898O2z A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHQ(C49898O2z c49898O2z) {
        super(null);
        this.A00 = c49898O2z;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.A00.A06.set(true);
    }
}
