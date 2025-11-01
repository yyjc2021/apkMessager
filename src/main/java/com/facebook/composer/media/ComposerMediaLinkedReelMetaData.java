package com.facebook.composer.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMediaLinkedReelMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(14);
    public MediaData A00;
    public VideoCreativeEditingData A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            MediaData mediaDataA0U = null;
            String strA042 = null;
            VideoCreativeEditingData videoCreativeEditingData = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1888425858:
                                if (!strA0q.equals("linked_reel_video_creative_editing_data")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    videoCreativeEditingData = (VideoCreativeEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoCreativeEditingData.class);
                                    break;
                                }
                            case -1496222019:
                                if (strA0q.equals("linked_reel_description")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -320842760:
                                if (strA0q.equals("linked_reel_preferred_thumbnail_handle")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1531099204:
                                if (strA0q.equals("linked_reel_media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMediaLinkedReelMetaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMediaLinkedReelMetaData composerMediaLinkedReelMetaData = new ComposerMediaLinkedReelMetaData();
            composerMediaLinkedReelMetaData.A02 = strA04;
            composerMediaLinkedReelMetaData.A00 = mediaDataA0U;
            composerMediaLinkedReelMetaData.A03 = strA042;
            composerMediaLinkedReelMetaData.A01 = videoCreativeEditingData;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMediaLinkedReelMetaData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMediaLinkedReelMetaData composerMediaLinkedReelMetaData = (ComposerMediaLinkedReelMetaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "linked_reel_description", composerMediaLinkedReelMetaData.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMediaLinkedReelMetaData.A00, "linked_reel_media_data");
            AbstractC39481nm.A0E(c4mk, "linked_reel_preferred_thumbnail_handle", composerMediaLinkedReelMetaData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMediaLinkedReelMetaData.A01, "linked_reel_video_creative_editing_data");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMediaLinkedReelMetaData) {
                ComposerMediaLinkedReelMetaData composerMediaLinkedReelMetaData = (ComposerMediaLinkedReelMetaData) obj;
                if (!C24750yX.areEqual(this.A02, composerMediaLinkedReelMetaData.A02) || !C24750yX.areEqual(this.A00, composerMediaLinkedReelMetaData.A00) || !C24750yX.areEqual(this.A03, composerMediaLinkedReelMetaData.A03) || !C24750yX.areEqual(this.A01, composerMediaLinkedReelMetaData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A03(this.A02))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        AbstractC50866Og1.A0z(parcel, this.A00, i);
        C18P.A10(parcel, this.A03);
        VideoCreativeEditingData videoCreativeEditingData = this.A01;
        if (videoCreativeEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoCreativeEditingData.writeToParcel(parcel, i);
        }
    }
}
