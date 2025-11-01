package com.facebook.messaging.montage.forked.viewer.model;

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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECG;
import p000X.EDQ;
import p000X.EnumC39391nP;
import p000X.G5G;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AudienceControlData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(68);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0018 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:47:0x0005, B:49:0x000d, B:50:0x0015, B:51:0x0018, B:55:0x0024, B:57:0x002c, B:58:0x0033, B:60:0x003b, B:61:0x0042, B:63:0x004a, B:64:0x0051, B:66:0x0059, B:67:0x0060, B:69:0x0068, B:70:0x006f, B:72:0x0077, B:73:0x007e, B:75:0x0086, B:76:0x0090, B:78:0x0098, B:52:0x001b), top: B:84:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G5G g5g = new G5G();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -160985414:
                                if (!strA1q.equals("first_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    g5g.A00 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3355:
                                if (strA1q.equals("id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    g5g.A01 = strA04;
                                    C2N6.A07(strA04, "id");
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    g5g.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 178029014:
                                if (strA1q.equals("profile_uri")) {
                                    g5g.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 421072629:
                                if (strA1q.equals("middle_name")) {
                                    g5g.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 797854486:
                                if (strA1q.equals("is_viewer_friend")) {
                                    g5g.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1565793390:
                                if (strA1q.equals("short_name")) {
                                    g5g.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2013122196:
                                if (strA1q.equals("last_name")) {
                                    g5g.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AudienceControlData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AudienceControlData(g5g);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AudienceControlData audienceControlData = (AudienceControlData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "first_name", audienceControlData.A00);
            AbstractC39481nm.A0E(c4mk, "id", audienceControlData.A01);
            boolean z = audienceControlData.A07;
            c4mk.A16("is_viewer_friend");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "last_name", audienceControlData.A02);
            AbstractC39481nm.A0E(c4mk, "middle_name", audienceControlData.A03);
            AbstractC39481nm.A0E(c4mk, "name", audienceControlData.A04);
            AbstractC39481nm.A0E(c4mk, "profile_uri", audienceControlData.A05);
            AbstractC39481nm.A0E(c4mk, "short_name", audienceControlData.A06);
            c4mk.A0j();
        }
    }

    public AudienceControlData(G5G g5g) {
        this.A00 = g5g.A00;
        String str = g5g.A01;
        ECF.A1W(str);
        this.A01 = str;
        this.A07 = g5g.A07;
        this.A02 = g5g.A02;
        this.A03 = g5g.A03;
        this.A04 = g5g.A04;
        this.A05 = g5g.A05;
        this.A06 = g5g.A06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudienceControlData) {
                AudienceControlData audienceControlData = (AudienceControlData) obj;
                if (!C24750yX.areEqual(this.A00, audienceControlData.A00) || !C24750yX.areEqual(this.A01, audienceControlData.A01) || this.A07 != audienceControlData.A07 || !C24750yX.areEqual(this.A02, audienceControlData.A02) || !C24750yX.areEqual(this.A03, audienceControlData.A03) || !C24750yX.areEqual(this.A04, audienceControlData.A04) || !C24750yX.areEqual(this.A05, audienceControlData.A05) || !C24750yX.areEqual(this.A06, audienceControlData.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A07))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
