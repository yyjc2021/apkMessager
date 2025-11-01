package p000X;

import android.graphics.Color;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.28Q */
/* loaded from: classes2.dex */
public final class C28Q implements InterfaceC882049a {
    public static final C28R A08 = new C28R("Threads Fetch Web", "FQL/GQL fetches related to threads/messages", Color.argb(255, 255, 165, 0));
    public static final C28R A07 = new C28R("Threads Fetch DB", "Thread operations at DB level", -65281);
    public static final C28R A05 = new C28R("Threads Fetch Cache", "Thread operations Cache level", -7829368);
    public static final C28R A06 = new C28R("Threads Fetch Caller", "Thread operations' callers", -16777216);
    public static final C28R A02 = new C28R("Delta", "Deltas from the sync protocol", Color.argb(255, 0, 200, 0));
    public static final C28R A03 = new C28R("Sync Exception", "Uncaught exceptions from the sync protocol", -65536);
    public static final C28R A04 = new C28R("Sync network", "Sync connection events (i.e. get_diffs)", -16776961);
    public static final C28R A00 = new C28R("Carrier Messaging", "Messages/threads created by carrier messaging", -65536);
    public static final C28R A01 = new C28R("Secure Message over whatsapp", "Secure messages sent or received by whatsapp infra", -16711936);

    @Override // p000X.InterfaceC882049a
    public ImmutableSet BHo() {
        ImmutableSet immutableSetA07 = ImmutableSet.A07(A08, A07, A05, A06, A02, A03, A04, A00, A01);
        C24750yX.A0C(immutableSetA07);
        return immutableSetA07;
    }
}
