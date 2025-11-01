package com.facebook.inspiration.model;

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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEffectManifest implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(64);
    public InspirationEffectCapabilityConfig A00;
    public InspirationEffectCapabilityConfig A01;
    public InspirationEffectCapabilityConfig A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0045, B:20:0x004d, B:24:0x005e, B:12:0x0023, B:14:0x002b, B:15:0x0034, B:17:0x003c, B:21:0x0055), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig = null;
            InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig2 = null;
            InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig3 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1894048324) {
                            if (iHashCode != 21941644) {
                                if (iHashCode == 2089263039 && strA0q.equals("native_u_i_control_picker_capability")) {
                                    inspirationEffectCapabilityConfig2 = (InspirationEffectCapabilityConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectCapabilityConfig.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("native_u_i_control_slider_capability")) {
                                inspirationEffectCapabilityConfig3 = (InspirationEffectCapabilityConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectCapabilityConfig.class);
                            }
                        } else if (strA0q.equals("gallery_picker_capability")) {
                            inspirationEffectCapabilityConfig = (InspirationEffectCapabilityConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectCapabilityConfig.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEffectManifest.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEffectManifest(inspirationEffectCapabilityConfig, inspirationEffectCapabilityConfig2, inspirationEffectCapabilityConfig3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEffectManifest inspirationEffectManifest = (InspirationEffectManifest) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectManifest.A00, "gallery_picker_capability");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectManifest.A01, "native_u_i_control_picker_capability");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectManifest.A02, "native_u_i_control_slider_capability");
            c4mk.A0j();
        }
    }

    public InspirationEffectManifest(InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig, InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig2, InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig3) {
        this.A00 = inspirationEffectCapabilityConfig;
        this.A01 = inspirationEffectCapabilityConfig2;
        this.A02 = inspirationEffectCapabilityConfig3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEffectManifest) {
                InspirationEffectManifest inspirationEffectManifest = (InspirationEffectManifest) obj;
                if (!C24750yX.areEqual(this.A00, inspirationEffectManifest.A00) || !C24750yX.areEqual(this.A01, inspirationEffectManifest.A01) || !C24750yX.areEqual(this.A02, inspirationEffectManifest.A02)) {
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
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig = this.A02;
        if (inspirationEffectCapabilityConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(inspirationEffectCapabilityConfig, i);
        }
    }
}
