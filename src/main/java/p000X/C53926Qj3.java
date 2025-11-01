package p000X;

import android.media.MediaFormat;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Qj3 */
/* loaded from: classes10.dex */
public final class C53926Qj3 {
    public int A00;
    public long A01;
    public long A02;
    public long A0B;
    public long A0E;
    public long A0F;
    public long A0G;
    public MediaFormat A0H;
    public RA2 A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public long A04 = -1;
    public long A07 = -1;
    public long A0D = -1;
    public long A0A = -1;
    public long A09 = -1;
    public long A08 = -1;
    public long A06 = -1;
    public long A0C = -1;
    public HashMap A0R = AnonymousClass001.A0w();
    public long A03 = -1;
    public long A05 = -1;
    public Map A0S = AnonymousClass001.A0w();

    public static final String A00(HashMap map) {
        StringBuilder sbA13 = ECI.A13(map);
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            Iterator itA102 = AnonymousClass001.A10((AbstractMap) entryA13.getValue());
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                int iA0G = AbstractC50864Ofz.A0G(entryA132);
                Object value = entryA132.getValue();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("TrackType: ");
                sbA0k.append(key);
                sbA0k.append(", Index: ");
                sbA0k.append(iA0G);
                sbA0k.append(", Status: ");
                sbA0k.append(value);
                sbA0k.append(' ');
                AnonymousClass001.A1H(sbA13, sbA0k);
            }
        }
        return C24750yX.A03(sbA13);
    }

    public static final boolean A01(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53926Qj3 c53926Qj3 = (C53926Qj3) obj;
                if (this.A0X != c53926Qj3.A0X || this.A0c != c53926Qj3.A0c || this.A0T != c53926Qj3.A0T || this.A0U != c53926Qj3.A0U || this.A0V != c53926Qj3.A0V || this.A0W != c53926Qj3.A0W || this.A0d != c53926Qj3.A0d || this.A0e != c53926Qj3.A0e || this.A04 != c53926Qj3.A04 || this.A07 != c53926Qj3.A07 || this.A0D != c53926Qj3.A0D || this.A0A != c53926Qj3.A0A || this.A09 != c53926Qj3.A09 || this.A08 != c53926Qj3.A08 || this.A0C != c53926Qj3.A0C || this.A0b != c53926Qj3.A0b || this.A03 != c53926Qj3.A03 || this.A00 != c53926Qj3.A00 || this.A0f != c53926Qj3.A0f || this.A0E != c53926Qj3.A0E || this.A0g != c53926Qj3.A0g || !A01(this.A0M, c53926Qj3.A0M) || !A01(this.A0L, c53926Qj3.A0L) || !A01(this.A0K, c53926Qj3.A0K) || !A01(this.A0J, c53926Qj3.A0J) || !A01(this.A0N, c53926Qj3.A0N) || !A01(this.A0O, c53926Qj3.A0O) || !A01(this.A0Q, c53926Qj3.A0Q) || !A01(this.A0P, c53926Qj3.A0P) || this.A05 != c53926Qj3.A05 || this.A0B != c53926Qj3.A0B || !A01(this.A0H, c53926Qj3.A0H) || this.A02 != c53926Qj3.A02 || this.A0G != c53926Qj3.A0G || this.A0F != c53926Qj3.A0F || this.A0Y != c53926Qj3.A0Y || this.A0Z != c53926Qj3.A0Z || this.A0a != c53926Qj3.A0a || this.A01 != c53926Qj3.A01 || !A01(A00(this.A0R), A00(c53926Qj3.A0R))) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = new Object[50];
        boolean zA1X = C18O.A1X(new Object[]{Boolean.valueOf(this.A0X), Boolean.valueOf(this.A0c), Boolean.valueOf(this.A0T), Boolean.valueOf(this.A0U), Boolean.valueOf(this.A0V), Boolean.valueOf(this.A0W), C18N.A0g(), Boolean.valueOf(this.A0d), Boolean.valueOf(this.A0e), -1L, -1L, -1L, -1L, -1L, -1L, Long.valueOf(this.A04), Long.valueOf(this.A07), Long.valueOf(this.A0D), Long.valueOf(this.A0A), Long.valueOf(this.A09), Long.valueOf(this.A08), Long.valueOf(this.A0C), Boolean.valueOf(this.A0b), Long.valueOf(this.A03), this.A0M, this.A0L, this.A0K}, objArr);
        String str = this.A0J;
        String str2 = this.A0N;
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolValueOf = Boolean.valueOf(this.A0f);
        Long lValueOf = Long.valueOf(this.A0E);
        String str3 = this.A0O;
        String str4 = this.A0Q;
        String str5 = this.A0P;
        Boolean boolValueOf2 = Boolean.valueOf(this.A0g);
        Long lValueOf2 = Long.valueOf(this.A05);
        Long lValueOf3 = Long.valueOf(this.A0B);
        Object obj = this.A0H;
        if (obj == null) {
            obj = "noOutputFormat";
        }
        Long lValueOf4 = Long.valueOf(this.A02);
        Long lValueOf5 = Long.valueOf(this.A0G);
        Long lValueOf6 = Long.valueOf(this.A0F);
        Boolean boolValueOf3 = Boolean.valueOf(this.A0Y);
        Boolean boolValueOf4 = Boolean.valueOf(this.A0Z);
        Boolean boolValueOf5 = Boolean.valueOf(this.A0a);
        Long lValueOf7 = Long.valueOf(this.A01);
        Integer numValueOf2 = Integer.valueOf(zA1X ? 1 : 0);
        System.arraycopy(new Object[]{str, str2, numValueOf, boolValueOf, lValueOf, str3, str4, str5, boolValueOf2, lValueOf2, lValueOf3, obj, lValueOf4, lValueOf5, lValueOf6, boolValueOf3, boolValueOf4, boolValueOf5, lValueOf7, numValueOf2, numValueOf2, AnonymousClass001.A0K(), this.A0R.toString()}, zA1X ? 1 : 0, objArr, 27, 23);
        return Arrays.hashCode(objArr);
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("isAudioTrackPresent", this.A0X);
            jSONObjectA15.put("isInitComplete", this.A0c);
            jSONObjectA15.put("codecMuxerAudioTrackIndexIsSet", this.A0T);
            jSONObjectA15.put("codecMuxerVideoTrackIndexIsSet", this.A0U);
            jSONObjectA15.put("gotAudioDataBuffer", this.A0V);
            jSONObjectA15.put("gotVideoDataBuffer", this.A0W);
            jSONObjectA15.put("isAudioVideoTrackReset", false);
            jSONObjectA15.put("startTimeUs", -1L);
            jSONObjectA15.put("endTimeUs", -1L);
            jSONObjectA15.put("adjustedEndTimeUs", -1L);
            jSONObjectA15.put("syncStartTimeUs", -1L);
            jSONObjectA15.put("firstVideoSampleTimeUs", -1L);
            jSONObjectA15.put("lastVideoSampleTimeUs", -1L);
            jSONObjectA15.put("firstAudioSampleTimeUs", this.A04);
            jSONObjectA15.put("lastAudioSampleTimeUs", this.A07);
            jSONObjectA15.put("numVideoSamplesMuxed", this.A0D);
            jSONObjectA15.put("numAudioSamplesMuxed", this.A0A);
            jSONObjectA15.put("numAudioSamplesErrored", this.A09);
            jSONObjectA15.put("lastVideoSampleMuxedUs", this.A08);
            jSONObjectA15.put("lastAudioSampleMuxedUs", this.A06);
            jSONObjectA15.put("numVideoSamplesErrored", this.A0C);
            jSONObjectA15.put("isEncoderCompleted", this.A0b);
            jSONObjectA15.put("bytesInTranscodeFile", this.A03);
            jSONObjectA15.putOpt("muxerName", this.A0M);
            jSONObjectA15.putOpt("encoderName", this.A0L);
            jSONObjectA15.putOpt("decoderName", this.A0K);
            jSONObjectA15.putOpt("profileName", this.A0N);
            jSONObjectA15.put("targetBitRate", this.A00);
            jSONObjectA15.put("isNonIncrementalTimestamp", this.A0f);
            jSONObjectA15.put("timestampDifference", this.A0E);
            jSONObjectA15.putOpt("videoTranscodeInnerException", this.A0O);
            jSONObjectA15.putOpt("videoTranscodeInnerExceptionCause", this.A0Q);
            jSONObjectA15.putOpt("videoTranscodeInnerExceptionCallStack", this.A0P);
            jSONObjectA15.put("isPassThroughTranscoderUsed", this.A0g);
            jSONObjectA15.put("isMediaCompositionInput", this.A0d);
            jSONObjectA15.put("framePtsUs", this.A05);
            jSONObjectA15.put("numOfRetriesToSucceedEncoder", this.A0B);
            jSONObjectA15.put("audioTranscodeDurationNs", this.A02);
            jSONObjectA15.put("videoTranscodeDurationNs", this.A0G);
            jSONObjectA15.put("totalTranscodeDurationNs", this.A0F);
            jSONObjectA15.put("isAudioTranscoding", this.A0Y);
            jSONObjectA15.put("isAudioVideoParallelTranscoding", this.A0Z);
            jSONObjectA15.put("isAudioVideoParallelTranscodingFallback", this.A0a);
            jSONObjectA15.put("audioFormatWaitTimeMs", this.A01);
            jSONObjectA15.put("currentRetryCount", 0);
            jSONObjectA15.put("transcoderMaxRetryCount", 0);
            jSONObjectA15.put("shouldThrowError", true);
            jSONObjectA15.put("trackResizeStatus", A00(this.A0R));
        } catch (JSONException e) {
            AbstractC19000nL.A04("MediaResizeStatus", "Failed to convert MediaResizeStatus to JSON", e);
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
