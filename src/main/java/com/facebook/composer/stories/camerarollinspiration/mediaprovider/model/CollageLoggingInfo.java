package com.facebook.composer.stories.camerarollinspiration.mediaprovider.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CollageLoggingInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(24);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0096, TryCatch #0 {Exception -> 0x0096, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0039, B:16:0x0041, B:17:0x004b, B:19:0x0053, B:20:0x005d, B:22:0x0065, B:8:0x001e), top: B:28:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2126711345:
                                if (!strA0q.equals("selection_rule")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "selectionRule");
                                    break;
                                }
                            case -1573629589:
                                if (strA0q.equals("start_date")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "startDate");
                                    break;
                                }
                                break;
                            case 1725067410:
                                if (strA0q.equals("end_date")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "endDate");
                                    break;
                                }
                                break;
                            case 1939621913:
                                if (strA0q.equals("media_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                                    C2N6.A07(immutableListM410of, "mediaList");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CollageLoggingInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CollageLoggingInfo collageLoggingInfo = new CollageLoggingInfo();
            C2N6.A07(strA04, "endDate");
            collageLoggingInfo.A01 = strA04;
            C2N6.A07(immutableListM410of, "mediaList");
            collageLoggingInfo.A00 = immutableListM410of;
            C2N6.A07(strA042, "selectionRule");
            collageLoggingInfo.A02 = strA042;
            C2N6.A07(strA043, "startDate");
            collageLoggingInfo.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return collageLoggingInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CollageLoggingInfo collageLoggingInfo = (CollageLoggingInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "end_date", collageLoggingInfo.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_list", collageLoggingInfo.A00);
            AbstractC39481nm.A0E(c4mk, "selection_rule", collageLoggingInfo.A02);
            AbstractC39481nm.A0E(c4mk, "start_date", collageLoggingInfo.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CollageLoggingInfo) {
                CollageLoggingInfo collageLoggingInfo = (CollageLoggingInfo) obj;
                if (!C24750yX.areEqual(this.A01, collageLoggingInfo.A01) || !C24750yX.areEqual(this.A00, collageLoggingInfo.A00) || !C24750yX.areEqual(this.A02, collageLoggingInfo.A02) || !C24750yX.areEqual(this.A03, collageLoggingInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a, i);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
