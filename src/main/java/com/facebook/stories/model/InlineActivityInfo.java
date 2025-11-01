package com.facebook.stories.model;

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
import p000X.C51248OoS;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InlineActivityInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(39);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x005d, B:23:0x0067, B:25:0x006f, B:26:0x0079, B:28:0x0081, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = "";
            String strA046 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1423767890:
                                if (!strA0q.equals("display_picture_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1277378677:
                                if (strA0q.equals("object_name")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "objectName");
                                    break;
                                }
                                break;
                            case -775506228:
                                if (strA0q.equals(ECE.A00(47))) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "activityDescription");
                                    break;
                                }
                                break;
                            case 120687574:
                                if (strA0q.equals("activity_icon_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 234982114:
                                if (strA0q.equals(ECE.A00(137))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 278134191:
                                if (strA0q.equals("attachment_page_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InlineActivityInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InlineActivityInfo inlineActivityInfo = new InlineActivityInfo();
            C2N6.A07(strA045, "activityDescription");
            inlineActivityInfo.A00 = strA045;
            inlineActivityInfo.A01 = strA04;
            inlineActivityInfo.A02 = strA042;
            inlineActivityInfo.A03 = strA043;
            inlineActivityInfo.A04 = strA044;
            C2N6.A07(strA046, "objectName");
            inlineActivityInfo.A05 = strA046;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inlineActivityInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineActivityInfo inlineActivityInfo = (InlineActivityInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, ECE.A00(47), inlineActivityInfo.A00);
            AbstractC39481nm.A0E(c4mk, "activity_icon_uri", inlineActivityInfo.A01);
            AbstractC39481nm.A0E(c4mk, ECE.A00(137), inlineActivityInfo.A02);
            AbstractC39481nm.A0E(c4mk, "attachment_page_id", inlineActivityInfo.A03);
            AbstractC39481nm.A0E(c4mk, "display_picture_uri", inlineActivityInfo.A04);
            AbstractC39481nm.A0E(c4mk, "object_name", inlineActivityInfo.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InlineActivityInfo) {
                InlineActivityInfo inlineActivityInfo = (InlineActivityInfo) obj;
                if (!C24750yX.areEqual(this.A00, inlineActivityInfo.A00) || !C24750yX.areEqual(this.A01, inlineActivityInfo.A01) || !C24750yX.areEqual(this.A02, inlineActivityInfo.A02) || !C24750yX.areEqual(this.A03, inlineActivityInfo.A03) || !C24750yX.areEqual(this.A04, inlineActivityInfo.A04) || !C24750yX.areEqual(this.A05, inlineActivityInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
    }
}
