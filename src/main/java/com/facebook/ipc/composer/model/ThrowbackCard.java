package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ThrowbackCard implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(46);
    public ImmutableList A00;
    public ImmutableList A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:3:0x0010, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x002f, B:13:0x0037, B:14:0x003c, B:16:0x0044, B:17:0x0050, B:19:0x0058, B:20:0x005d, B:22:0x0065, B:23:0x006f, B:25:0x0077, B:26:0x007c, B:28:0x0084, B:29:0x0089, B:31:0x0091, B:32:0x0096, B:34:0x009e, B:8:0x0026), top: B:40:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Long lA19 = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA0z = XplatRemoteAsset.UNKNOWN;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1708662769:
                                if (!strA0q.equals("source_media_i_d")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1027245013:
                                if (strA0q.equals("media_items_to_upload")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                                    C2N6.A07(immutableListM410of, "mediaItemsToUpload");
                                    break;
                                }
                                break;
                            case -896505829:
                                if (strA0q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                    strA0z = ECH.A0z(abstractC78133k5, Property.SYMBOL_Z_ORDER_SOURCE);
                                    break;
                                }
                                break;
                            case -564627676:
                                if (strA0q.equals("remote_media_ids")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "remoteMediaIds");
                                    break;
                                }
                                break;
                            case 3076010:
                                if (strA0q.equals("data")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 292533903:
                                if (strA0q.equals("rms_recommendation_i_d")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 478969561:
                                if (strA0q.equals("rms_recommendation_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2083788458:
                                if (strA0q.equals("campaign_id")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThrowbackCard.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ThrowbackCard throwbackCard = new ThrowbackCard();
            throwbackCard.A02 = lA19;
            throwbackCard.A03 = strA04;
            C2N6.A07(immutableListM410of, "mediaItemsToUpload");
            throwbackCard.A00 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "remoteMediaIds");
            throwbackCard.A01 = immutableListM410of2;
            throwbackCard.A04 = strA042;
            throwbackCard.A05 = strA043;
            C2N6.A07(strA0z, Property.SYMBOL_Z_ORDER_SOURCE);
            throwbackCard.A06 = strA0z;
            throwbackCard.A07 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return throwbackCard;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThrowbackCard throwbackCard = (ThrowbackCard) obj;
            c4mk.A0m();
            AbstractC39481nm.A0D(c4mk, throwbackCard.A02, "campaign_id");
            AbstractC39481nm.A0E(c4mk, "data", throwbackCard.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_items_to_upload", throwbackCard.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "remote_media_ids", throwbackCard.A01);
            AbstractC39481nm.A0E(c4mk, "rms_recommendation_i_d", throwbackCard.A04);
            AbstractC39481nm.A0E(c4mk, "rms_recommendation_type", throwbackCard.A05);
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, throwbackCard.A06);
            AbstractC39481nm.A0E(c4mk, "source_media_i_d", throwbackCard.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThrowbackCard) {
                ThrowbackCard throwbackCard = (ThrowbackCard) obj;
                if (!C24750yX.areEqual(this.A02, throwbackCard.A02) || !C24750yX.areEqual(this.A03, throwbackCard.A03) || !C24750yX.areEqual(this.A00, throwbackCard.A00) || !C24750yX.areEqual(this.A01, throwbackCard.A01) || !C24750yX.areEqual(this.A04, throwbackCard.A04) || !C24750yX.areEqual(this.A05, throwbackCard.A05) || !C24750yX.areEqual(this.A06, throwbackCard.A06) || !C24750yX.areEqual(this.A07, throwbackCard.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0z(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
