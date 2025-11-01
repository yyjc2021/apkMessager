package p000X;

import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.media.upload.photo.model.CallerContextData;
import com.facebook.media.upload.photo.model.UploadFile;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.photos.base.analytics.upload.images.ImageData;
import com.facebook.photos.base.analytics.upload.images.ImageUploadRecord;
import com.meta.images.metadata.gen_ai.model.ImageUploadProvenanceMetadata;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.QoA */
/* loaded from: classes10.dex */
public final class C54081QoA {
    public static final String[] A04 = {"x-enc-origin-req-handler", "x-enc-edge-host", "x-enc-origin-req-rules", "x-enc-origin-pool-name", "x-enc-edge-req-handler", "x-enc-edge-filters", "x-enc-edge-resp-rules", "x-enc-edge-pool-name", "x-enc-origin-host", "x-enc-edge-req-rules", "x-enc-origin-filters", "x-enc-origin-resp-rules", "Proxy-Status"};
    public final C0Js A00;
    public final C273418w A03 = C273318u.A00(148500);
    public final C273418w A01 = C273318u.A00(148499);
    public final C273418w A02 = C273518x.A00(148098);

    public C54081QoA() {
        Object objA0S;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A00 = awakeTimeSinceBootClock;
        C1BN.A09();
        C51809P3r c51809P3r = (C51809P3r) C273418w.A0D(A02(this).A00);
        TreeMap treeMapAmS = C273418w.A0B(c51809P3r.A00).AmS(((AbstractC52380PmI) c51809P3r).A00);
        HashMap map = new HashMap(treeMapAmS.size());
        Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) C18N.A0o(itA10);
            C4JC c4jc = (C4JC) entry.getKey();
            Object value = entry.getValue();
            String strA01 = c4jc.A01();
            AbstractC44810L6p.A1J(value);
            try {
                objA0S = C37991kY.A00().A0S(AbstractC22356AkH.A0v(value), ImageUploadRecord.class);
            } catch (IOException unused) {
                objA0S = null;
            }
            map.put(strA01, objA0S);
        }
        if (!map.isEmpty()) {
            C51809P3r c51809P3r2 = (C51809P3r) C273418w.A0D(A02(this).A00);
            C48c c48cA0A = C273418w.A0A(c51809P3r2.A00);
            c48cA0A.Cph(((AbstractC52380PmI) c51809P3r2).A00);
            c48cA0A.commitImmediately();
            map.size();
        }
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            ImageUploadRecord imageUploadRecord = (ImageUploadRecord) itA11.next();
            C24750yX.A0F(imageUploadRecord);
            imageUploadRecord.uploadFailed = true;
            imageUploadRecord.uploadFailureReason = "persisted_incomplete_upload";
            ((QMd) C273418w.A0D(this.A01)).A00(imageUploadRecord, null);
        }
    }

    public static final ImageUploadRecord A00(CallerContextData callerContextData, UploadFile uploadFile, C54081QoA c54081QoA, PeE peE, String str, String str2, String str3, float f, int i, int i2, int i3, boolean z) {
        String str4 = uploadFile.A00;
        C24750yX.A0C(str4);
        String strA04 = A04(str4);
        A02(c54081QoA);
        Map map = C53885Qhz.A01;
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) map.get(strA04);
        if (imageUploadRecord == null) {
            C53885Qhz c53885QhzA02 = A02(c54081QoA);
            boolean z2 = uploadFile.A04;
            boolean z3 = uploadFile.A03;
            boolean z4 = uploadFile.A05;
            String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876593499996932L);
            C24750yX.A0G(strA04, 0);
            ImageUploadRecord imageUploadRecord2 = new ImageUploadRecord();
            imageUploadRecord2.sourceUri = strA04;
            imageUploadRecord2.originalInputFileExists = z2;
            imageUploadRecord2.originalInputFileCanBeRead = z3;
            imageUploadRecord2.usingPersistedInputFile = z4;
            imageUploadRecord2.uploadStage = peE;
            imageUploadRecord2.uploader = str;
            imageUploadRecord2.scaleCropFactor = f;
            imageUploadRecord2.clientMediaId = str2;
            imageUploadRecord2.waterfallId = str3;
            imageUploadRecord2.spherical = z;
            imageUploadRecord2.batchSize = i;
            imageUploadRecord2.batchIndex = i2;
            imageUploadRecord2.analyticsTag = callerContextData.A00;
            imageUploadRecord2.analyticsModuleTag = callerContextData.A03;
            imageUploadRecord2.featureTag = callerContextData.A02;
            imageUploadRecord2.experimentTag = strBGD;
            imageUploadRecord2.multiStepDisabledReason = null;
            imageUploadRecord2.persistedRetryCount = i3;
            map.put(strA04, imageUploadRecord2);
            C53885Qhz.A00(imageUploadRecord2, c53885QhzA02);
            A02(c54081QoA);
            imageUploadRecord = (ImageUploadRecord) map.get(strA04);
            if (imageUploadRecord != null) {
                imageUploadRecord.recordStart = c54081QoA.A00.now();
            }
        }
        return imageUploadRecord;
    }

    public static ImageUploadRecord A01(UploadFile uploadFile, C54081QoA c54081QoA) {
        String str = uploadFile.A00;
        C24750yX.A0C(str);
        String strA04 = A04(str);
        A02(c54081QoA);
        return (ImageUploadRecord) C53885Qhz.A01.get(strA04);
    }

    public static final C53885Qhz A02(C54081QoA c54081QoA) {
        return (C53885Qhz) C273418w.A0D(c54081QoA.A03);
    }

    public static Long A03(C54081QoA c54081QoA) {
        return Long.valueOf(c54081QoA.A00.now());
    }

    public static final String A04(String str) {
        String path;
        try {
            path = C0C4.A04(str).getPath();
        } catch (SecurityException unused) {
            path = C0C4.A04(AbstractC18140lj.A0Y(str, " ", "%20")).getPath();
        }
        return path == null ? str : path;
    }

    public static final String A05(Throwable th) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(th.getMessage());
        Throwable cause = th.getCause();
        if (cause != null) {
            AbstractC36438HSt.A1W(" caused by: ", sbA0k, cause);
        }
        return C24750yX.A03(sbA0k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final String A06(Map map) throws JSONException {
        String str = null;
        str = null;
        Locale string = 0;
        if (!map.isEmpty()) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                Iterator itA0v = C18O.A0v(map);
                while (itA0v.hasNext()) {
                    sbA0k.append(AnonymousClass001.A0h(itA0v));
                    sbA0k.append(" ");
                }
                jSONObjectA15.put("summary", sbA0k.toString());
                String[] strArr = A04;
                for (int i = 0; i < 13; i++) {
                    String str2 = strArr[i];
                    if (map.containsKey(str2)) {
                        jSONObjectA15.put(str2, map.get(str2));
                    }
                }
                if (jSONObjectA15.length() != 0) {
                    string = jSONObjectA15.toString();
                    return string;
                }
            } catch (JSONException e) {
                Object[] objArr = new Object[0];
                InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                str = string;
                if (interfaceC17310kC.BYv(6)) {
                    interfaceC17310kC.mo2e("ImageUploadTracker", String.format(string, "Failed to sanitize response headers", objArr), e);
                    str = string;
                }
            }
        }
        return str;
    }

    public static void A07(ImageUploadRecord imageUploadRecord, C54081QoA c54081QoA) {
        A02(c54081QoA).A01(imageUploadRecord);
    }

    private final void A08(String str, Long l) {
        C53885Qhz c53885QhzA02 = A02(this);
        String strA04 = A04(str);
        C24750yX.A0G(strA04, 0);
        C51809P3r c51809P3r = (C51809P3r) C273418w.A0D(c53885QhzA02.A00);
        C28051Cd c28051Cd = new C28051Cd(((AbstractC52380PmI) c51809P3r).A00, strA04);
        C48c c48cA0A = C273418w.A0A(c51809P3r.A00);
        c48cA0A.Co4(c28051Cd);
        c48cA0A.commitImmediately();
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) C53885Qhz.A01.remove(strA04);
        if (imageUploadRecord == null) {
            AbstractC17300kB.A0A("ImageUploadTracker", "No record for upload: %s", str);
        } else {
            imageUploadRecord.recordEnd = A03(this);
            ((QMd) C273418w.A0D(this.A01)).A00(imageUploadRecord, l);
        }
    }

    public final synchronized void A09(FbUserSession fbUserSession, CallerContextData callerContextData, UploadFile uploadFile, PeE peE, ImageUploadProvenanceMetadata imageUploadProvenanceMetadata, String str, String str2, String str3, float f, int i, int i2, int i3, boolean z) {
        AbstractC93764aE.A13(fbUserSession, uploadFile, peE);
        C24750yX.A0G(callerContextData, 3);
        ImageUploadRecord imageUploadRecordA00 = A00(callerContextData, uploadFile, this, peE, str, str2, str3, f, i, i2, i3, z);
        if (imageUploadRecordA00 != null) {
            imageUploadRecordA00.uploadStart = A03(this);
            imageUploadRecordA00.provenanceInfo = imageUploadProvenanceMetadata;
            A07(imageUploadRecordA00, this);
        }
    }

    public final synchronized void A0A(FbUserSession fbUserSession, UploadFile uploadFile, ImageData imageData, ImageData imageData2, String str) {
        boolean zA0V = C24750yX.A0V(fbUserSession, uploadFile);
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            C273418w.A0G(this.A02);
            PeE peE = imageUploadRecordA01.uploadStage;
            C24750yX.A0F(peE);
            boolean z = imageUploadRecordA01.spherical;
            int i = imageData.width;
            int i2 = imageData.height;
            int i3 = imageData2.width;
            int i4 = imageData2.height;
            C24750yX.A0G(peE, zA0V ? 1 : 0);
            boolean z2 = true;
            if (peE != PeE.A02 && peE != PeE.A04 && !z) {
                int iMax = Math.max(i, i2);
                int iMax2 = Math.max(i3, i4);
                int iA08 = C18N.A08(C1CO.A08(), 36595118522698374L);
                if (iMax2 < iMax && iMax2 < iA08) {
                    z2 = false;
                }
            }
            imageUploadRecordA01.finalResolution = z2;
            imageUploadRecordA01.source = imageData;
            imageUploadRecordA01.upload = imageData2;
            imageUploadRecordA01.transcodeEnd = A03(this);
            imageUploadRecordA01.msSsimFailureReason = str;
            A07(imageUploadRecordA01, this);
        }
    }

    public final synchronized void A0B(UploadFile uploadFile, int i) {
        BufferedReader bufferedReader;
        char[] cArr;
        int i2;
        int i3;
        long j;
        C066307b c066307bA09;
        int i4;
        int iMin;
        int i5;
        C24750yX.A0G(uploadFile, 0);
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            imageUploadRecordA01.transcodeStart = A03(this);
            imageUploadRecordA01.transcodeQuality = i;
            imageUploadRecordA01.transcodeSamplingPattern = null;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            String str = uploadFile.A02;
            BitmapFactory.decodeFile(str, options);
            ColorSpace colorSpace = options.outColorSpace;
            if (colorSpace != null) {
                imageUploadRecordA01.uploadColorProfile = colorSpace.getName();
            }
            if (Build.VERSION.SDK_INT >= 34) {
                C24750yX.A0C(str);
                boolean z = false;
                File fileA0G = AnonymousClass001.A0G(str);
                if (fileA0G.exists() && fileA0G.isFile()) {
                    try {
                        Reader inputStreamReader = new InputStreamReader(new FileInputStream(fileA0G), AnonymousClass062.A05);
                        bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                        int length = "http://ns.adobe.com/hdr-gain-map/1.0/".length();
                        int i6 = 65536 <= length ? 65536 + length : 65536;
                        cArr = new char[i6];
                        i2 = length - 1;
                        i3 = i6 - i2;
                        j = -i2;
                        c066307bA09 = AbstractC066207a.A09(1, length);
                        i4 = i3;
                    } catch (IOException unused) {
                    }
                    while (i4 == i3 && j < 262144) {
                        try {
                            i4 = bufferedReader.read(cArr, i2, i3);
                            iMin = Math.min(i3, i4);
                        } catch (IOException unused2) {
                        }
                        for (i5 = 0; i5 < iMin; i5++) {
                            if ("http://ns.adobe.com/hdr-gain-map/1.0/".charAt(0) == cArr[i5]) {
                                int i7 = c066307bA09.A00;
                                int i8 = c066307bA09.A01;
                                if (i7 <= i8) {
                                    while ("http://ns.adobe.com/hdr-gain-map/1.0/".charAt(i7) == cArr[i5 + i7]) {
                                        if (i7 != i8) {
                                            i7++;
                                        }
                                    }
                                }
                                z = true;
                                if (j + i5 < 0) {
                                    z = false;
                                }
                            }
                        }
                        if (i4 == i3) {
                            System.arraycopy(cArr, i3, cArr, 0, i2);
                            j += i3;
                        }
                    }
                    bufferedReader.close();
                    z = false;
                } else {
                    AbstractC17300kB.A05("UltraHdrUtils", AbstractC10760Rg.A0Z("Invalid image file: ", str));
                }
                imageUploadRecordA01.hdrFormatSignal = z;
            }
            A07(imageUploadRecordA01, this);
        }
    }

    public final synchronized void A0C(UploadFile uploadFile, int i) {
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            imageUploadRecordA01.transferStart = A03(this);
            imageUploadRecordA01.confirmedUploadBytes = i;
            A07(imageUploadRecordA01, this);
        }
    }

    public final synchronized void A0D(UploadFile uploadFile, Long l) {
        C24750yX.A0G(uploadFile, 0);
        String str = uploadFile.A00;
        C24750yX.A0C(str);
        String strA04 = A04(str);
        A02(this);
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) C53885Qhz.A01.get(strA04);
        if (imageUploadRecord != null) {
            imageUploadRecord.uploadEnd = A03(this);
            A07(imageUploadRecord, this);
        }
        A08(strA04, l);
    }

    public final synchronized void A0E(UploadFile uploadFile, Throwable th) {
        C24750yX.A0G(uploadFile, 1);
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            imageUploadRecordA01.transcodeEnd = A03(this);
            imageUploadRecordA01.transcodeFailed = true;
            imageUploadRecordA01.transcodeFailureReason = th.toString();
            A07(imageUploadRecordA01, this);
        }
    }

    public final synchronized void A0F(UploadFile uploadFile, Throwable th) {
        C24750yX.A0G(uploadFile, 1);
        String str = uploadFile.A00;
        C24750yX.A0C(str);
        String strA04 = A04(str);
        A02(this);
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) C53885Qhz.A01.get(strA04);
        if (imageUploadRecord != null) {
            imageUploadRecord.uploadEnd = A03(this);
            imageUploadRecord.uploadCancelled = true;
            imageUploadRecord.uploadFailureReason = A05(th);
            A07(imageUploadRecord, this);
        }
        A08(strA04, null);
    }

    public final synchronized void A0G(UploadFile uploadFile, Throwable th) {
        C24750yX.A0G(uploadFile, 0);
        String str = uploadFile.A00;
        C24750yX.A0C(str);
        String strA04 = A04(str);
        A02(this);
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) C53885Qhz.A01.get(strA04);
        if (imageUploadRecord != null) {
            imageUploadRecord.uploadEnd = A03(this);
            imageUploadRecord.uploadFailed = true;
            imageUploadRecord.uploadFailureReason = A05(th);
            A07(imageUploadRecord, this);
        }
        A08(strA04, null);
    }

    public final synchronized void A0H(UploadFile uploadFile, Throwable th, Map map, int i) {
        C24750yX.A0G(uploadFile, 1);
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            imageUploadRecordA01.transferEnd = A03(this);
            imageUploadRecordA01.transferFailed = true;
            imageUploadRecordA01.transferFailureReason = A05(th);
            imageUploadRecordA01.transferStatusCode = i;
            imageUploadRecordA01.transferResponseHeaders = A06(map);
            A07(imageUploadRecordA01, this);
        }
    }

    public final synchronized void A0I(UploadFile uploadFile, Map map, int i) {
        C24750yX.A0G(uploadFile, 1);
        ImageUploadRecord imageUploadRecordA01 = A01(uploadFile, this);
        if (imageUploadRecordA01 != null) {
            imageUploadRecordA01.transferEnd = A03(this);
            imageUploadRecordA01.transferStatusCode = i;
            imageUploadRecordA01.transferResponseHeaders = A06(map);
            A07(imageUploadRecordA01, this);
        }
    }
}
