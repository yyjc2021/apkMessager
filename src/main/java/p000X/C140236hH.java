package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.facebook.performancelogging.FBFOAMessagingPerformanceLoggingController;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;

/* renamed from: X.6hH */
/* loaded from: classes4.dex */
public final class C140236hH extends FBFOAMessagingPerformanceLoggingController {
    public FBFOAMessagingSendToSentLogger A00(Integer num) {
        return (FBFOAMessagingSendToSentLogger) super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public /* bridge */ /* synthetic */ FOAMessagingPerformanceLogger getLogger(Integer num) {
        return super.getLogger(num);
    }

    @Override // com.meta.foa.facebook.performancelogging.FBFOAMessagingPerformanceLoggingController, p000X.AbstractC56274RzQ
    public String getTAG() {
        return "FBFOAMessagingSendToSentLoggingController";
    }

    @Override // com.meta.foa.facebook.performancelogging.FBFOAMessagingPerformanceLoggingController
    public AbstractC89664Gf provideFOAMobileBoostOptimization(FbUserSession fbUserSession) {
        final InterfaceC90164Io interfaceC90164IoA0A = C1CO.A0A(fbUserSession);
        return new AbstractC89664Gf() { // from class: X.4QW
        };
    }
}
