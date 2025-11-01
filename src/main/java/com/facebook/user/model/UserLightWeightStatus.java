package com.facebook.user.model;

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
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class UserLightWeightStatus implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(73);
    public Long A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0039, B:16:0x0041, B:17:0x004b, B:19:0x0053, B:20:0x005d, B:22:0x0065, B:8:0x001e), top: B:28:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            Long lA0Z = C18O.A0Z();
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2070199160:
                                if (!strA0q.equals("status_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "statusId");
                                    break;
                                }
                            case -1871088199:
                                if (strA0q.equals("status_emoji")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "statusEmoji");
                                    break;
                                }
                                break;
                            case -1672436012:
                                if (strA0q.equals("status_expired_time")) {
                                    lA0Z = ECK.A19(abstractC78133k5, c4mv);
                                    C2N6.A07(lA0Z, "statusExpiredTime");
                                    break;
                                }
                                break;
                            case -577939665:
                                if (strA0q.equals("status_description")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "statusDescription");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, UserLightWeightStatus.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            UserLightWeightStatus userLightWeightStatus = new UserLightWeightStatus();
            C2N6.A07(strA04, "statusDescription");
            userLightWeightStatus.A01 = strA04;
            C2N6.A07(strA042, "statusEmoji");
            userLightWeightStatus.A02 = strA042;
            C2N6.A07(lA0Z, "statusExpiredTime");
            userLightWeightStatus.A00 = lA0Z;
            C2N6.A07(strA043, "statusId");
            userLightWeightStatus.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return userLightWeightStatus;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            UserLightWeightStatus userLightWeightStatus = (UserLightWeightStatus) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "status_description", userLightWeightStatus.A01);
            AbstractC39481nm.A0E(c4mk, "status_emoji", userLightWeightStatus.A02);
            AbstractC39481nm.A0D(c4mk, userLightWeightStatus.A00, "status_expired_time");
            AbstractC39481nm.A0E(c4mk, "status_id", userLightWeightStatus.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserLightWeightStatus) {
                UserLightWeightStatus userLightWeightStatus = (UserLightWeightStatus) obj;
                if (!C24750yX.areEqual(this.A01, userLightWeightStatus.A01) || !C24750yX.areEqual(this.A02, userLightWeightStatus.A02) || !C24750yX.areEqual(this.A00, userLightWeightStatus.A00) || !C24750yX.areEqual(this.A03, userLightWeightStatus.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00.longValue());
        parcel.writeString(this.A03);
    }
}
