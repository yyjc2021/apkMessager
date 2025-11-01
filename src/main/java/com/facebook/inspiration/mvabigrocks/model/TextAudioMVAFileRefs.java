package com.facebook.inspiration.mvabigrocks.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class TextAudioMVAFileRefs implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(98);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: Exception -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x0065, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x0030, B:15:0x0038, B:19:0x004a, B:10:0x001e, B:12:0x0026, B:16:0x0041), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1018062863) {
                            if (iHashCode == -556030644 && strA0q.equals("oil_token")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "oilToken");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("secure_file_uri")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "secureFileUri");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TextAudioMVAFileRefs.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            TextAudioMVAFileRefs textAudioMVAFileRefs = new TextAudioMVAFileRefs();
            C2N6.A07(strA04, "oilToken");
            textAudioMVAFileRefs.A00 = strA04;
            C2N6.A07(strA042, "secureFileUri");
            textAudioMVAFileRefs.A01 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return textAudioMVAFileRefs;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TextAudioMVAFileRefs textAudioMVAFileRefs = (TextAudioMVAFileRefs) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "oil_token", textAudioMVAFileRefs.A00);
            AbstractC39481nm.A0E(c4mk, "secure_file_uri", textAudioMVAFileRefs.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TextAudioMVAFileRefs) {
                TextAudioMVAFileRefs textAudioMVAFileRefs = (TextAudioMVAFileRefs) obj;
                if (!C24750yX.areEqual(this.A00, textAudioMVAFileRefs.A00) || !C24750yX.areEqual(this.A01, textAudioMVAFileRefs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
