package p000X;

import android.os.IBinder;

/* renamed from: X.Jvo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42121Jvo implements IBinder.DeathRecipient {
    public final /* synthetic */ J67 A00;

    public C42121Jvo(J67 j67) {
        this.A00 = j67;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        C39705ItX.A00.mo1e("MwaLinkLeaseClient", "MWA binder service died.");
        this.A00.A05.invoke();
    }
}
