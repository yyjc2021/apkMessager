package com.facebook.p104rp.platform.metaai.messenger;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26055CPy;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AnonymousClass001;
import p000X.BWA;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WF;
import p000X.C185578o2;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22471AmB;
import p000X.C22689App;
import p000X.C22712AqD;
import p000X.C23900BQd;
import p000X.C24750yX;
import p000X.C25815CEb;
import p000X.C25819CEh;
import p000X.C26198CYe;
import p000X.C273418w;
import p000X.C43021uj;
import p000X.CEX;
import p000X.CEY;
import p000X.CEZ;
import p000X.D9q;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30131E9r;
import p000X.InterfaceC880948m;
import p000X.TFD;
import p000X.TUi;

/* loaded from: classes6.dex */
public final class MessengerMetaAiRealTimeSessionController implements InterfaceC30131E9r {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C25819CEh A08;
    public D9q A09;
    public C0K4 A0A;
    public C0K4 A0B;
    public C0K4 A0C;
    public C0K4 A0D;
    public C0K4 A0E;
    public C0K4 A0F;
    public C0K4 A0G;
    public InterfaceC880948m A0H;
    public InterfaceC880948m A0I;

    @Override // p000X.InterfaceC30131E9r
    public MetaAiRsysSdkRealTimeSession Ahw() {
        return ((MetaAiRsysSdk) this.A0F.getValue()).A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01c7  */
    @Override // p000X.InterfaceC30131E9r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DCm(C23900BQd c23900BQd, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00;
        MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession;
        if (C22712AqD.A02(29, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 29);
            }
        }
        Object objA01 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            fOAMessagingAiVoiceLoggerA00 = TUi.A00(fbUserSession);
            CEX cexA00 = ((MetaAiRsysSdk) this.A0F.getValue()).A00(c23900BQd);
            boolean zA1V = AbstractC22361AkM.A1V(c23900BQd.A01);
            if (cexA00 == null) {
                if (fOAMessagingAiVoiceLoggerA00 == null || !fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                    fOAMessagingAiVoiceLoggerA00 = TUi.A01(fbUserSession);
                    fOAMessagingAiVoiceLoggerA00.onStartFlow(c23900BQd.A04);
                    fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionStart();
                    fOAMessagingAiVoiceLoggerA00.annotateEntryPoint(c23900BQd.A0A);
                    fOAMessagingAiVoiceLoggerA00.annotateIsConsentFlow(false);
                } else {
                    fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionStart();
                    fOAMessagingAiVoiceLoggerA00.annotateEntryPoint(c23900BQd.A0A);
                }
                fOAMessagingAiVoiceLoggerA00.annotateHasMicPermissionFlowTriggered(!zA1V);
            }
            String str = c23900BQd.A09;
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartConnectFunnel();
            }
            ConnectFunnel.CProxy.startWithProxy((ConnectFunnelProxy) this.A0C.getValue(), str, 2, null, null);
            ConnectFunnel.CProxy.annotateMultipleTyped(str, C18O.A0x(20, "meta_ai_call_controller"), C18O.A0x(16, true), null);
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartSessionWithRsysSdk();
            }
            MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) this.A0F.getValue();
            TFD tfd = (TFD) this.A0B.getValue();
            C22712AqD.A00(this, c23900BQd, fOAMessagingAiVoiceLoggerA00, c22712AqD, 1);
            objA01 = metaAiRsysSdk.A01(tfd, c23900BQd, c22712AqD);
            if (objA01 == c0ay) {
                return c0ay;
            }
            messengerMetaAiRealTimeSessionController = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            fOAMessagingAiVoiceLoggerA00 = (FOAMessagingAiVoiceLogger) c22712AqD.A03;
            c23900BQd = (C23900BQd) c22712AqD.A02;
            messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) c22712AqD.A01;
            C0AX.A01(objA01);
        }
        AbstractC26055CPy abstractC26055CPy = (AbstractC26055CPy) objA01;
        boolean z = abstractC26055CPy instanceof CEY;
        if (z) {
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionSuccess();
            }
            if (c23900BQd.A0G) {
                ((C185578o2) messengerMetaAiRealTimeSessionController.A0G.getValue()).A06(c23900BQd.A09, null);
            }
        } else {
            String str2 = C24750yX.areEqual(abstractC26055CPy, C25815CEb.A00) ? "voip_active" : abstractC26055CPy instanceof CEX ? "other_meta_ai_session_active" : C24750yX.areEqual(abstractC26055CPy, CEZ.A00) ? "no_microphone_permission" : "";
            ConnectFunnel.CProxy.fail(c23900BQd.A09, "start_session_failure", str2);
            if (!(abstractC26055CPy instanceof CEX) && fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.onEndFlowFail(str2);
            }
        }
        if (!z) {
            if (abstractC26055CPy instanceof CEX) {
                metaAiRsysSdkRealTimeSession = ((CEX) abstractC26055CPy).A00;
            }
            return abstractC26055CPy;
        }
        if (fOAMessagingAiVoiceLoggerA00 != null) {
            fOAMessagingAiVoiceLoggerA00.annotateLocalCallId(((CEY) abstractC26055CPy).A00.A09);
        }
        metaAiRsysSdkRealTimeSession = ((CEY) abstractC26055CPy).A00;
        if (metaAiRsysSdkRealTimeSession != null) {
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartObservingSession();
            }
            InterfaceC880948m interfaceC880948m = messengerMetaAiRealTimeSessionController.A0I;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            Integer num = C0RG.A00;
            messengerMetaAiRealTimeSessionController.A0I = AbstractC42681u7.A02(null, null, new C22471AmB(metaAiRsysSdkRealTimeSession, fOAMessagingAiVoiceLoggerA00, messengerMetaAiRealTimeSessionController, null, 30), AbstractC43031uk.A06(num), 3);
            if (c23900BQd.A0E) {
                messengerMetaAiRealTimeSessionController.A0H = AbstractC42681u7.A02(null, null, new C22689App(messengerMetaAiRealTimeSessionController, null, 29), AbstractC43031uk.A06(num), 3);
            }
            D9q d9q = messengerMetaAiRealTimeSessionController.A09;
            if (d9q != null) {
                if (C18N.A1X(C1CO.A08(), 36325665161239239L)) {
                    ((C26198CYe) C273418w.A0D(d9q.A02)).A01(C18N.A0D(), AbstractC43031uk.A06(num));
                }
                d9q.A0E = true;
            }
            if (!(((C0WF) metaAiRsysSdkRealTimeSession.A0D.getValue()).getValue() instanceof BWA)) {
                C43021uj c43021uj = (C43021uj) C273418w.A0D(messengerMetaAiRealTimeSessionController.A07);
                c43021uj.A02(false);
                AbstractC22352AkD.A1W(c43021uj.A0G, null, metaAiRsysSdkRealTimeSession);
                ((C43021uj) C273418w.A0D(messengerMetaAiRealTimeSessionController.A07)).A0F.D60(null);
            }
        }
        return abstractC26055CPy;
    }
}
