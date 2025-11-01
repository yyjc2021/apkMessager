package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class AvatarFeatureData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(18);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: Exception -> 0x0084, TRY_LEAVE, TryCatch #0 {Exception -> 0x0084, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0048, B:20:0x0050, B:24:0x0062, B:12:0x0024, B:14:0x002c, B:15:0x0036, B:17:0x003e, B:21:0x0059), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1290881931) {
                            if (iA03 != -391658615) {
                                if (iA03 == -41641742 && strA1q.equals("preview_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "previewId");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("pose_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "poseId");
                            }
                        } else if (strA1q.equals("preview_uri")) {
                            strA043 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA043, "previewUri");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AvatarFeatureData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AvatarFeatureData avatarFeatureData = new AvatarFeatureData();
            C2N6.A07(strA04, "poseId");
            avatarFeatureData.A00 = strA04;
            C2N6.A07(strA042, "previewId");
            avatarFeatureData.A01 = strA042;
            C2N6.A07(strA043, "previewUri");
            avatarFeatureData.A02 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return avatarFeatureData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AvatarFeatureData avatarFeatureData = (AvatarFeatureData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "pose_id", avatarFeatureData.A00);
            AbstractC39481nm.A0E(c4mk, "preview_id", avatarFeatureData.A01);
            AbstractC39481nm.A0E(c4mk, "preview_uri", avatarFeatureData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AvatarFeatureData) {
                AvatarFeatureData avatarFeatureData = (AvatarFeatureData) obj;
                if (!C24750yX.areEqual(this.A00, avatarFeatureData.A00) || !C24750yX.areEqual(this.A01, avatarFeatureData.A01) || !C24750yX.areEqual(this.A02, avatarFeatureData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
