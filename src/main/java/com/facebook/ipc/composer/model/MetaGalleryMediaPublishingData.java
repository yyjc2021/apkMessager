package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MetaGalleryMediaPublishingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(34);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x003c, B:16:0x0044, B:17:0x004e, B:19:0x0056, B:20:0x0060, B:22:0x0068, B:8:0x0021), top: B:28:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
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
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "mediaSource");
                                    break;
                                }
                                break;
                            case 534628071:
                                if (strA0q.equals("horizon_world_ids")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "horizonWorldIds");
                                    break;
                                }
                                break;
                            case 1557239238:
                                if (strA0q.equals("photo_hub_media_ids")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "photoHubMediaIds");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MetaGalleryMediaPublishingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MetaGalleryMediaPublishingData(immutableListM410of, immutableListM410of2, strA042, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MetaGalleryMediaPublishingData metaGalleryMediaPublishingData = (MetaGalleryMediaPublishingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "horizon_world_ids", metaGalleryMediaPublishingData.A00);
            AbstractC39481nm.A0E(c4mk, "media_source", metaGalleryMediaPublishingData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_hub_media_ids", metaGalleryMediaPublishingData.A01);
            AbstractC39481nm.A0E(c4mk, "source_app_id", metaGalleryMediaPublishingData.A03);
            c4mk.A0j();
        }
    }

    public MetaGalleryMediaPublishingData(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2) {
        C2N6.A07(immutableList, "horizonWorldIds");
        this.A00 = immutableList;
        C2N6.A07(str, "mediaSource");
        this.A02 = str;
        C2N6.A07(immutableList2, "photoHubMediaIds");
        this.A01 = immutableList2;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaGalleryMediaPublishingData) {
                MetaGalleryMediaPublishingData metaGalleryMediaPublishingData = (MetaGalleryMediaPublishingData) obj;
                if (!C24750yX.areEqual(this.A00, metaGalleryMediaPublishingData.A00) || !C24750yX.areEqual(this.A02, metaGalleryMediaPublishingData.A02) || !C24750yX.areEqual(this.A01, metaGalleryMediaPublishingData.A01) || !C24750yX.areEqual(this.A03, metaGalleryMediaPublishingData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeString(this.A02);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            AbstractC50866Og1.A14(parcel, str);
        }
    }
}
