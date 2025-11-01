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
import p000X.ECG;
import p000X.EDQ;
import p000X.EnumC39391nP;
import p000X.G3D;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class InlineActivityInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(69);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003b, B:17:0x0042, B:19:0x004a, B:20:0x0051, B:22:0x0059, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G3D g3d = new G3D();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1423767890:
                                if (!strA1q.equals("display_picture_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    g3d.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 120687574:
                                if (strA1q.equals("activity_icon_uri")) {
                                    g3d.A00 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 234982114:
                                if (strA1q.equals("attachment_object_category")) {
                                    g3d.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 278134191:
                                if (strA1q.equals("attachment_page_id")) {
                                    g3d.A02 = AbstractC39481nm.A04(abstractC78133k5);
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
            inlineActivityInfo.A00 = g3d.A00;
            inlineActivityInfo.A01 = g3d.A01;
            inlineActivityInfo.A02 = g3d.A02;
            inlineActivityInfo.A03 = g3d.A03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inlineActivityInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineActivityInfo inlineActivityInfo = (InlineActivityInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "activity_icon_uri", inlineActivityInfo.A00);
            AbstractC39481nm.A0E(c4mk, "attachment_object_category", inlineActivityInfo.A01);
            AbstractC39481nm.A0E(c4mk, "attachment_page_id", inlineActivityInfo.A02);
            AbstractC39481nm.A0E(c4mk, "display_picture_uri", inlineActivityInfo.A03);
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
                if (!C24750yX.areEqual(this.A00, inlineActivityInfo.A00) || !C24750yX.areEqual(this.A01, inlineActivityInfo.A01) || !C24750yX.areEqual(this.A02, inlineActivityInfo.A02) || !C24750yX.areEqual(this.A03, inlineActivityInfo.A03)) {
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
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
