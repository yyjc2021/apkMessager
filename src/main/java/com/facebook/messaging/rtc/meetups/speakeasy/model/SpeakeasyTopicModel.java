package com.facebook.messaging.rtc.meetups.speakeasy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECG;
import p000X.ECK;
import p000X.EGL;
import p000X.EnumC39391nP;
import p000X.GCj;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class SpeakeasyTopicModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(67);
    public int A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x0068, TryCatch #0 {Exception -> 0x0068, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002c, B:46:0x0033, B:48:0x003b, B:49:0x0043, B:51:0x004b, B:52:0x0052, B:54:0x005a, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GCj gCj = new GCj();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1384468802:
                                if (!strA1q.equals("is_default_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    gCj.A03 = abstractC78133k5.A1S();
                                    break;
                                }
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    gCj.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    gCj.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 96632902:
                                if (strA1q.equals("emoji")) {
                                    gCj.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SpeakeasyTopicModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new SpeakeasyTopicModel(gCj);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SpeakeasyTopicModel speakeasyTopicModel = (SpeakeasyTopicModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "emoji", speakeasyTopicModel.A01);
            boolean z = speakeasyTopicModel.A03;
            c4mk.A16("is_default_name");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "name", speakeasyTopicModel.A02);
            ECK.A1W(c4mk, "type", speakeasyTopicModel.A00);
        }
    }

    public SpeakeasyTopicModel(GCj gCj) {
        String str = gCj.A01;
        C2N6.A07(str, "emoji");
        this.A01 = str;
        this.A03 = gCj.A03;
        String str2 = gCj.A02;
        ECF.A1X(str2);
        this.A02 = str2;
        this.A00 = gCj.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SpeakeasyTopicModel) {
                SpeakeasyTopicModel speakeasyTopicModel = (SpeakeasyTopicModel) obj;
                if (!C24750yX.areEqual(this.A01, speakeasyTopicModel.A01) || this.A03 != speakeasyTopicModel.A03 || !C24750yX.areEqual(this.A02, speakeasyTopicModel.A02) || this.A00 != speakeasyTopicModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, C2N6.A02(C2N6.A03(this.A01), this.A03)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
    }
}
