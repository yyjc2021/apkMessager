package com.facebook.smartcapture.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC18140lj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC44812L6r;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0NX;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C62112rg;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90234Iy;

/* loaded from: classes9.dex */
public final class DefaultSmartCaptureLogger implements SmartCaptureLogger {
    public static final String ANNOTATION_KEY_FEATURE = "feature";
    public static final String ANNOTATION_KEY_PRODUCT = "product";
    public final C273418w cardDataLogger$delegate;
    public CommonLoggingFields commonFields;
    public final C1Ae kinjector;
    public final C273418w logger$delegate;
    public final C273418w qpl$delegate;
    public String screen;
    public final C273418w viewerContextManager$delegate;
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(DefaultSmartCaptureLogger.class, "viewerContextManager", "getViewerContextManager()Lcom/facebook/auth/viewercontext/ViewerContextManager;"), new C072509z(DefaultSmartCaptureLogger.class, "logger", "getLogger()Lcom/facebook/analytics/structuredlogger/base/Logger;"), new C072509z(DefaultSmartCaptureLogger.class, "qpl", "getQpl()Lcom/facebook/quicklog/QuickPerformanceLogger;"), new C072509z(DefaultSmartCaptureLogger.class, "cardDataLogger", "getCardDataLogger()Lcom/facebook/smartcapture/logging/CardDataLogger;")};
    public static final Companion Companion = new Companion();

    public DefaultSmartCaptureLogger(C1Ae c1Ae) {
        C24750yX.A0G(c1Ae, 1);
        this.kinjector = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.viewerContextManager$delegate = C273318u.A03(interfaceC76673fl, 65552);
        this.logger$delegate = AbstractC93734aB.A0X();
        this.qpl$delegate = AbstractC165607oQ.A0L();
        this.cardDataLogger$delegate = C273318u.A03(interfaceC76673fl, 132489);
        this.commonFields = CommonLoggingFields.NO_OP_LOGGING_FIELDS;
        this.screen = "";
    }

    private final CardDataLogger getCardDataLogger() {
        return (CardDataLogger) C273418w.A0D(this.cardDataLogger$delegate);
    }

    private final InterfaceC12540aG getLogger() {
        return C273418w.A03(this.logger$delegate);
    }

    private final QuickPerformanceLogger getQpl() {
        return C273418w.A0C(this.qpl$delegate);
    }

    private final InterfaceC90234Iy getViewerContextManager() {
        return (InterfaceC90234Iy) C273418w.A0D(this.viewerContextManager$delegate);
    }

    private final String transformErrorMessage(String str) {
        return str == null ? "empty_message" : AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(AbstractC76803hP.A0I(AbstractC44812L6r.A15(str, "[^A-Za-z0-9_\\- ]")), " ", "_"), "-", "_");
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public CommonLoggingFields getCommonFields() {
        return this.commonFields;
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void logError(String str, Throwable th) {
        C24750yX.A0G(str, 0);
        logError(str, "", th);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void logEvent(String str) {
        C24750yX.A0G(str, 0);
        logEvent(str, null);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void logFederatedAnalyticsCardData(FederatedAnalyticsCardData federatedAnalyticsCardData) {
        C24750yX.A0G(federatedAnalyticsCardData, 0);
        FbUserSession fbUserSession = C19p.A07;
        getCardDataLogger().logFederatedAnalyticsCardData(C1BN.A06(getViewerContextManager()), federatedAnalyticsCardData);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void qplMarkerAnnotate(int i, String str, long j) {
        C24750yX.A0G(str, 1);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(i, str, j);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void qplMarkerEnd(int i, boolean z) {
        C273418w.A0C(this.qpl$delegate).markerEnd(i, z ? (short) 2 : (short) 3);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void qplMarkerStart(int i) {
        C273418w.A0C(this.qpl$delegate).markerStart(i);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(i, "product", this.commonFields.product);
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void setCommonFields(CommonLoggingFields commonLoggingFields) {
        C24750yX.A0G(commonLoggingFields, 0);
        this.commonFields = commonLoggingFields;
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void setCurrentScreen(String str) {
        C24750yX.A0G(str, 0);
        this.screen = str;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void logError(String str, String str2, Throwable th) {
        C24750yX.A0G(str, 0);
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC93744aC.A0f(this.kinjector, 66216)).ACl(transformErrorMessage(str), 33888356);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.A8c("product", this.commonFields.product);
        interfaceC09250JqACl.A8c(ANNOTATION_KEY_FEATURE, this.commonFields.flowType);
        interfaceC09250JqACl.report();
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void logEvent(String str, Map map) {
        HashMap mapA0w;
        String str2;
        C24750yX.A0G(str, 0);
        if (map != null) {
            mapA0w = new HashMap(map);
        } else {
            mapA0w = AnonymousClass001.A0w();
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.logger$delegate), "scp_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            int iOrdinal = this.commonFields.featureLevel.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 1) {
                    str2 = "low";
                } else {
                    str2 = "mid";
                }
            } else {
                str2 = "high";
            }
            c62112rgA0A.A7f("feature_level", str2);
            c62112rgA0A.A7f("flow_type", this.commonFields.flowType);
            c62112rgA0A.A7f("product", this.commonFields.product);
            c62112rgA0A.A6Z(QplEventsProvider.TAG_IDENTIFIER, this.commonFields.getTagsMap());
            AbstractC93734aB.A1L(c62112rgA0A, this.commonFields.sessionId);
            c62112rgA0A.A7f("submission_id", this.commonFields.submissionId);
            mapA0w.put("wizard_screen", this.screen);
            c62112rgA0A.A6Z("event_specific_fields", mapA0w);
            c62112rgA0A.Beo();
        }
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLogger
    public void qplMarkerAnnotate(int i, String str, String str2) {
        C18P.A1I(str, str2);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(i, str, str2);
    }
}
