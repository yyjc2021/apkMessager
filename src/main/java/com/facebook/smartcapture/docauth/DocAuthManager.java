package com.facebook.smartcapture.docauth;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.jni.HybridData;
import com.facebook.smartcapture.diagnostic.DiagnosticInfo;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.flow.FbCardScannerExperimentConfig;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import java.lang.ref.WeakReference;
import java.util.Map;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC54009Qli;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.EnumC52175Pef;
import p000X.InterfaceC55939Rsq;
import p000X.Pf7;

/* loaded from: classes10.dex */
public final class DocAuthManager {
    public float alignmentScaleX;
    public int bytesPerPixel;
    public final Context context;
    public WeakReference delegate;
    public final IdCaptureConfig idCaptureConfig;
    public boolean isImageProcessingRunning;
    public boolean isNativeLibraryLoaded;
    public final IdCaptureLogger logger;
    public HybridData mHybridData;
    public int previewHeight;
    public Rect previewRegionOfInterest;
    public int previewWidth;

    public DocAuthManager(Context context, IdCaptureConfig idCaptureConfig, IdCaptureLogger idCaptureLogger) {
        AbstractC93764aE.A0j(1, context, idCaptureConfig, idCaptureLogger);
        this.context = context;
        this.idCaptureConfig = idCaptureConfig;
        this.logger = idCaptureLogger;
        this.isImageProcessingRunning = true;
    }

    private final native void initCreditCardScanner(String str, String str2, String str3);

    private final native void initCreditCardScanner(String str, String str2, String str3, int i, float f, boolean z);

    private final native HybridData initHybrid(IdCaptureLogger idCaptureLogger, boolean z, boolean z2, boolean z3, String str);

    private final native DocAuthResult processImageBuffer(byte[] bArr, int i, int i2, float f, int i3, int i4, int i5, int i6, int i7);

    private final boolean shouldRunNativeProcessing() {
        return this.isNativeLibraryLoaded && this.idCaptureConfig.A01() != Pf7.A02;
    }

