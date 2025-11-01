package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerFanHubModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(48);
    public Long A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[Catch: Exception -> 0x005b, TRY_LEAVE, TryCatch #0 {Exception -> 0x005b, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x0030, B:15:0x0038, B:19:0x0045, B:10:0x001e, B:12:0x0026, B:16:0x003c), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Long lA19 = null;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1537666365) {
                            if (iHashCode == 709844324 && strA0q.equals("creator_profile_id")) {
                                lA19 = ECK.A19(abstractC78133k5, c4mv);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("fan_hub_creator_info_id")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA04, "fanHubCreatorInfoId");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerFanHubModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerFanHubModel composerFanHubModel = new ComposerFanHubModel();
            composerFanHubModel.A00 = lA19;
            C2N6.A07(strA04, "fanHubCreatorInfoId");
            composerFanHubModel.A01 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerFanHubModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerFanHubModel composerFanHubModel = (ComposerFanHubModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0D(c4mk, composerFanHubModel.A00, "creator_profile_id");
            AbstractC39481nm.A0E(c4mk, "fan_hub_creator_info_id", composerFanHubModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerFanHubModel) {
                ComposerFanHubModel composerFanHubModel = (ComposerFanHubModel) obj;
                if (!C24750yX.areEqual(this.A00, composerFanHubModel.A00) || !C24750yX.areEqual(this.A01, composerFanHubModel.A01)) {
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
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeString(this.A01);
    }
}
