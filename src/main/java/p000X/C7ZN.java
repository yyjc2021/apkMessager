package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.7ZN */
/* loaded from: classes4.dex */
public final class C7ZN {
    public final C273418w A00 = C273518x.A00(16494);

    public final void A00(String str, String str2, String str3, String str4) {
        if (AbstractC131976Ja.A00()) {
            C273418w.A0C(this.A00).markEventBuilder(1900625, "reset_transition").annotate(TraceFieldType.VideoId, str).annotate("player_origin", str2).annotate("transition_state_id", str3).annotate("destination_state_id", str4).report();
        }
    }
}
