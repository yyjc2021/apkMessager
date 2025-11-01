package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;

/* loaded from: classes8.dex */
public abstract class JDI {
    public static final boolean A00(LiveLocationSession liveLocationSession) {
        long j = liveLocationSession.A01;
        return j == -1 || j > System.currentTimeMillis();
    }
}