    public final synchronized void cleanupJNI() {
        HybridData hybridData = this.mHybridData;
        if (hybridData != null) {
            hybridData.resetNative();
        }
        this.mHybridData = null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final synchronized void initJNI(boolean z, boolean z2, Map map) {
        float f;
        boolean z3;
        int i;
        C24750yX.A0G(map, 2);
        try {
            IdCaptureConfig idCaptureConfig = this.idCaptureConfig;
            if (idCaptureConfig.A0M) {
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("smartcapture_id_pt_cc");
            } else if (!idCaptureConfig.A0P && z2) {
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("smartcapture_id_pt");
            } else {
                C20050pB.loadLibrary("smartcapture_id");
            }
            this.isNativeLibraryLoaded = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        cleanupJNI();
        if (shouldRunNativeProcessing()) {
            this.mHybridData = initHybrid(this.logger, this.idCaptureConfig.A0O, z, z2, (String) map.get(EnumC52175Pef.A04));
            if (this.idCaptureConfig.A0M) {
                String str = (String) map.get(EnumC52175Pef.A05);
                String str2 = (String) map.get(EnumC52175Pef.A06);
                String str3 = (String) map.get(EnumC52175Pef.A07);
                IdCaptureExperimentConfigProvider idCaptureExperimentConfigProvider = this.idCaptureConfig.A08;
                if (str != null && str2 != null && str3 != null) {
                    if (idCaptureExperimentConfigProvider == null || !(idCaptureExperimentConfigProvider.AWg() instanceof FbCardScannerExperimentConfig)) {
                        f = 0.8f;
                        z3 = false;
                        i = 1;
                    } else {
                        InterfaceC55939Rsq interfaceC55939RsqAWg = idCaptureExperimentConfigProvider.AWg();
                        C24750yX.A0K(interfaceC55939RsqAWg, "null cannot be cast to non-null type com.facebook.smartcapture.experimentation.CardScannerExperimentConfig");
                        FbCardScannerExperimentConfig fbCardScannerExperimentConfig = (FbCardScannerExperimentConfig) interfaceC55939RsqAWg;
                        i = fbCardScannerExperimentConfig.A01;
                        f = fbCardScannerExperimentConfig.A00;
                        z3 = fbCardScannerExperimentConfig.A03;
                    }
                    initCreditCardScanner(str, str2, str3, i, f, z3);
                }
            }
        } else {
            this.mHybridData = null;
        }
    }

    public void onPreviewBytesPerPixelChanged(int i) {
        this.bytesPerPixel = i;
    }

    public synchronized void onPreviewFrame(byte[] bArr) {
        DiagnosticInfo diagnosticInfo;
        C24750yX.A0G(bArr, 0);
        if (shouldRunNativeProcessing() && this.isImageProcessingRunning && this.mHybridData != null) {
            int i = this.previewWidth;
            int i2 = this.previewHeight;
            float f = this.alignmentScaleX;
            Rect rect = this.previewRegionOfInterest;
            C24750yX.A0F(rect);
            int i3 = rect.left;
            Rect rect2 = this.previewRegionOfInterest;
            C24750yX.A0F(rect2);
            int i4 = rect2.top;
            Rect rect3 = this.previewRegionOfInterest;
            C24750yX.A0F(rect3);
            int i5 = rect3.right;
            Rect rect4 = this.previewRegionOfInterest;
            C24750yX.A0F(rect4);
            int i6 = i5 - rect4.left;
            Rect rect5 = this.previewRegionOfInterest;
            C24750yX.A0F(rect5);
            int i7 = rect5.bottom;
            Rect rect6 = this.previewRegionOfInterest;
            C24750yX.A0F(rect6);
            DocAuthResult docAuthResultProcessImageBuffer = processImageBuffer(bArr, i, i2, f, i3, i4, i6, i7 - rect6.top, this.bytesPerPixel);
            Rect rect7 = this.previewRegionOfInterest;
            C24750yX.A0F(rect7);
            int i8 = rect7.bottom;
            Rect rect8 = this.previewRegionOfInterest;
            C24750yX.A0F(rect8);
            int i9 = i8 - rect8.top;
            WeakReference weakReference = this.delegate;
            C24750yX.A0F(weakReference);
            DocAuthManagerDelegate docAuthManagerDelegate = (DocAuthManagerDelegate) weakReference.get();
            if (docAuthResultProcessImageBuffer != null && docAuthManagerDelegate != null) {
                docAuthManagerDelegate.onDocAuthResultAvailable(docAuthResultProcessImageBuffer, i9);
            }
            if (this.idCaptureConfig.A0O && docAuthResultProcessImageBuffer != null && (diagnosticInfo = docAuthResultProcessImageBuffer.diagnosticInfo) != null) {
                Rect rect9 = this.previewRegionOfInterest;
                C24750yX.A0F(rect9);
                int i10 = rect9.right;
                Rect rect10 = this.previewRegionOfInterest;
                C24750yX.A0F(rect10);
                diagnosticInfo.previewWidth = i10 - rect10.left;
                diagnosticInfo.previewHeight = i9;
                if (docAuthManagerDelegate != null) {
                    docAuthManagerDelegate.onDiagnosticInfoAvailable(diagnosticInfo);
                }
            }
        }
    }

    public void onPreviewSizeChanged(int i, int i2, int i3, int i4) {
        this.previewWidth = i;
        this.previewHeight = i2;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        AbstractC54009Qli.A02(rectA0Y, i3, i4, i, i2);
        this.previewRegionOfInterest = rectA0Y;
        this.alignmentScaleX = 1.0f - (((16.0f * AbstractC36438HSt.A05(this.context)) * 2.0f) / i3);
    }

    public final void setDelegate(DocAuthManagerDelegate docAuthManagerDelegate) {
        C24750yX.A0G(docAuthManagerDelegate, 0);
        this.delegate = AbstractC93734aB.A1C(docAuthManagerDelegate);
    }

    public final void setImageProcessingRunning(boolean z) {
        this.isImageProcessingRunning = z;
    }
}
