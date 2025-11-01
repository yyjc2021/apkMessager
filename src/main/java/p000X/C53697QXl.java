package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.videolite.transcoder.base.SphericalMetadata;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.QXl */
/* loaded from: classes10.dex */
public final class C53697QXl {
    public static final JSONObject A00(C53733QZw c53733QZw) {
        JSONObject jSONObjectA15;
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        SphericalMetadata sphericalMetadata = c53733QZw.A09;
        if (sphericalMetadata != null) {
            jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("projectionType", sphericalMetadata.A00);
            jSONObjectA15.put("stereoMode", sphericalMetadata.A01);
        } else {
            jSONObjectA15 = null;
        }
        jSONObjectA152.put("colorTransfer", c53733QZw.A02);
        jSONObjectA152.put("colorSpace", c53733QZw.A01);
        jSONObjectA152.put("durationMs", c53733QZw.A07);
        jSONObjectA152.put("widthPx", c53733QZw.A05);
        jSONObjectA152.put("heightPx", c53733QZw.A03);
        jSONObjectA152.put("rotationAngle", c53733QZw.A04);
        jSONObjectA152.put(TraceFieldType.Bitrate, c53733QZw.A06);
        jSONObjectA152.put("fileSizeBytes", c53733QZw.A08);
        jSONObjectA152.put("audioTrackBitRate", c53733QZw.A00);
        jSONObjectA152.put("sphericalMetadata", jSONObjectA15);
        jSONObjectA152.putOpt("comment", c53733QZw.A0C);
        jSONObjectA152.putOpt("copyright", c53733QZw.A0E);
        jSONObjectA152.putOpt("model", c53733QZw.A0J);
        jSONObjectA152.putOpt("date", c53733QZw.A0F);
        jSONObjectA152.putOpt("codecType", c53733QZw.A0B);
        jSONObjectA152.putOpt("audioCodecType", c53733QZw.A0A);
        jSONObjectA152.put("hasAudioTrack", c53733QZw.A0M);
        jSONObjectA152.putOpt("composer", c53733QZw.A0D);
        jSONObjectA152.putOpt("description", c53733QZw.A0G);
        jSONObjectA152.putOpt("mediaType", c53733QZw.A0I);
        jSONObjectA152.putOpt("location", c53733QZw.A0H);
        jSONObjectA152.putOpt("containerFeatures", c53733QZw.A0L);
        return jSONObjectA152;
    }

    public final C53733QZw A01(JSONObject jSONObject) throws JSONException {
        C24750yX.A0G(jSONObject, 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sphericalMetadata");
        HashMap mapA0w = null;
        SphericalMetadata sphericalMetadata = jSONObjectOptJSONObject != null ? new SphericalMetadata(jSONObjectOptJSONObject.optString("projectionType"), jSONObjectOptJSONObject.optString("stereoMode")) : null;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("typeToMediaMetadataMap");
        if (jSONObjectOptJSONObject2 != null) {
            mapA0w = AnonymousClass001.A0w();
            for (PfR pfR : PfR.A00) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(pfR.name());
                if (jSONObjectOptJSONObject3 != null) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itKeys);
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(strA0h);
                        if (jSONArrayOptJSONArray != null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                C24750yX.A0C(jSONObject2);
                                arrayListA0t.add(A01(jSONObject2));
                            }
                            C24750yX.A0F(strA0h);
                            mapA0w2.put(ECG.A0n(strA0h), arrayListA0t);
                        }
                    }
                    mapA0w.put(pfR, mapA0w2);
                }
            }
        }
        long j = jSONObject.getLong("durationMs");
        int i2 = jSONObject.getInt("widthPx");
        int i3 = jSONObject.getInt("heightPx");
        int i4 = jSONObject.getInt("rotationAngle");
        int i5 = jSONObject.getInt("colorTransfer");
        int i6 = jSONObject.getInt("colorSpace");
        long j2 = jSONObject.getLong(TraceFieldType.Bitrate);
        long j3 = jSONObject.getLong("fileSizeBytes");
        return new C53733QZw(sphericalMetadata, jSONObject.optString("copyright"), jSONObject.optString("model"), jSONObject.optString("comment"), jSONObject.optString("location"), jSONObject.optString("date"), jSONObject.optString("codecType"), jSONObject.optString("audioCodecType"), jSONObject.optString("composer"), jSONObject.optString("description"), AbstractC44810L6p.A0r("mediaType", jSONObject), mapA0w, C18170lm.A00, i2, i3, i4, i5, i6, jSONObject.getInt("audioTrackBitRate"), j, j2, j3, jSONObject.getBoolean("hasAudioTrack"));
    }
}
