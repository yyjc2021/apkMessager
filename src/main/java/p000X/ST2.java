package p000X;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger;

/* loaded from: classes11.dex */
public final class ST2 extends AbstractC56274RzQ {
    public ST2() {
        super(false, false);
    }

    public FOAMessagingAiVoicePromptLogger A00(Integer num) {
        return (FOAMessagingAiVoicePromptLogger) super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public /* bridge */ /* synthetic */ FOAMessagingPerformanceLogger getLogger(Integer num) {
        return super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public String getTAG() {
        return "FOAMessagingAiVoicePromptLoggingController";
    }
}
