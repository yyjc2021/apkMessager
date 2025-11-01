package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.7n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC164947n1 {
    long currentMonotonicTimestampNanos();

    boolean isMarkerOn(int i);

    void markerAnnotate(int i, String str, int i2);

    void markerAnnotate(int i, String str, long j);

    void markerAnnotate(int i, String str, String str2);

    void markerAnnotate(int i, String str, boolean z);

    void markerEnd(int i, short s);

    void markerEnd(int i, short s, long j, TimeUnit timeUnit);

    void markerPoint(int i, String str);

    void markerStart(int i);
}
