package p000X;

import androidx.lifecycle.Lifecycle;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import com.facebook.smartcapture.view.SelfieCaptureActivity;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes10.dex */
public final class QPL {
    public final /* synthetic */ C52801Ptc A00;
    public final /* synthetic */ R2L A01;

    public QPL(C52801Ptc c52801Ptc, R2L r2l) {
        this.A01 = r2l;
        this.A00 = c52801Ptc;
    }

    public void A00(SelfieEvidence selfieEvidence) {
        BigDecimal scale;
        C24750yX.A0G(selfieEvidence, 0);
        R2L r2l = this.A01;
        Integer num = r2l.A0M;
        if (num == C0RG.A0N || num == C0RG.A0C) {
            this.A00.A00();
            return;
        }
        r2l.A0U = false;
        Float f = selfieEvidence.A01;
        InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry = r2l.A0E.addEntry("VIDEO_RECORDED");
        if (f == null) {
            scale = null;
        } else {
            scale = BigDecimal.valueOf(f.floatValue()).setScale(2, RoundingMode.HALF_UP);
            C24750yX.A0C(scale);
        }
        logEntryBuilderAddEntry.put(TraceFieldType.Duration, scale);
        logEntryBuilderAddEntry.put("size", selfieEvidence.A05);
        logEntryBuilderAddEntry.put(Property.ICON_TEXT_FIT_WIDTH, selfieEvidence.A04);
        logEntryBuilderAddEntry.put(Property.ICON_TEXT_FIT_HEIGHT, selfieEvidence.A03);
        logEntryBuilderAddEntry.put(TraceFieldType.Bitrate, selfieEvidence.A02);
        logEntryBuilderAddEntry.submit();
        InterfaceC55915RsI interfaceC55915RsIA00 = R2L.A00(r2l);
        if (interfaceC55915RsIA00 != null) {
            SelfieCaptureActivity selfieCaptureActivity = (SelfieCaptureActivity) interfaceC55915RsIA00;
            if (selfieCaptureActivity.A05 == null) {
                C24750yX.A0O("cameraOverlayFragment");
                throw C0RU.createAndThrow();
            }
            if (selfieCaptureActivity.A2e().A0Y) {
                AnonymousClass001.A09().postDelayed(new RRK(selfieEvidence, selfieCaptureActivity), 750L);
            } else {
                SelfieCaptureActivity.A0A(selfieEvidence, selfieCaptureActivity);
            }
        }
    }

    public void A01(Exception exc) {
        R2L r2l = this.A01;
        r2l.A0U = false;
        r2l.A0M = C0RG.A0j;
        r2l.A0F.logError("Selfie presenter: capture fail", exc);
        Object objA00 = R2L.A00(r2l);
        if (objA00 != null) {
            BaseSelfieCaptureActivity baseSelfieCaptureActivity = (BaseSelfieCaptureActivity) objA00;
            C24750yX.A0G(C0RG.A01, 0);
            if (baseSelfieCaptureActivity.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                baseSelfieCaptureActivity.finish();
            } else {
                baseSelfieCaptureActivity.A2j("Capture failed after onPause", null);
            }
        }
    }
}
