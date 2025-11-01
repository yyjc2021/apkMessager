package p000X;

import android.hardware.Camera;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.QnH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54057QnH {
    public static final ExecutorService A08 = Executors.newSingleThreadExecutor();
    public Camera.Parameters A00;
    public String A01;
    public Map A02;
    public boolean A03;
    public String A04;
    public String A05;
    public volatile Camera A06;
    public volatile boolean A07;

    private String A00(Camera.Parameters parameters) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("preview-format");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getPreviewFormat());
        sbA0k.append(";");
        sbA0k.append("preview-size");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getPreviewSize().width);
        sbA0k.append("x");
        sbA0k.append(parameters.getPreviewSize().height);
        sbA0k.append(";");
        sbA0k.append("picture-size");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getPictureSize().width);
        sbA0k.append("x");
        sbA0k.append(parameters.getPictureSize().height);
        sbA0k.append(";");
        sbA0k.append("flash-mode");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getFlashMode());
        sbA0k.append(";");
        sbA0k.append("zoom");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getZoom());
        sbA0k.append(";");
        sbA0k.append("exposure-compensation");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getExposureCompensation());
        sbA0k.append(";");
        sbA0k.append("focus-area");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        try {
            sbA0k.append(parameters.getMaxNumFocusAreas() > 0 ? A02(parameters.getFocusAreas()) : "not supported");
        } catch (NumberFormatException e) {
            AbstractC36438HSt.A1W("getFocusAreas failed with NumberFormatException", sbA0k, e);
        }
        sbA0k.append(";");
        sbA0k.append("metering-areas");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        try {
            sbA0k.append(parameters.getMaxNumMeteringAreas() > 0 ? A02(parameters.getMeteringAreas()) : "not supported");
        } catch (NumberFormatException e2) {
            AbstractC36438HSt.A1W("getMeteringAreas failed with NumberFormatException", sbA0k, e2);
        }
        sbA0k.append(";");
        sbA0k.append("focus-mode");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getFocusMode());
        sbA0k.append(";");
        sbA0k.append("auto-exposure-lock");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getAutoExposureLock());
        sbA0k.append(";");
        sbA0k.append("auto-whitebalance-lock");
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA0k.append(parameters.getAutoWhiteBalanceLock());
        return AnonymousClass001.A0e(";", sbA0k);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.QnH) */
    public static synchronized String A01(C54057QnH c54057QnH) {
        String str;
        synchronized (c54057QnH) {
            if (TextUtils.isEmpty(c54057QnH.A05)) {
                Camera.Parameters parameters = c54057QnH.A00;
                if (!TextUtils.isEmpty(parameters.get("iso-values"))) {
                    c54057QnH.A04("iso", "iso-values");
                    str = c54057QnH.A05;
                } else if (!TextUtils.isEmpty(parameters.get("iso-mode-values"))) {
                    c54057QnH.A04("iso", "iso-mode-values");
                    str = c54057QnH.A05;
                } else if (!TextUtils.isEmpty(parameters.get("iso-speed-values"))) {
                    c54057QnH.A04("iso-speed", "iso-speed-values");
                    str = c54057QnH.A05;
                } else if (TextUtils.isEmpty(parameters.get("nv-picture-iso-values"))) {
                    str = c54057QnH.A05;
                } else {
                    c54057QnH.A04("nv-picture-iso", "nv-picture-iso-values");
                    str = c54057QnH.A05;
                }
            } else {
                str = c54057QnH.A05;
            }
        }
        return str;
    }

    public static String A02(List list) {
        if (list == null || list.isEmpty()) {
            return LigerHttpResponseHandler.DEFAULT_REASON;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Area area = (Camera.Area) it.next();
            sbA0k.append(area.rect.toShortString());
            AnonymousClass001.A1G(sbA0k);
            sbA0k.append(area.weight);
        }
        return sbA0k.toString();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.QnH) */
    public static synchronized void A03(C54057QnH c54057QnH) {
        synchronized (c54057QnH) {
            if (!c54057QnH.A07) {
                A08.submit(new RMN(c54057QnH));
                c54057QnH.A07 = true;
            }
        }
    }

    private synchronized void A04(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.A01 = str;
            this.A05 = str2;
            this.A04 = this.A00.get(str);
        }
    }

    public static int[] A05(List list, int i) {
        if (i <= 0) {
            i = 30;
        }
        int i2 = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        int[] iArr = (int[]) list.get(list.size() - 1);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            int i3 = iArr2[1];
            boolean zA1U = C18O.A1U(i3, i2);
            int i4 = iArr2[0];
            int i5 = iArr[0];
            boolean zA1W = AbstractC22357AkI.A1W(i4, i5);
            boolean zA1P = AnonymousClass001.A1P(i4, i5);
            boolean z = i3 < iArr[1];
            if (zA1U && (zA1W || (zA1P && z))) {
                iArr = iArr2;
            }
        }
        return iArr;
    }

    public synchronized ArrayList A06() {
        ArrayList arrayListA0t;
        String strA01 = A01(this);
        if (TextUtils.isEmpty(strA01)) {
            return null;
        }
        String str = this.A00.get(strA01);
        if (this.A02 == null) {
            this.A02 = AnonymousClass001.A0w();
            if (str == null) {
                arrayListA0t = null;
            } else {
                TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
                simpleStringSplitter.setString(str);
                arrayListA0t = AnonymousClass001.A0t();
                Iterator<String> it = simpleStringSplitter.iterator();
                while (it.hasNext()) {
                    AbstractC93734aB.A1a(arrayListA0t, it);
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                try {
                    this.A02.put(ECG.A0n(strA0h.startsWith("ISO") ? strA0h.substring(3) : strA0h), strA0h);
                } catch (NumberFormatException unused) {
                }
            }
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(this.A02.keySet());
        Collections.sort(arrayListA0v);
        return arrayListA0v;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[Catch: all -> 0x0027, PHI: r1
      0x001f: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v2 java.lang.String), (r1v3 java.lang.String) binds: [B:4:0x000d, B:6:0x0015, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0017, B:10:0x0022, B:9:0x001f), top: B:16:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A07() {
        Camera.Parameters parameters = this.A00;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String str = "continuous-picture";
        if (!supportedFocusModes.contains("continuous-picture")) {
            str = "auto";
            if (!supportedFocusModes.contains("auto")) {
                str = "infinity";
                if (supportedFocusModes.contains("infinity")) {
                    parameters.setFocusMode(str);
                }
                A03(this);
            }
        }
    }

    public synchronized void A08() {
        if (!TextUtils.isEmpty(this.A04)) {
            try {
                this.A00.set(this.A01, this.A04);
                A03(this);
            } catch (Exception e) {
                Log.e(AbstractC165597oP.A00(297), "Unable to reset iso settings.", e);
            }
        }
    }

    public synchronized void A09(String str) {
        List<String> supportedFlashModes = this.A00.getSupportedFlashModes();
        if (supportedFlashModes != null && supportedFlashModes.contains(str)) {
            this.A00.setFlashMode(str);
            A03(this);
        }
    }

    public synchronized void A0A(String str) {
        List<String> supportedFocusModes = this.A00.getSupportedFocusModes();
        if (supportedFocusModes != null && supportedFocusModes.contains(str)) {
            this.A00.setFocusMode(str);
            A03(this);
        }
    }

    public synchronized void A0B(List list) {
        if (A0G()) {
            this.A00.setFocusAreas(list);
            A03(this);
        }
    }

    public synchronized void A0C(List list) {
        if (A0H()) {
            this.A00.setMeteringAreas(list);
            A03(this);
        }
    }

    public synchronized void A0D(boolean z) {
        if (this.A07 || z) {
            if (this.A06 != null) {
                try {
                    this.A06.setParameters(this.A00);
                } catch (RuntimeException e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    if (this.A06 != null) {
                        try {
                            Camera.Parameters parameters = this.A06.getParameters();
                            sbA0k.append("CURRENT: ");
                            sbA0k.append(A00(parameters));
                        } catch (RuntimeException unused) {
                            sbA0k.append("[getParameters() failed];");
                        }
                    } else {
                        sbA0k.append("Android Camera is null;");
                    }
                    sbA0k.append(" NEW: ");
                    throw C18N.A0r("CameraFeature.camera.setParameters", C18N.A0r(AnonymousClass001.A0e(A00(this.A00), sbA0k), e));
                }
            }
            this.A07 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A0E() {
        boolean z;
        List<String> supportedFocusModes = this.A00.getSupportedFocusModes();
        if (supportedFocusModes != null) {
            z = supportedFocusModes.contains("auto");
        }
        return z;
    }

    public synchronized boolean A0F() {
        try {
        } finally {
        }
        return C18O.A1T(this.A00.getMaxExposureCompensation() - this.A00.getMinExposureCompensation());
    }

    public synchronized boolean A0G() {
        return C18O.A1T(this.A00.getMaxNumFocusAreas());
    }

    public synchronized boolean A0H() {
        return C18O.A1T(this.A00.getMaxNumMeteringAreas());
    }
}
