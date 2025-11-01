package p000X;

import com.facebook.rsys.syncedclock.gen.SyncedClockCallbacks;
import com.facebook.rsys.syncedclock.gen.SyncedClockProxy;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.9UN */
/* loaded from: classes5.dex */
public final class C9UN extends SyncedClockProxy {
    public final C0M4 A01 = C271818c.A00(16406);
    public final C0M4 A02 = C271818c.A00(16422);
    public final C0M4 A00 = C271818c.A00(65736);

    public C9UN() {
        AbstractC272018e.A05(148115);
        C31891Xb.A01(((C1RO) C272118f.A01(16609)).A00(C1BN.A02()));
    }

    @Override // com.facebook.rsys.syncedclock.gen.SyncedClockProxy
    public void sendGetTimeRequest(long j, SyncedClockCallbacks syncedClockCallbacks) {
        C90X c90x = new C90X(this, syncedClockCallbacks, 10);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("client_time_ms", Long.toString(j)));
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A01.get()).submit(new C90V(this, builder, 4));
        C1E6.A0C(this.A02, new C90X(this, c90x, 11), listenableFutureSubmit);
    }
}
