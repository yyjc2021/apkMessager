package p000X;

import android.net.Uri;
import com.facebook.videocodec.effects.model.util.UriSerializeUtil$UriDeserializer;
import com.facebook.videocodec.effects.model.util.UriSerializeUtil$UriSerializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

/* renamed from: X.QiQ */
/* loaded from: classes10.dex */
public final class C53908QiQ {

    @JsonIgnore
    public InterfaceC55717RnI A00;

    @JsonProperty("overlayUri")
    @JsonDeserialize(using = UriSerializeUtil$UriDeserializer.class)
    @JsonSerialize(using = UriSerializeUtil$UriSerializer.class)
    public Uri overlayUri;

    @JsonProperty("positionData")
    public float[] positionData;
    public static final C4AP A02 = C54394R3u.A00;
    public static final float[] A01 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    public C53908QiQ(Uri uri, float[] fArr) {
        C24750yX.A0G(fArr, 3);
        this.overlayUri = uri;
        this.positionData = fArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24750yX.A0T(this, obj)) {
            C53908QiQ c53908QiQ = (C53908QiQ) obj;
            float[] fArr = c53908QiQ.positionData;
            int length = fArr.length;
            float[] fArr2 = this.positionData;
            int length2 = fArr2.length;
            if (length == length2) {
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        Uri uri = this.overlayUri;
                        Uri uri2 = c53908QiQ.overlayUri;
                        if (uri != null) {
                            return uri.equals(uri2);
                        }
                        if (uri2 == null) {
                            return true;
                        }
                    } else {
                        if (Float.compare(fArr[i], fArr2[i]) != 0) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.overlayUri);
        float[] fArr = this.positionData;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iA03 * 31;
            float f = fArr[i];
            iA03 = i2 + (f == 0.0f ? 0 : Float.floatToIntBits(f));
        }
        return iA03;
    }

    public C53908QiQ() {
        this(null, A01);
    }
}
