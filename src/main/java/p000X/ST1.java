package p000X;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;

/* loaded from: classes11.dex */
public final class ST1 extends AbstractC56274RzQ {
    public ST1() {
        super(false, false);
    }

    public FOAMessagingAiVoiceLogger A00(Integer num) {
        return (FOAMessagingAiVoiceLogger) super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public /* bridge */ /* synthetic */ FOAMessagingPerformanceLogger getLogger(Integer num) {
        return super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public String getTAG() {
        return "FBFOAMessagingAiVoiceLoggingController";
    }
}
