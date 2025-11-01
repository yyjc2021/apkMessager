package com.facebook.cameracore.mediapipeline.services.analyticslogger.implementation;

import com.facebook.breakpad.BreakpadManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cameracore.logging.crashmetadatalogger.implementation.CameraARCrashMetadataLogger;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.jni.HybridData;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.sql.Timestamp;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18280lx;
import p000X.AbstractC19450o5;
import p000X.AbstractC19630oQ;
import p000X.AnonymousClass001;
import p000X.C174838Ec;
import p000X.C174898El;
import p000X.C18P;
import p000X.C19620oN;
import p000X.C21630ry;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28691Fu;
import p000X.C9YP;
import p000X.MH1;

/* loaded from: classes5.dex */
public class AnalyticsLoggerImpl extends AnalyticsLogger {
    public AndroidAsyncExecutorFactory mAsyncExecutorFactory;
    public C174898El mCameraARAnalyticsLogger;
    public C174838Ec mCameraARBugReportLogger;
    public CameraARCrashMetadataLogger mCrashMetadataLogger;
    public C9YP mEffectStartIntent;
    public MH1 mOptimizedPerfLoggerOption;
    public String mProductName;

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public String getEffectStartIntentString() {
        int iOrdinal = this.mEffectStartIntent.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? XplatRemoteAsset.UNKNOWN : "system" : "user";
    }

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public String getProductName() {
        return this.mProductName;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public XAnalyticsHolder getXAnalytics() {
        C174898El c174898El = this.mCameraARAnalyticsLogger;
        if (c174898El != null) {
            return ((C28691Fu) C273418w.A0D(c174898El.A09)).A03;
        }
        return null;
    }

    public native HybridData initHybrid(AndroidAsyncExecutorFactory androidAsyncExecutorFactory, int i);

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public void logForBugReport(String str, String str2) {
        C174838Ec c174838Ec = this.mCameraARBugReportLogger;
        if (c174838Ec != null) {
            C24750yX.A0I(str, str2);
            Map map = c174838Ec.A01;
            String strA0m = map.containsKey(str) ? AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                ", AnonymousClass001.A0c(str, map), "\n\n                ")) : "";
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('[');
            sbA0k.append(timestamp);
            map.put(str, AbstractC10760Rg.A0Z(strA0m, C18P.A0n("]: ", str2, sbA0k)));
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public void logRawEvent(String str, String str2) {
        C174898El c174898El = this.mCameraARAnalyticsLogger;
        if (c174898El != null) {
            c174898El.A00(str, str2);
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public void logSessionEvent(boolean z) {
        C21630ry c21630ry;
        C174898El c174898El = this.mCameraARAnalyticsLogger;
        if (c174898El != null && !c174898El.A06 && (c21630ry = AbstractC19450o5.A00) != null) {
            ReportFieldString reportFieldString = AbstractC19630oQ.A5H;
            if (z) {
                c21630ry.A01(reportFieldString, c174898El.A00);
                String str = c174898El.A02;
                if (str != null) {
                    c21630ry.A01(AbstractC19630oQ.A5D, str);
                }
                if (c174898El.A03 != null) {
                    ReportFieldString reportFieldStringA01 = C19620oN.A01("CAMERA_CORE_EFFECT_INSTANCE_ID");
                    String str2 = c174898El.A03;
                    C24750yX.A0F(str2);
                    c21630ry.A01(reportFieldStringA01, str2);
                }
                if (BreakpadManager.isActive()) {
                    BreakpadManager.setCustomData("CAMERA_CORE_PRODUCT_NAME", c174898El.A00, new Object[0]);
                    BreakpadManager.setCustomData("CAMERA_CORE_EFFECT_ID", c174898El.A02, new Object[0]);
                    BreakpadManager.setCustomData("CAMERA_CORE_EFFECT_INSTANCE_ID", c174898El.A03, new Object[0]);
                }
                c174898El.A00("camera_ar_session", null);
            } else {
                c21630ry.A00(reportFieldString);
                c21630ry.A00(AbstractC19630oQ.A5D);
                c21630ry.A00(C19620oN.A01("CAMERA_CORE_EFFECT_INSTANCE_ID"));
                if (BreakpadManager.isActive()) {
                    BreakpadManager.removeCustomData("CAMERA_CORE_PRODUCT_NAME");
                    BreakpadManager.removeCustomData("CAMERA_CORE_EFFECT_ID");
                    BreakpadManager.removeCustomData("CAMERA_CORE_EFFECT_INSTANCE_ID");
                }
            }
        }
        CameraARCrashMetadataLogger cameraARCrashMetadataLogger = this.mCrashMetadataLogger;
        if (cameraARCrashMetadataLogger == null || z) {
            return;
        }
        cameraARCrashMetadataLogger.cleanupBreakpadData();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger
    public void setBreakpadData(String str, String str2) {
        CameraARCrashMetadataLogger cameraARCrashMetadataLogger = this.mCrashMetadataLogger;
        if (cameraARCrashMetadataLogger != null) {
            cameraARCrashMetadataLogger.setBreakpadData(str, str2);
        }
    }
}
