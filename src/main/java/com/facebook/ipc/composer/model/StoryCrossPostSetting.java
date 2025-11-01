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
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StoryCrossPostSetting implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(43);
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0058, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1180601235:
                                if (!strA0q.equals("check_box_title")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "checkBoxTitle");
                                    break;
                                }
                            case -109284052:
                                if (strA0q.equals("is_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 5391843:
                                if (strA0q.equals("check_box_subtitle")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "checkBoxSubtitle");
                                    break;
                                }
                                break;
                            case 258764820:
                                if (strA0q.equals("should_post_to_story_by_default")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryCrossPostSetting.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryCrossPostSetting storyCrossPostSetting = new StoryCrossPostSetting();
            C2N6.A07(strA04, "checkBoxSubtitle");
            storyCrossPostSetting.A00 = strA04;
            C2N6.A07(strA042, "checkBoxTitle");
            storyCrossPostSetting.A01 = strA042;
            storyCrossPostSetting.A02 = zA1S;
            storyCrossPostSetting.A03 = zA1S2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyCrossPostSetting;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryCrossPostSetting storyCrossPostSetting = (StoryCrossPostSetting) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "check_box_subtitle", storyCrossPostSetting.A00);
            AbstractC39481nm.A0E(c4mk, "check_box_title", storyCrossPostSetting.A01);
            boolean z = storyCrossPostSetting.A02;
            c4mk.A16("is_enabled");
            c4mk.A1D(z);
            AbstractC50866Og1.A1I(c4mk, "should_post_to_story_by_default", storyCrossPostSetting.A03);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryCrossPostSetting) {
                StoryCrossPostSetting storyCrossPostSetting = (StoryCrossPostSetting) obj;
                if (!C24750yX.areEqual(this.A00, storyCrossPostSetting.A00) || !C24750yX.areEqual(this.A01, storyCrossPostSetting.A01) || this.A02 != storyCrossPostSetting.A02 || this.A03 != storyCrossPostSetting.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
