package com.facebook.ipc.composer.model;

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
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class GoodwillVideo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(26);
    public ImmutableList A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #0 {Exception -> 0x0082, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x004a, B:20:0x0052, B:24:0x0064, B:12:0x0027, B:14:0x002f, B:15:0x0034, B:17:0x003d, B:21:0x005b), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1351377882) {
                            if (iHashCode != -247903143) {
                                if (iHashCode == 2083788458 && strA0q.equals("campaign_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "campaignId");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("edit_payload")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("upload_media")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                            C2N6.A07(immutableListM410of, "uploadMedia");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GoodwillVideo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GoodwillVideo goodwillVideo = new GoodwillVideo();
            C2N6.A07(strA042, "campaignId");
            goodwillVideo.A01 = strA042;
            goodwillVideo.A02 = strA04;
            C2N6.A07(immutableListM410of, "uploadMedia");
            goodwillVideo.A00 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return goodwillVideo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GoodwillVideo goodwillVideo = (GoodwillVideo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "campaign_id", goodwillVideo.A01);
            AbstractC39481nm.A0E(c4mk, "edit_payload", goodwillVideo.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "upload_media", goodwillVideo.A00);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GoodwillVideo) {
                GoodwillVideo goodwillVideo = (GoodwillVideo) obj;
                if (!C24750yX.areEqual(this.A01, goodwillVideo.A01) || !C24750yX.areEqual(this.A02, goodwillVideo.A02) || !C24750yX.areEqual(this.A00, goodwillVideo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        ECK.A1N(parcel, this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a, i);
        }
    }
}
