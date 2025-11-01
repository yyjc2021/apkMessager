package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.0Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC09520Lc {
    public static final int[] A00 = {-1};

    AnonymousClass058 getListenerFlags();

    AnonymousClass055 getListenerMarkers();

    String getName();

    void onMarkEvent(InterfaceC09780Mr interfaceC09780Mr);

    void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr);

    void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr);

    void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z, int i);

    void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr);

    void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr);

    void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr);

    void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger);
}
