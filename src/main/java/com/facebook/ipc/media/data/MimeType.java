package com.facebook.ipc.media.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC47167MdX;
import p000X.AbstractC78133k5;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.C79393mV;
import p000X.EnumC39391nP;

@AutoGenJsonSerializer
@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = MimeTypeSerializer.class)
/* loaded from: classes9.dex */
public final class MimeType implements Parcelable {

    @JsonProperty(required = true, value = "raw")
    public final String rawType;
    public static final MimeType A05 = new MimeType("image/jpeg");
    public static final MimeType A06 = new MimeType("video/mp4");
    public static final MimeType A08 = new MimeType("image/png");
    public static final MimeType A03 = new MimeType("image/gif");
    public static final MimeType A0B = new MimeType("video/webm");
    public static final MimeType A0C = new MimeType("image/webp");
    public static final MimeType A01 = new MimeType("image/x-adobe-dng");
    public static final MimeType A0A = new MimeType("image/tiff");
    public static final MimeType A04 = new MimeType("model/gltf-binary");
    public static final MimeType A09 = new MimeType("text/plain");
    public static final MimeType A07 = new MimeType("audio/mpeg");
    public static final MimeType A02 = new MimeType();
    public static final MimeType A00 = new MimeType("custom");
    public static final Parcelable.Creator CREATOR = new C54143QqF(88);

    /* loaded from: classes10.dex */
    public final class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79393mV {
            C24750yX.A0G(abstractC78133k5, 0);
            String strA25 = null;
            while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
                if (abstractC78133k5.A19() == EnumC39391nP.A0C) {
                    strA25 = abstractC78133k5.A25();
                }
                abstractC78133k5.A2B();
            }
            if (strA25 != null) {
                return AbstractC47167MdX.A00(strA25);
            }
            throw new C79393mV(abstractC78133k5.A1h(), "MimeType: missing raw type string");
        }
    }

    public MimeType(String str) {
        this.rawType = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        boolean zAreEqual = true;
        if (this != obj) {
            zAreEqual = false;
            if (obj != null && C24750yX.A0T(this, obj) && (zAreEqual = C24750yX.areEqual(this.rawType, ((MimeType) obj).rawType))) {
                C18960nH.A0O("MimeType", "Duplicate instance that skipped mapping: %s", this.rawType);
            }
        }
        return zAreEqual;
    }

    public int hashCode() {
        return this.rawType.hashCode();
    }

    public String toString() {
        return this.rawType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.rawType);
    }

    public MimeType() {
        this.rawType = "";
    }
}
