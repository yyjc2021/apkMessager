package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class DefaultPrivacySurveyData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(18);
    public boolean A00;
    public boolean A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002b, B:15:0x0034, B:19:0x0041, B:10:0x001d, B:12:0x0026, B:16:0x0038), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1402223410) {
                            if (iHashCode == 497150799 && strA0q.equals("user_saw_default_privacy_i_p_s")) {
                                zA1S = abstractC78133k5.A1S();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("user_updated_privacy_in_default_privacy_i_p_s")) {
                            zA1S2 = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, DefaultPrivacySurveyData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            DefaultPrivacySurveyData defaultPrivacySurveyData = new DefaultPrivacySurveyData();
            defaultPrivacySurveyData.A00 = zA1S;
            defaultPrivacySurveyData.A01 = zA1S2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return defaultPrivacySurveyData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            DefaultPrivacySurveyData defaultPrivacySurveyData = (DefaultPrivacySurveyData) obj;
            c4mk.A0m();
            boolean z = defaultPrivacySurveyData.A00;
            c4mk.A16("user_saw_default_privacy_i_p_s");
            c4mk.A1D(z);
            AbstractC50866Og1.A1I(c4mk, "user_updated_privacy_in_default_privacy_i_p_s", defaultPrivacySurveyData.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DefaultPrivacySurveyData) {
                DefaultPrivacySurveyData defaultPrivacySurveyData = (DefaultPrivacySurveyData) obj;
                if (this.A00 != defaultPrivacySurveyData.A00 || this.A01 != defaultPrivacySurveyData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A05(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
