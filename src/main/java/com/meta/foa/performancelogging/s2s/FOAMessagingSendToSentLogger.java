package com.meta.foa.performancelogging.s2s;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import p000X.C85633yo;

/* loaded from: classes4.dex */
public interface FOAMessagingSendToSentLogger extends FOAMessagingPerformanceLogger {
    void onDropFlow();

    void onEndFlowSucceed(String str);

    void onStartFlow();

    void onStartFlowWithQPLJoin(C85633yo c85633yo);

    void restartComponentAttribution();

    void stopComponentAttribution();

    void timeOutS2SAtAppLayer();
}
