package com.meta.foa.performancelogging;

import p000X.C142236l4;
import p000X.EnumC142226l3;

/* loaded from: classes4.dex */
public interface FOAMessagingPerformanceLogger {
    void crucialMarkerAnnotate(C142236l4 c142236l4, String str, int i);

    void crucialMarkerAnnotate(C142236l4 c142236l4, String str, String str2);

    Integer getInstanceKey();

    EnumC142226l3 getMarkerStatus();

    Long getStartTimestamp();

    boolean isMarkerOn();

    void markerAnnotate(C142236l4 c142236l4, String str, double d);

    void markerAnnotate(C142236l4 c142236l4, String str, int i);

    void markerAnnotate(C142236l4 c142236l4, String str, long j);

    void markerAnnotate(C142236l4 c142236l4, String str, String str2);

    void markerAnnotate(C142236l4 c142236l4, String str, boolean z);

    void markerAnnotate(C142236l4 c142236l4, String str, String[] strArr);

    void markerPoint(C142236l4 c142236l4, long j, String str, String str2, Boolean bool);

    void markerPointEnd(C142236l4 c142236l4, long j, String str, String str2);

    void markerPointStart(C142236l4 c142236l4, long j, String str, String str2);

    void onAppBackgrounded(long j);

    void onAppForegrounded();

    void onEndFlowCancel(String str);

    void onEndFlowFail(String str);

    void onEndFlowTimeout(String str);

    void onLogClickEnd();
}
