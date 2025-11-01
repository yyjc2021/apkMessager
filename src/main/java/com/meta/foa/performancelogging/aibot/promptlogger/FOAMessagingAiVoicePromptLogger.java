package com.meta.foa.performancelogging.aibot.promptlogger;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import p000X.C06E;
import p000X.CQB;
import p000X.TRe;

/* loaded from: classes6.dex */
public interface FOAMessagingAiVoicePromptLogger extends FOAMessagingPerformanceLogger {
    public static final TRe Companion = TRe.A01;

    void annotateContextTokenList(C06E c06e);

    void annotateIsFirstUserPrompt();

    void annotateIsProactivePrompt(boolean z);

    void annotateLastContextToken(String str);

    void annotateLocalCallId(String str);

    void annotateTurnId(String str);

    boolean isFirstResponseReceived();

    void markerPointFirstResponseReceived();

    void markerPointVoiceSessionStatus(CQB cqb);

    void onEndFlowSucceed(String str);

    void onStartFlow(Long l);
}
