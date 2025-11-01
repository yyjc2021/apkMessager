package p000X;

import com.facebook.pando.PandoRealtimeInfoJNI;

/* renamed from: X.4Uc */
/* loaded from: classes3.dex */
public final class C4Uc {
    public final PandoRealtimeInfoJNI forLiveQuery(String str) {
        return new PandoRealtimeInfoJNI(str, "");
    }

    public final PandoRealtimeInfoJNI forSubscription(String str) {
        C24750yX.A0G(str, 0);
        return new PandoRealtimeInfoJNI(str);
    }

    public final PandoRealtimeInfoJNI forLiveQuery(String str, String str2) {
        C24750yX.A0G(str2, 1);
        return new PandoRealtimeInfoJNI(str, str2);
    }
}
