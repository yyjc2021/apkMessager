package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptAnnotationConstants;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.SSz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56716SSz extends AbstractC56275RzR implements FOAMessagingAiVoicePromptLogger {
    public AbstractC56274RzQ A00;
    public C142236l4 A01;
    public AnonymousClass473 A02;
    public AtomicBoolean A03;

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateContextTokenList(C06E c06e) {
        C24750yX.A0G(c06e, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = c06e.iterator();
        while (it.hasNext()) {
            Object obj = ((C03R) it.next()).first;
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.CONTEXT_TOKEN_LIST.getAnnotation(), (String[]) arrayListA0t.toArray(new String[0]));
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateIsFirstUserPrompt() {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.IS_FIRST_USER_PROMPT.getAnnotation(), true);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateIsProactivePrompt(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.IS_PROACTIVE_PROMPT.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateLastContextToken(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.LAST_CONTEXT_TOKEN.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateLocalCallId(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.LOCAL_CALL_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateTurnId(String str) {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.TURN_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Integer getInstanceKey() {
        return Integer.valueOf(this.A01.A06);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public EnumC142226l3 getMarkerStatus() {
        C142236l4 c142236l4 = this.A01;
        return AbstractC56275RzR.A02(this, c142236l4).getMarkerStatus(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Long getStartTimestamp() {
        return this.A01.A02;
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public boolean isFirstResponseReceived() {
        return this.A03.get();
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public boolean isMarkerOn() {
        C142236l4 c142236l4 = this.A01;
        return AbstractC56275RzR.A02(this, c142236l4).isMarkerOn(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void markerPointFirstResponseReceived() {
        if (isFirstResponseReceived()) {
            return;
        }
        AbstractC56275RzR.A03(this.A01, "is_first_response_received", this);
        this.A03.set(true);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void markerPointVoiceSessionStatus(CQB cqb) {
        C142236l4 c142236l4;
        Integer num;
        String str;
        C24750yX.A0G(cqb, 0);
        if (cqb.equals(C25866CHm.A00)) {
            c142236l4 = this.A01;
            num = C0RG.A01;
        } else if (cqb.equals(C25867CHn.A00)) {
            c142236l4 = this.A01;
            num = C0RG.A00;
        } else if (cqb instanceof C25865CHl) {
            c142236l4 = this.A01;
            num = C0RG.A0j;
        } else if (cqb instanceof C25864CHk) {
            c142236l4 = this.A01;
            num = C0RG.A0u;
        } else if (cqb.equals(C25868CHo.A00)) {
            c142236l4 = this.A01;
            num = C0RG.A0C;
        } else if (cqb.equals(C25869CHp.A00)) {
            c142236l4 = this.A01;
            num = C0RG.A0Y;
        } else {
            if (!cqb.equals(C25870CHq.A00)) {
                throw C18N.A16();
            }
            c142236l4 = this.A01;
            num = C0RG.A0N;
        }
        switch (num.intValue()) {
            case 0:
                str = "voice_session_status_connecting";
                break;
            case 1:
                str = "voice_session_status_ambient";
                break;
            case 2:
                str = "voice_session_status_listening";
                break;
            case 3:
                str = "voice_session_status_thinking";
                break;
            case 4:
                str = "voice_session_status_responding";
                break;
            case 5:
                str = "ended";
                break;
            default:
                str = "failure";
                break;
        }
        AbstractC56275RzR.A03(c142236l4, str, this);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onAppBackgrounded(long j) {
        C142236l4 c142236l4 = this.A01;
        if (c142236l4.A0A != C0RG.A01) {
            AbstractC56275RzR.A03(c142236l4, AbstractC142276l8.A00(C0RG.A0Y), this);
            return;
        }
        super.A01.cancelBackgroundForUserFlow(c142236l4, j, null, this);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowCancel(String str) {
        C142236l4 c142236l4 = this.A01;
        AbstractC56275RzR.A02(this, c142236l4).cancelForUserFlow(c142236l4, str, this);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowFail(String str) {
        C24750yX.A0G(str, 0);
        C142236l4 c142236l4 = this.A01;
        C24750yX.A0G(c142236l4, 0);
        super.A01.failForUserFlow(c142236l4, str, this);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void onEndFlowSucceed(String str) {
        C142236l4 c142236l4 = this.A01;
        markerAnnotate(c142236l4, FOAMessagingAiVoicePromptAnnotationConstants.END_REASON.getAnnotation(), str);
        AbstractC56275RzR.A02(this, c142236l4).succeedForUserFlow(c142236l4, this, null);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowTimeout(String str) {
        C24750yX.A0G(str, 0);
        C142236l4 c142236l4 = this.A01;
        C24750yX.A0G(c142236l4, 0);
        super.A01.timeoutForUserFlow(c142236l4, str, this);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onLogClickEnd() {
        C142236l4 c142236l4 = this.A01;
        AbstractC56275RzR.A02(this, c142236l4).logClickEnd(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void onStartFlow(Long l) {
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ == null || !abstractC56274RzQ.onLoggerStarted(this, this.A02)) {
            return;
        }
        C142236l4 c142236l4 = this.A01;
        AbstractC56275RzR.A02(this, c142236l4).startForUserFlow(c142236l4, l != null ? l.longValue() : AwakeTimeSinceBootClock.INSTANCE.now(), -1L, this, null);
    }
}
