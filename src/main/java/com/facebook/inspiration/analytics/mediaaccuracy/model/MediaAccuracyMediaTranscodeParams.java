package com.facebook.inspiration.analytics.mediaaccuracy.model;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyMediaTranscodeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(32);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:3:0x0012, B:5:0x001a, B:6:0x0022, B:7:0x0025, B:11:0x0032, B:13:0x003a, B:14:0x003f, B:16:0x0047, B:17:0x004c, B:19:0x0054, B:20:0x0059, B:22:0x0061, B:23:0x006b, B:25:0x0073, B:26:0x007f, B:28:0x0087, B:29:0x008c, B:31:0x0094, B:32:0x0099, B:34:0x00a1, B:35:0x00ae, B:37:0x00b6, B:38:0x00bc, B:40:0x00c4, B:41:0x00ca, B:43:0x00d2, B:8:0x0028), top: B:49:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            int iA1y = 0;
            int iA1y2 = -1;
            int iA1y3 = -1;
            int iA1y4 = -1;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            int iA1y5 = -1;
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1805802099:
                                if (!strA0q.equals("number_of_media_segments")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1742997186:
                                if (strA0q.equals("entire_media_trim_end_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1303642706:
                                if (strA0q.equals("max_upload_duration_ms")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1264632155:
                                if (strA0q.equals("media_segment_list")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaAccuracyMediaSegment.class);
                                    C2N6.A07(immutableListM410of2, "mediaSegmentList");
                                    break;
                                }
                                break;
                            case -592375446:
                                if (strA0q.equals("expected_entire_duration_ms")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -391602345:
                                if (strA0q.equals("entire_media_trim_start_ms")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -238192593:
                                if (strA0q.equals("g_l_renderer_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaAccuracyGLRenderer.class);
                                    C2N6.A07(immutableListM410of, "gLRendererList");
                                    break;
                                }
                                break;
                            case -84625186:
                                if (strA0q.equals("source_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "sourceType");
                                    break;
                                }
                                break;
                            case 236190398:
                                if (strA0q.equals("has_audible_sound_overlay")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1015253583:
                                if (strA0q.equals("is_single_photo_to_video_conversion")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1538195159:
                                if (strA0q.equals("is_entire_media_muted")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMediaTranscodeParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMediaTranscodeParams(immutableListM410of, immutableListM410of2, strA04, iA1y2, iA1y3, iA1y4, iA1y5, iA1y, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = (MediaAccuracyMediaTranscodeParams) obj;
            c4mk.A0m();
            int i = mediaAccuracyMediaTranscodeParams.A00;
            c4mk.A16("entire_media_trim_end_ms");
            c4mk.A0q(i);
            int i2 = mediaAccuracyMediaTranscodeParams.A01;
            c4mk.A16("entire_media_trim_start_ms");
            c4mk.A0q(i2);
            int i3 = mediaAccuracyMediaTranscodeParams.A02;
            c4mk.A16("expected_entire_duration_ms");
            c4mk.A0q(i3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "g_l_renderer_list", mediaAccuracyMediaTranscodeParams.A05);
            boolean z = mediaAccuracyMediaTranscodeParams.A08;
            c4mk.A16("has_audible_sound_overlay");
            c4mk.A1D(z);
            boolean z2 = mediaAccuracyMediaTranscodeParams.A09;
            c4mk.A16("is_entire_media_muted");
            c4mk.A1D(z2);
            boolean z3 = mediaAccuracyMediaTranscodeParams.A0A;
            c4mk.A16("is_single_photo_to_video_conversion");
            c4mk.A1D(z3);
            int i4 = mediaAccuracyMediaTranscodeParams.A03;
            c4mk.A16("max_upload_duration_ms");
            c4mk.A0q(i4);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_segment_list", mediaAccuracyMediaTranscodeParams.A06);
            int i5 = mediaAccuracyMediaTranscodeParams.A04;
            c4mk.A16("number_of_media_segments");
            c4mk.A0q(i5);
            AbstractC39481nm.A0E(c4mk, "source_type", mediaAccuracyMediaTranscodeParams.A07);
            c4mk.A0j();
        }
    }

    public MediaAccuracyMediaTranscodeParams(ImmutableList immutableList, ImmutableList immutableList2, String str, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        C2N6.A07(immutableList, "gLRendererList");
        this.A05 = immutableList;
        this.A08 = z;
        this.A09 = z2;
        this.A0A = z3;
        this.A03 = i4;
        C2N6.A07(immutableList2, "mediaSegmentList");
        this.A06 = immutableList2;
        this.A04 = i5;
        C2N6.A07(str, "sourceType");
        this.A07 = str;
        if (this.A04 != this.A06.size()) {
            throw AnonymousClass001.A0P("The number of media segments doesn't match");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMediaTranscodeParams) {
                MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = (MediaAccuracyMediaTranscodeParams) obj;
                if (this.A00 != mediaAccuracyMediaTranscodeParams.A00 || this.A01 != mediaAccuracyMediaTranscodeParams.A01 || this.A02 != mediaAccuracyMediaTranscodeParams.A02 || !C24750yX.areEqual(this.A05, mediaAccuracyMediaTranscodeParams.A05) || this.A08 != mediaAccuracyMediaTranscodeParams.A08 || this.A09 != mediaAccuracyMediaTranscodeParams.A09 || this.A0A != mediaAccuracyMediaTranscodeParams.A0A || this.A03 != mediaAccuracyMediaTranscodeParams.A03 || !C24750yX.areEqual(this.A06, mediaAccuracyMediaTranscodeParams.A06) || this.A04 != mediaAccuracyMediaTranscodeParams.A04 || !C24750yX.areEqual(this.A07, mediaAccuracyMediaTranscodeParams.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, (C2N6.A04(this.A06, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, ((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02), this.A08), this.A09), this.A0A) * 31) + this.A03) * 31) + this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((MediaAccuracyGLRenderer) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A03);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A06);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((MediaAccuracyMediaSegment) c4ggA0a2.next(), i);
        }
        parcel.writeInt(this.A04);
        parcel.writeString(this.A07);
    }
}
