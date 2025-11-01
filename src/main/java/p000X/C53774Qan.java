package p000X;

import android.media.MediaFormat;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Qan */
/* loaded from: classes10.dex */
public final class C53774Qan {
    public C53734QZx A00;
    public String A01;
    public boolean A02;
    public final double A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final long A0E;
    public final long A0F;
    public final long A0G;
    public final long A0H;
    public final long A0I;
    public final long A0J;
    public final C53926Qj3 A0K;
    public final PfR A0L;
    public final File A0M;
    public final Map A0N;
    public final boolean A0O;

    public C53774Qan(JSONObject jSONObject) throws JSONException {
        HashMap mapA0w;
        this.A0M = AnonymousClass001.A0G(jSONObject.getString("outputFilePath"));
        this.A0F = AbstractC50866Og1.A0J("originalFileSize", jSONObject);
        this.A0G = AbstractC50866Og1.A0J("outputFileSize", jSONObject);
        this.A07 = AbstractC50866Og1.A0B("sourceWidth", jSONObject);
        this.A06 = AbstractC50866Og1.A0B("sourceHeight", jSONObject);
        this.A0H = AbstractC50866Og1.A0J("sourceBitRate", jSONObject);
        this.A05 = AbstractC50866Og1.A0B("sourceFrameRate", jSONObject);
        this.A0D = AbstractC50866Og1.A0B("targetWidth", jSONObject);
        this.A0B = AbstractC50866Og1.A0B("targetHeight", jSONObject);
        this.A0I = AbstractC50866Og1.A0J("targetBitRate", jSONObject);
        this.A0A = AbstractC50866Og1.A0B("targetFrameRate", jSONObject);
        this.A0C = AbstractC50866Og1.A0B("targetRotationDegreesClockwise", jSONObject);
        this.A0J = AbstractC50866Og1.A0J("videoTime", jSONObject);
        this.A03 = Double.parseDouble(AbstractC44810L6p.A0r("frameDropPercent", jSONObject));
        this.A0O = Boolean.parseBoolean(jSONObject.getString("mIsLastSegment"));
        this.A0L = Q8K.A00(AbstractC50866Og1.A0B("mTrackType", jSONObject));
        this.A0K = new C53926Qj3();
        if (jSONObject.has("mediaDemuxerStats")) {
            JSONObject jSONObjectA18 = C18N.A18(AbstractC44810L6p.A0r("mediaDemuxerStats", jSONObject));
            mapA0w = AnonymousClass001.A0w();
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                JSONObject jSONObject2 = jSONObjectA18.getJSONObject(strA0h);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(itKeys2);
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(strA0h2);
                    AbstractC22357AkI.A1P(jSONObject3);
                    QR4 qr4 = new QR4();
                    qr4.A03 = -1L;
                    qr4.A00 = -1L;
                    qr4.A02 = -1L;
                    qr4.A01 = -1L;
                    qr4.A05 = "";
                    qr4.A04 = "";
                    qr4.A03 = AbstractC50866Og1.A0J("start_read_time_us", jSONObject3);
                    qr4.A00 = AbstractC50866Og1.A0J("end_read_time_us", jSONObject3);
                    qr4.A02 = AbstractC50866Og1.A0J("frame_before_start_read_time_us", jSONObject3);
                    qr4.A01 = AbstractC50866Og1.A0J("frame_after_end_read_time_us", jSONObject3);
                    qr4.A05 = jSONObject3.getString("track_info_map");
                    qr4.A04 = jSONObject3.getString("exceptions");
                    C24750yX.A0F(strA0h2);
                    mapA0w2.put(ECG.A0n(strA0h2), qr4);
                }
                C24750yX.A0F(strA0h);
                mapA0w.put(ECG.A0n(strA0h), mapA0w2);
            }
        } else {
            mapA0w = null;
        }
        this.A0N = mapA0w;
        this.A04 = AbstractC50866Og1.A0B("outputIndex", jSONObject);
        this.A0E = AbstractC50866Og1.A0J("framePts", jSONObject);
        this.A08 = AbstractC50866Og1.A0B("targetColorSpace", jSONObject);
        this.A09 = AbstractC50866Og1.A0B("targetColorTransfer", jSONObject);
        this.A01 = jSONObject.has("targetCodec") ? jSONObject.getString("targetCodec") : "";
        this.A02 = Boolean.parseBoolean(jSONObject.getString("useHLGHdrTranscode"));
    }

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("outputFilePath", this.A0M.getPath());
        jSONObjectA15.put("originalFileSize", this.A0F);
        jSONObjectA15.put("outputFileSize", this.A0G);
        jSONObjectA15.put("sourceWidth", this.A07);
        jSONObjectA15.put("sourceHeight", this.A06);
        jSONObjectA15.put("sourceBitRate", this.A0H);
        jSONObjectA15.put("sourceFrameRate", this.A05);
        jSONObjectA15.put("targetWidth", this.A0D);
        jSONObjectA15.put("targetHeight", this.A0B);
        jSONObjectA15.put("targetBitRate", this.A0I);
        jSONObjectA15.put("targetFrameRate", this.A0A);
        jSONObjectA15.put("targetRotationDegreesClockwise", this.A0C);
        jSONObjectA15.put("videoTime", this.A0J);
        jSONObjectA15.put("frameDropPercent", this.A03);
        jSONObjectA15.put("mIsLastSegment", this.A0O);
        jSONObjectA15.put("mTrackType", this.A0L.value);
        Map map = this.A0N;
        if (map != null) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                int iA0G = AbstractC50864Ofz.A0G(entryA13);
                Map map2 = (Map) entryA13.getValue();
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                Iterator itA122 = AnonymousClass001.A12(map2);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    int iA0G2 = AbstractC50864Ofz.A0G(entryA132);
                    QR4 qr4 = (QR4) entryA132.getValue();
                    String strValueOf = String.valueOf(iA0G2);
                    JSONObject jSONObjectA154 = AnonymousClass001.A15();
                    jSONObjectA154.put("start_read_time_us", qr4.A03);
                    jSONObjectA154.put("end_read_time_us", qr4.A00);
                    jSONObjectA154.put("frame_before_start_read_time_us", qr4.A02);
                    jSONObjectA154.put("frame_after_end_read_time_us", qr4.A01);
                    jSONObjectA154.put("track_info_map", qr4.A05);
                    jSONObjectA154.put("exceptions", qr4.A04);
                    jSONObjectA153.put(strValueOf, jSONObjectA154);
                }
                jSONObjectA152.put(String.valueOf(iA0G), jSONObjectA153);
            }
            jSONObjectA15.put("mediaDemuxerStats", jSONObjectA152);
        }
        jSONObjectA15.put("outputIndex", this.A04);
        jSONObjectA15.put("framePts", this.A0E);
        jSONObjectA15.put("targetColorSpace", this.A08);
        jSONObjectA15.put("targetColorTransfer", this.A09);
        jSONObjectA15.put("targetCodec", this.A01);
        jSONObjectA15.put("useHLGHdrTranscode", this.A02);
        jSONObjectA15.put("mediaResizeStatus", this.A0K.toString());
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53774Qan c53774Qan = (C53774Qan) obj;
                if (this.A0F == c53774Qan.A0F && this.A0G == c53774Qan.A0G && this.A07 == c53774Qan.A07 && this.A06 == c53774Qan.A06 && this.A0H == c53774Qan.A0H && this.A05 == c53774Qan.A05 && this.A0D == c53774Qan.A0D && this.A0B == c53774Qan.A0B && this.A0I == c53774Qan.A0I && this.A0A == c53774Qan.A0A && this.A0C == c53774Qan.A0C && this.A0J == c53774Qan.A0J && Double.compare(c53774Qan.A03, this.A03) == 0 && this.A0O == c53774Qan.A0O && this.A0L.value == c53774Qan.A0L.value && this.A0M.equals(c53774Qan.A0M) && this.A0K.equals(c53774Qan.A0K)) {
                    Map map = this.A0N;
                    Map map2 = c53774Qan.A0N;
                    if (map != null ? !(map2 == null || !map.equals(map2)) : map2 == null) {
                        if (this.A0E == c53774Qan.A0E) {
                            String str = this.A01;
                            String str2 = c53774Qan.A01;
                            if (str != null ? !(str2 == null || !str.equals(str2)) : str2 == null) {
                                if (this.A02 != c53774Qan.A02 || this.A09 != c53774Qan.A09 || this.A08 != c53774Qan.A08) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0M, Long.valueOf(this.A0F), Long.valueOf(this.A0G), Integer.valueOf(this.A07), Integer.valueOf(this.A06), Long.valueOf(this.A0H), Integer.valueOf(this.A05), Integer.valueOf(this.A0D), Integer.valueOf(this.A0B), Long.valueOf(this.A0I), Integer.valueOf(this.A0A), Integer.valueOf(this.A0C), Long.valueOf(this.A0J), Double.valueOf(this.A03), Boolean.valueOf(this.A0O), Integer.valueOf(this.A0L.value), this.A0K, this.A0N, Long.valueOf(this.A0E), this.A01, Boolean.valueOf(this.A02), Integer.valueOf(this.A08), Integer.valueOf(this.A09)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoResizeResult{outputFile=");
        sbA0k.append(this.A0M);
        sbA0k.append(", originalFileSize=");
        sbA0k.append(this.A0F);
        sbA0k.append(", outputFileSize=");
        sbA0k.append(this.A0G);
        sbA0k.append(", sourceWidth=");
        sbA0k.append(this.A07);
        sbA0k.append(", sourceHeight=");
        sbA0k.append(this.A06);
        sbA0k.append(", sourceBitRate=");
        sbA0k.append(this.A0H);
        sbA0k.append(", sourceFrameRate=");
        sbA0k.append(this.A05);
        sbA0k.append(", targetWidth=");
        sbA0k.append(this.A0D);
        sbA0k.append(", targetHeight=");
        sbA0k.append(this.A0B);
        sbA0k.append(", targetRotationDegreesClockwise=");
        sbA0k.append(this.A0C);
        sbA0k.append(", targetBitRate=");
        sbA0k.append(this.A0I);
        sbA0k.append(", targetFrameRate=");
        sbA0k.append(this.A0A);
        sbA0k.append(", videoTime=");
        sbA0k.append(this.A0J);
        sbA0k.append(", frameDropPercent=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaResizeStatus=");
        sbA0k.append(this.A0K);
        sbA0k.append(", mIsLastSegment=");
        sbA0k.append(this.A0O);
        sbA0k.append(", mTrackType=");
        sbA0k.append(this.A0L);
        sbA0k.append(", trackIndexToSegmentDemuxerStatsMap=");
        sbA0k.append(this.A0N);
        sbA0k.append(", mOutputIndex=");
        sbA0k.append(this.A04);
        sbA0k.append(", framePts=");
        sbA0k.append(this.A0E);
        sbA0k.append(", targetCodec=");
        sbA0k.append(this.A01);
        sbA0k.append(", useHLGHdrTranscode=");
        sbA0k.append(this.A02);
        sbA0k.append(", targetColorTransfer=");
        sbA0k.append(this.A09);
        sbA0k.append(", targetColorSpace=");
        sbA0k.append(this.A08);
        return AnonymousClass001.A0f(sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53774Qan(MediaFormat mediaFormat, C53926Qj3 c53926Qj3, C53734QZx c53734QZx, PfR pfR, File file, Map map, double d, int i, int i2, int i3, long j, long j2, long j3, long j4, long j5, boolean z) {
        int integer;
        this.A0M = file;
        this.A0F = j;
        this.A0G = j2;
        this.A07 = i;
        this.A06 = i2;
        this.A0H = j3;
        this.A05 = i3;
        this.A0J = j4;
        this.A03 = d;
        this.A0O = z;
        this.A0L = pfR;
        this.A04 = 0;
        this.A0E = j5;
        if (c53926Qj3.A0g) {
            this.A0D = i;
            this.A0B = i2;
            this.A0I = j3;
            this.A0A = i3;
        } else if (c53734QZx == null) {
            this.A0D = -1;
            this.A0B = -1;
            this.A0I = -1L;
            this.A0A = -1;
        } else {
            this.A0D = c53734QZx.A0C;
            this.A0B = c53734QZx.A0A;
            this.A0I = c53734QZx.A00();
            this.A0A = c53734QZx.A02;
            this.A0C = c53734QZx.A0B;
            C52872Pus c52872Pus = c53734QZx.A0G;
            if (c52872Pus != null) {
                this.A01 = c52872Pus.A02.name();
                this.A02 = c52872Pus.A04;
            }
            this.A0K = c53926Qj3;
            this.A0N = map;
            int integer2 = 0;
            if (mediaFormat == null && mediaFormat.containsKey("color-standard")) {
                try {
                    integer = mediaFormat.getInteger("color-standard");
                } catch (Exception unused) {
                    integer = 0;
                }
                this.A08 = integer;
                try {
                    integer2 = mediaFormat.getInteger("color-transfer");
                } catch (Exception unused2) {
                }
                this.A09 = integer2;
            } else {
                this.A08 = 0;
                this.A09 = 0;
            }
            this.A00 = c53734QZx;
        }
        this.A0C = -1;
        this.A0K = c53926Qj3;
        this.A0N = map;
        int integer22 = 0;
        if (mediaFormat == null) {
            this.A08 = 0;
            this.A09 = 0;
        }
        this.A00 = c53734QZx;
    }
}
