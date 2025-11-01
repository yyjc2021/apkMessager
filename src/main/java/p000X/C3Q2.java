package p000X;

import android.os.SystemClock;
import java.util.Map;

/* renamed from: X.3Q2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Q2 implements InterfaceC56076RvQ {
    @Override // p000X.InterfaceC56076RvQ
    public void logEvent(String str, Map map) {
        C24750yX.A0G(str, 0);
    }

    @Override // p000X.InterfaceC56076RvQ
    public long now() {
        return SystemClock.elapsedRealtime();
    }
}
