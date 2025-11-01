package com.facebook.groups.share.api.config;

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
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class GroupInspirationConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(96);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x0043, B:19:0x004f, B:20:0x0054, B:22:0x0060, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1515352681:
                                if (!strA0q.equals(ECE.A00(162))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -448654788:
                                if (strA0q.equals(AbstractC76793hO.A00(70))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA0q.equals("group_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "groupId");
                                    break;
                                }
                                break;
                            case 1282307147:
                                if (strA0q.equals("group_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GroupInspirationConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GroupInspirationConfiguration groupInspirationConfiguration = new GroupInspirationConfiguration();
            groupInspirationConfiguration.A00 = strA04;
            groupInspirationConfiguration.A01 = strA042;
            C2N6.A07(strA044, "groupId");
            groupInspirationConfiguration.A02 = strA044;
            groupInspirationConfiguration.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return groupInspirationConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GroupInspirationConfiguration groupInspirationConfiguration = (GroupInspirationConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, ECE.A00(162), groupInspirationConfiguration.A00);
            AbstractC39481nm.A0E(c4mk, AbstractC76793hO.A00(70), groupInspirationConfiguration.A01);
            AbstractC39481nm.A0E(c4mk, "group_id", groupInspirationConfiguration.A02);
            AbstractC39481nm.A0E(c4mk, "group_name", groupInspirationConfiguration.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupInspirationConfiguration) {
                GroupInspirationConfiguration groupInspirationConfiguration = (GroupInspirationConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, groupInspirationConfiguration.A00) || !C24750yX.areEqual(this.A01, groupInspirationConfiguration.A01) || !C24750yX.areEqual(this.A02, groupInspirationConfiguration.A02) || !C24750yX.areEqual(this.A03, groupInspirationConfiguration.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
