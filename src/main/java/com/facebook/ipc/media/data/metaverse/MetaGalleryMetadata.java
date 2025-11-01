package com.facebook.ipc.media.data.metaverse;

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
import p000X.C18P;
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
public final class MetaGalleryMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(91);
    public long A00;
    public HorizonMetadata A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:45:0x001b A[Catch: Exception -> 0x0084, TryCatch #0 {Exception -> 0x0084, blocks: (B:41:0x0008, B:43:0x0010, B:44:0x0018, B:45:0x001b, B:49:0x0027, B:51:0x002f, B:52:0x0034, B:54:0x003c, B:55:0x0046, B:57:0x004e, B:58:0x0057, B:60:0x005f, B:61:0x0064, B:63:0x006c, B:64:0x0071, B:66:0x0079, B:46:0x001e), top: B:72:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            HorizonMetadata horizonMetadata = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -272693091:
                                if (!strA0q.equals("source_app_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "mediaSource");
                                    break;
                                }
                                break;
                            case 500842835:
                                if (strA0q.equals("horizon_metadata")) {
                                    horizonMetadata = (HorizonMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, HorizonMetadata.class);
                                    break;
                                }
                                break;
                            case 735613411:
                                if (strA0q.equals("ctime_second")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1020064845:
                                if (strA0q.equals("photo_hub_media_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1901043637:
                                if (strA0q.equals("location")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MetaGalleryMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MetaGalleryMetadata(horizonMetadata, strA04, strA044, strA042, strA043, jA16);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MetaGalleryMetadata metaGalleryMetadata = (MetaGalleryMetadata) obj;
            c4mk.A0m();
            long j = metaGalleryMetadata.A00;
            c4mk.A16("ctime_second");
            c4mk.A0u(j);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, metaGalleryMetadata.A01, "horizon_metadata");
            AbstractC39481nm.A0E(c4mk, "location", metaGalleryMetadata.A02);
            AbstractC39481nm.A0E(c4mk, "media_source", metaGalleryMetadata.A03);
            AbstractC39481nm.A0E(c4mk, "photo_hub_media_id", metaGalleryMetadata.A04);
            AbstractC39481nm.A0E(c4mk, "source_app_id", metaGalleryMetadata.A05);
            c4mk.A0j();
        }
    }

    public MetaGalleryMetadata(HorizonMetadata horizonMetadata, String str, String str2, String str3, String str4, long j) {
        this.A00 = j;
        this.A01 = horizonMetadata;
        this.A02 = str;
        C2N6.A07(str2, "mediaSource");
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaGalleryMetadata) {
                MetaGalleryMetadata metaGalleryMetadata = (MetaGalleryMetadata) obj;
                if (this.A00 != metaGalleryMetadata.A00 || !C24750yX.areEqual(this.A01, metaGalleryMetadata.A01) || !C24750yX.areEqual(this.A02, metaGalleryMetadata.A02) || !C24750yX.areEqual(this.A03, metaGalleryMetadata.A03) || !C24750yX.areEqual(this.A04, metaGalleryMetadata.A04) || !C24750yX.areEqual(this.A05, metaGalleryMetadata.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C18O.A00(this.A00) + 31)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
