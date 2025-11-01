package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ThrowbackCameraRollMediaInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(45);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x0064, B:25:0x006c, B:26:0x0071, B:28:0x0079, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1662474714:
                                if (!strA0q.equals("ranking_features")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "rankingFeatures");
                                    break;
                                }
                            case -896505829:
                                if (strA0q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                    strA0z = ECH.A0z(abstractC78133k5, Property.SYMBOL_Z_ORDER_SOURCE);
                                    break;
                                }
                                break;
                            case -507711982:
                                if (strA0q.equals("photo_path")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "photoPath");
                                    break;
                                }
                                break;
                            case -479437676:
                                if (strA0q.equals("missed_memory_num_days_ago")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 251264124:
                                if (strA0q.equals("camera_timestamp")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1171659305:
                                if (strA0q.equals("local_target_ds")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "localTargetDs");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThrowbackCameraRollMediaInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ThrowbackCameraRollMediaInfo throwbackCameraRollMediaInfo = new ThrowbackCameraRollMediaInfo();
            throwbackCameraRollMediaInfo.A00 = iA1y;
            C2N6.A07(strA04, "localTargetDs");
            throwbackCameraRollMediaInfo.A02 = strA04;
            throwbackCameraRollMediaInfo.A01 = iA1y2;
            C2N6.A07(strA042, "photoPath");
            throwbackCameraRollMediaInfo.A03 = strA042;
            C2N6.A07(strA043, "rankingFeatures");
            throwbackCameraRollMediaInfo.A04 = strA043;
            C2N6.A07(strA0z, Property.SYMBOL_Z_ORDER_SOURCE);
            throwbackCameraRollMediaInfo.A05 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return throwbackCameraRollMediaInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThrowbackCameraRollMediaInfo throwbackCameraRollMediaInfo = (ThrowbackCameraRollMediaInfo) obj;
            c4mk.A0m();
            int i = throwbackCameraRollMediaInfo.A00;
            c4mk.A16("camera_timestamp");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "local_target_ds", throwbackCameraRollMediaInfo.A02);
            int i2 = throwbackCameraRollMediaInfo.A01;
            c4mk.A16("missed_memory_num_days_ago");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "photo_path", throwbackCameraRollMediaInfo.A03);
            AbstractC39481nm.A0E(c4mk, "ranking_features", throwbackCameraRollMediaInfo.A04);
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, throwbackCameraRollMediaInfo.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThrowbackCameraRollMediaInfo) {
                ThrowbackCameraRollMediaInfo throwbackCameraRollMediaInfo = (ThrowbackCameraRollMediaInfo) obj;
                if (this.A00 != throwbackCameraRollMediaInfo.A00 || !C24750yX.areEqual(this.A02, throwbackCameraRollMediaInfo.A02) || this.A01 != throwbackCameraRollMediaInfo.A01 || !C24750yX.areEqual(this.A03, throwbackCameraRollMediaInfo.A03) || !C24750yX.areEqual(this.A04, throwbackCameraRollMediaInfo.A04) || !C24750yX.areEqual(this.A05, throwbackCameraRollMediaInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A04(this.A02, this.A00 + 31) * 31) + this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
