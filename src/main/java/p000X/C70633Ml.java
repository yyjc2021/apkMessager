package p000X;

import android.view.Choreographer;

/* renamed from: X.3Ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70633Ml {
    public static final void hookDoFrame(Choreographer choreographer, long j, int i) {
        C0CT.A01(262144L, "doFrame", 1052786259);
        throw AnonymousClass001.A0T("Stub!");
    }

    public static final void hookRun(Object obj, long j) {
        C0CT.A01(262144L, "CallbackRun", -410036786);
        originalRun(obj, j);
        throw C0RU.createAndThrow();
    }

    public static final void hookScheduleVsyncLocked(Choreographer choreographer) {
        C0CT.A01(262144L, "scheduleVsyncLocked", -933549441);
        originalScheduleVsyncLocked(choreographer);
        throw C0RU.createAndThrow();
    }

    public static final void originalDoFrame(Choreographer choreographer, long j, int i) {
        throw AnonymousClass001.A0T("Stub!");
    }

    public static final void originalRun(Object obj, long j) {
        throw AnonymousClass001.A0T("Stub!");
    }

    public static final void originalScheduleVsyncLocked(Choreographer choreographer) {
        throw AnonymousClass001.A0T("Stub!");
    }
}
