package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceAnnotationConstants;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.SSy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56715SSy extends AbstractC56275RzR implements FOAMessagingAiVoiceLogger {
    public AbstractC56274RzQ A00;
    public C142236l4 A01;
    public AnonymousClass473 A02;
    public Integer A03;
    public Integer A04;
    public Object A05;
    public String A06;
    public AtomicBoolean A07;
    public AtomicBoolean A08;
    public C40933JYn A09;

    public static void A00(AbstractC56275RzR abstractC56275RzR, C142236l4 c142236l4, Integer num) {
        AbstractC56275RzR.A03(c142236l4, AbstractC57727Su5.A00(num), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateAppSessionId(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.APP_SESSION_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateConnectionEndReason(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.CONNECTION_STATE_END_REASON.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateConnectionEndSubreason(String str) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.CONNECTION_STATE_END_SUBREASON.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateEndCallFromBanner() {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.END_CALL_FROM_BANNER.getAnnotation(), true);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateEntryPoint(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.ENTRY_POINT.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateFabAppSessionId(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.FAB_APP_SESSION_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateHasMicPermissionFlowTriggered(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.HAS_MIC_PERMISSION_FLOW_TRIGGERED.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsConnectionDropped(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_CONNECTION_DROPPED.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsConsentFlow(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_CONSENT_FLOW.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsMicPermissionGranted(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_MIC_PERMISSION_GRANTED.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateLocalCallId(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.LOCAL_CALL_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateShouldPrewarmPrerequisites(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.SHOULD_PREWARM_PREREQUISITES.getAnnotation(), true);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateStartSessionResult(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.START_SESSION_RESULT.getAnnotation(), str);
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

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public boolean isFirstUserPrompt() {
        return this.A07.get();
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public boolean isInitialConnectionConnected() {
        return this.A08.get();
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public boolean isMarkerOn() {
        C142236l4 c142236l4 = this.A01;
        return AbstractC56275RzR.A02(this, c142236l4).isMarkerOn(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void isPermissionGranted(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_PERMISSION_GRANTED.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPoint(String str) {
        C24750yX.A0G(str, 0);
        AbstractC56275RzR.A03(this.A01, str, this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointClickBannerEndCall() {
        A00(this, this.A01, C0RG.A0G);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointClickMiniModeEndCall() {
        A00(this, this.A01, C0RG.A09);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowCancel() {
        A00(this, this.A01, C0RG.A0u);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowStart() {
        AbstractC56275RzR.A05(this.A01, AbstractC57727Su5.A00(C0RG.A0j), this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowSuccess() {
        AbstractC56275RzR.A04(this.A01, AbstractC57727Su5.A00(C0RG.A0j), this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointEndObservingSession() {
        A00(this, this.A01, C0RG.A01);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointInitialConnectionStart() {
        AbstractC56275RzR.A05(this.A01, AbstractC57727Su5.A00(C0RG.A0Y), this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointInitialConnectionSuccess() {
        AbstractC56275RzR.A04(this.A01, AbstractC57727Su5.A00(C0RG.A0Y), this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicAccepted() {
        A00(this, this.A01, C0RG.A0I);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicDenied() {
        A00(this, this.A01, C0RG.A0J);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicPermissionFlowStart() {
        A00(this, this.A01, C0RG.A0H);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMiniModeDidAppear() {
        A00(this, this.A01, C0RG.A06);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMiniModeDidDisappear() {
        A00(this, this.A01, C0RG.A07);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointNewVoiceNuxVoiceSelector() {
        A00(this, this.A01, C0RG.A03);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointObserverInitialConnectionConnected() {
        A00(this, this.A01, C0RG.A04);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointShowNewVoiceNux() {
        A00(this, this.A01, C0RG.A1O);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointShowVoiceNux() {
        A00(this, this.A01, C0RG.A02);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartConnectFunnel() {
        A00(this, this.A01, C0RG.A0N);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartObservingSession() {
        A00(this, this.A01, C0RG.A00);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartSessionWithRsysSdk() {
        A00(this, this.A01, C0RG.A0C);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointUserPerceivedConnectionConnected() {
        A00(this, this.A01, C0RG.A05);
        this.A08.set(true);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointUserScrollOnScreenToHideMiniMode() {
        A00(this, this.A01, C0RG.A08);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerClicked() {
        A00(this, this.A01, C0RG.A0F);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerDidAppear() {
        A00(this, this.A01, C0RG.A0D);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerDidDisappear() {
        A00(this, this.A01, C0RG.A0E);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSessionStatus(CZ8 cz8) {
        Integer num;
        C142236l4 c142236l4;
        Integer num2;
        MetaAiBotContent metaAiBotContent;
        C142236l4 c142236l42;
        Integer num3;
        C142236l4 c142236l43;
        Integer num4;
        C24750yX.A0G(cz8, 0);
        C4CT c4ct = cz8.A00;
        MetaAiVoiceState metaAiVoiceState = cz8.A01;
        CQB cqbA00 = D1J.A00(c4ct, metaAiVoiceState);
        int iIntValue = this.A04.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        throw C18N.A16();
                    }
                } else if (C24750yX.areEqual(cqbA00, C25866CHm.A00) || C24750yX.areEqual(cqbA00, C25869CHp.A00) || C24750yX.areEqual(cqbA00, C25870CHq.A00)) {
                    c142236l43 = this.A01;
                    num4 = C0RG.A1G;
                    AbstractC56275RzR.A04(c142236l43, AbstractC57727Su5.A00(num4), this);
                    num = C0RG.A0N;
                } else if (!C24750yX.areEqual(cqbA00, C25868CHo.A00) && !C24750yX.areEqual(cqbA00, C25867CHn.A00) && !(cqbA00 instanceof C25865CHl) && !(cqbA00 instanceof C25864CHk)) {
                    throw C18N.A16();
                }
            } else if (C24750yX.areEqual(cqbA00, C25866CHm.A00) || C24750yX.areEqual(cqbA00, C25868CHo.A00)) {
                c142236l43 = this.A01;
                num4 = C0RG.A15;
                AbstractC56275RzR.A04(c142236l43, AbstractC57727Su5.A00(num4), this);
                num = C0RG.A0N;
            } else if (!C24750yX.areEqual(cqbA00, C25869CHp.A00) && !C24750yX.areEqual(cqbA00, C25870CHq.A00) && !C24750yX.areEqual(cqbA00, C25867CHn.A00) && !(cqbA00 instanceof C25865CHl) && !(cqbA00 instanceof C25864CHk)) {
                throw C18N.A16();
            }
            this.A04 = num;
        } else {
            if (C24750yX.areEqual(cqbA00, C25868CHo.A00)) {
                AbstractC56275RzR.A05(this.A01, AbstractC57727Su5.A00(C0RG.A1G), this);
                num = C0RG.A0C;
            } else if (C24750yX.areEqual(cqbA00, C25869CHp.A00)) {
                AbstractC56275RzR.A05(this.A01, AbstractC57727Su5.A00(C0RG.A15), this);
                num = C0RG.A01;
            } else if (!C24750yX.areEqual(cqbA00, C25866CHm.A00) && !C24750yX.areEqual(cqbA00, C25870CHq.A00) && !C24750yX.areEqual(cqbA00, C25867CHn.A00) && !(cqbA00 instanceof C25865CHl) && !(cqbA00 instanceof C25864CHk)) {
                throw C18N.A16();
            }
            this.A04 = num;
        }
        if (!C24750yX.areEqual(cqbA00, C25866CHm.A00)) {
            if (C24750yX.areEqual(cqbA00, C25867CHn.A00)) {
                c142236l42 = this.A01;
                num3 = C0RG.A00;
            } else if (cqbA00 instanceof C25865CHl) {
                c142236l42 = this.A01;
                num3 = C0RG.A0j;
            } else if (cqbA00 instanceof C25864CHk) {
                c142236l42 = this.A01;
                num3 = C0RG.A0u;
            } else if (C24750yX.areEqual(cqbA00, C25868CHo.A00)) {
                c142236l4 = this.A01;
                num2 = C0RG.A0C;
            } else {
                if (C24750yX.areEqual(cqbA00, C25869CHp.A00)) {
                    C142236l4 c142236l44 = this.A01;
                    AbstractC56275RzR.A03(c142236l44, AbstractC57728Su6.A00(C0RG.A0Y), this);
                    markerPointUserPerceivedConnectionConnected();
                    if (metaAiVoiceState == null || (metaAiBotContent = metaAiVoiceState.botContent) == null || !C18O.A1Y(metaAiBotContent.isProactive, true)) {
                        return;
                    }
                    markerAnnotate(c142236l44, FOAMessagingAiVoiceAnnotationConstants.IS_PROACTIVE_PROMPT.getAnnotation(), true);
                    return;
                }
                if (!C24750yX.areEqual(cqbA00, C25870CHq.A00)) {
                    throw C18N.A16();
                }
                c142236l4 = this.A01;
                num2 = C0RG.A0N;
            }
            AbstractC56275RzR.A03(c142236l42, AbstractC57728Su6.A00(num3), this);
            return;
        }
        c142236l4 = this.A01;
        num2 = C0RG.A01;
        AbstractC56275RzR.A03(c142236l4, AbstractC57728Su6.A00(num2), this);
        markerPointUserPerceivedConnectionConnected();
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSheetDidAppear() {
        A00(this, this.A01, C0RG.A0A);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSheetDidDisappear() {
        A00(this, this.A01, C0RG.A0B);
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

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void onEndFlowSucceed() {
        C142236l4 c142236l4 = this.A01;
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

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void onStartFlow(Long l) {
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ == null || !abstractC56274RzQ.onLoggerStarted(this, this.A02)) {
            return;
        }
        C142236l4 c142236l4 = this.A01;
        AbstractC56275RzR.A02(this, c142236l4).startForUserFlow(c142236l4, l != null ? l.longValue() : AwakeTimeSinceBootClock.INSTANCE.now(), -1L, this, null);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void setIsFirstUserPrompt(boolean z) {
        this.A07.set(z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void trackVoiceResponse(CQB cqb, String str) {
        C24750yX.A0G(cqb, 0);
        synchronized (this.A05) {
            if (!C24750yX.areEqual(this.A06, str)) {
                this.A06 = null;
                this.A03 = C0RG.A00;
            }
            C40933JYn c40933JYn = this.A09;
            if (c40933JYn != null) {
                if (cqb.equals(C25869CHp.A00)) {
                    if (this.A03 == C0RG.A00) {
                        c40933JYn.A01(str);
                        this.A06 = str;
                        this.A03 = C0RG.A01;
                    }
                } else if (cqb.equals(C25866CHm.A00)) {
                    if (this.A03 == C0RG.A01) {
                        c40933JYn.A02(this.A06);
                        this.A06 = null;
                        this.A03 = C0RG.A00;
                    }
                } else if ((cqb instanceof C25865CHl) || (cqb instanceof C25864CHk)) {
                    this.A06 = null;
                    this.A03 = C0RG.A00;
                } else if (!cqb.equals(C25868CHo.A00) && !cqb.equals(C25870CHq.A00) && !cqb.equals(C25867CHn.A00)) {
                    throw C18N.A16();
                }
            }
        }
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void updateLoggingParams(MetaAILoggingParams metaAILoggingParams) {
        C24750yX.A0G(metaAILoggingParams, 0);
        this.A09 = JHM.A00(this.A02, metaAILoggingParams);
    }
}
