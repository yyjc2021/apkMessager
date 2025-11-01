package com.meta.foa.performancelogging;

import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC56275RzR;
import p000X.C142236l4;
import p000X.C85633yo;
import p000X.EnumC142226l3;

/* loaded from: classes11.dex */
public interface FOAMessagingPerformanceLoggerImplInterface {
    void addMarkerPointsForStart(C142236l4 c142236l4, long j, long j2);

    void annotateRepeatablePoints(C142236l4 c142236l4, String str);

    void cancel(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR);

    void cancel(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void cancelAccountSwitch(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR);

    void cancelBackground(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR);

    void cancelBackgroundForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR);

    void cancelForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR);

    void cancelForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void cancelInternal(C142236l4 c142236l4, short s, String str, long j, AbstractC56275RzR abstractC56275RzR);

    void cancelNavigation(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void componentAttributionLoggerDrop(C142236l4 c142236l4);

    void componentAttributionLoggerEnd(C142236l4 c142236l4);

    void componentAttributionLoggerStart(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR);

    void crucialMarkerAnnotate(C142236l4 c142236l4, String str, int i);

    void crucialMarkerAnnotate(C142236l4 c142236l4, String str, String str2);

    void drop(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR);

    void dropForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR);

    void fail(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR);

    void fail(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void failForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    String getIndexPostfix(String str, Boolean bool, long j);

    void getMarkerEditorAndExecute(C142236l4 c142236l4, Function1 function1);

    EnumC142226l3 getMarkerStatus(C142236l4 c142236l4);

    long getStartTimestamp(long j, long j2, boolean z);

    void idle(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    boolean isMarkerOn(C142236l4 c142236l4);

    boolean isTouchUpTimestampValid(long j, long j2);

    void logAggregatedSubspan(C142236l4 c142236l4);

    void logClickEnd(C142236l4 c142236l4);

    void logError(String str);

    void logExtraAnnotations(C142236l4 c142236l4);

    void logWarning(String str);

    void logWarningActionNotAvailable(String str, String str2, C142236l4 c142236l4);

    void markerAnnotate(C142236l4 c142236l4, String str, double d);

    void markerAnnotate(C142236l4 c142236l4, String str, int i);

    void markerAnnotate(C142236l4 c142236l4, String str, long j);

    void markerAnnotate(C142236l4 c142236l4, String str, String str2);

    void markerAnnotate(C142236l4 c142236l4, String str, boolean z);

    void markerAnnotate(C142236l4 c142236l4, String str, String[] strArr);

    void markerPoint(C142236l4 c142236l4, long j, String str, String str2, Boolean bool);

    void markerPoint(C142236l4 c142236l4, String str, String str2);

    void markerPointEnd(C142236l4 c142236l4, long j, String str, String str2);

    void markerPointEnd(C142236l4 c142236l4, String str, String str2);

    void markerPointStart(C142236l4 c142236l4, long j, String str, String str2);

    void markerPointStart(C142236l4 c142236l4, String str, String str2);

    void onFinishLogging(C142236l4 c142236l4, long j, String str, boolean z, String str2, AbstractC56275RzR abstractC56275RzR);

    void restartComponentAttribution(C142236l4 c142236l4);

    void start(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR);

    void start(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR);

    void startForUserFlow(C142236l4 c142236l4, long j, long j2, AbstractC56275RzR abstractC56275RzR, String str);

    void startForUserFlow(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR);

    void startWithQPLJoin(C142236l4 c142236l4, long j, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR);

    void startWithQPLJoin(C142236l4 c142236l4, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR);

    void stopComponentAttribution(C142236l4 c142236l4);

    void succeed(C142236l4 c142236l4, long j, String str, String str2, AbstractC56275RzR abstractC56275RzR);

    void succeed(C142236l4 c142236l4, String str, String str2, AbstractC56275RzR abstractC56275RzR);

    void succeedForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR, Long l);

    void timeout(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR);

    void timeout(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void timeoutForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR);

    void updateQPLInstance(QuickPerformanceLogger quickPerformanceLogger);
}
