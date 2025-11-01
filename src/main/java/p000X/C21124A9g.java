package p000X;

import com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger;

/* renamed from: X.A9g, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21124A9g implements InterfaceC21930Aco {
    public AnalyticsLogger A00;

    @Override // p000X.InterfaceC21930Aco
    public void logEvent(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A00.logRawEvent(str, str2);
    }
}
