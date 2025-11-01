package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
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
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC55664RmR;
import p000X.Ll7;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplate implements Parcelable, InterfaceC55664RmR {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(90);
    public CxpDownstreamUseXpostMetadata A00;
    public Ll7 A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0024 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:59:0x000d, B:61:0x0017, B:62:0x0021, B:63:0x0024, B:67:0x0031, B:69:0x003a, B:70:0x0045, B:72:0x004e, B:73:0x0053, B:75:0x005c, B:76:0x0061, B:78:0x0069, B:79:0x006e, B:81:0x0077, B:82:0x007c, B:84:0x0085, B:85:0x008a, B:87:0x0093, B:88:0x009a, B:90:0x00a3, B:91:0x00ad, B:93:0x00b5, B:94:0x00bb, B:96:0x00c3, B:97:0x00cd, B:99:0x00d5, B:100:0x00dd, B:102:0x00e6, B:64:0x0027), top: B:108:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            String strA04 = null;
            CxpDownstreamUseXpostMetadata cxpDownstreamUseXpostMetadata = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            Ll7 ll7 = null;
            ImmutableList immutableListA012 = null;
            String strA048 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1980481413:
                                if (!strA0q.equals("template_media_source")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1408254703:
                                if (strA0q.equals("audio_tracks")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateAudioTrack.class);
                                    break;
                                }
                                break;
                            case -807906463:
                                if (strA0q.equals("ig_downstream_xpost_meta_data")) {
                                    cxpDownstreamUseXpostMetadata = (CxpDownstreamUseXpostMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, CxpDownstreamUseXpostMetadata.class);
                                    break;
                                }
                                break;
                            case -737588058:
                                if (strA0q.equals("icon_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -334606319:
                                if (strA0q.equals("template_video_set_from_graph_q_l_media_graph_q_l")) {
                                    ll7 = (Ll7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Ll7.class);
                                    break;
                                }
                                break;
                            case 30945484:
                                if (strA0q.equals("video_tracks")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoTrack.class);
                                    break;
                                }
                                break;
                            case 113825548:
                                if (strA0q.equals("template_image_preview_uri")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 348125582:
                                if (strA0q.equals("template_displayed_name")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 752641086:
                                if (strA0q.equals(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL)) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 838584247:
                                if (strA0q.equals("template_description")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1261475204:
                                if (strA0q.equals("template_video_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1769642752:
                                if (strA0q.equals("template_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "templateId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplate.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplate(cxpDownstreamUseXpostMetadata, ll7, immutableListA01, immutableListA012, strA04, strA042, strA043, strA044, strA048, strA045, strA046, strA047);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplate inspirationVideoTemplate = (InspirationVideoTemplate) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "audio_tracks", inspirationVideoTemplate.A02);
            AbstractC39481nm.A0E(c4mk, "icon_uri", inspirationVideoTemplate.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplate.A00, "ig_downstream_xpost_meta_data");
            AbstractC39481nm.A0E(c4mk, MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL, inspirationVideoTemplate.A05);
            AbstractC39481nm.A0E(c4mk, "template_description", inspirationVideoTemplate.A06);
            AbstractC39481nm.A0E(c4mk, "template_displayed_name", inspirationVideoTemplate.A07);
            AbstractC39481nm.A0E(c4mk, "template_id", inspirationVideoTemplate.A08);
            AbstractC39481nm.A0E(c4mk, "template_image_preview_uri", inspirationVideoTemplate.A09);
            AbstractC39481nm.A0E(c4mk, "template_media_source", inspirationVideoTemplate.A0A);
            AbstractC39481nm.A0E(c4mk, "template_video_id", inspirationVideoTemplate.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplate.A01, "template_video_set_from_graph_q_l_media_graph_q_l");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_tracks", inspirationVideoTemplate.A03);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplate(CxpDownstreamUseXpostMetadata cxpDownstreamUseXpostMetadata, Ll7 ll7, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.A02 = immutableList;
        this.A04 = str;
        this.A00 = cxpDownstreamUseXpostMetadata;
        this.A05 = str2;
        this.A06 = str3;
        this.A07 = str4;
        C2N6.A07(str5, "templateId");
        this.A08 = str5;
        this.A09 = str6;
        this.A0A = str7;
        this.A0B = str8;
        this.A01 = ll7;
        this.A03 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55664RmR
    public /* synthetic */ String BIJ() {
        String str = this.A07;
        return str == null ? "" : str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplate) {
                InspirationVideoTemplate inspirationVideoTemplate = (InspirationVideoTemplate) obj;
                if (!C24750yX.areEqual(this.A02, inspirationVideoTemplate.A02) || !C24750yX.areEqual(this.A04, inspirationVideoTemplate.A04) || !C24750yX.areEqual(this.A00, inspirationVideoTemplate.A00) || !C24750yX.areEqual(this.A05, inspirationVideoTemplate.A05) || !C24750yX.areEqual(this.A06, inspirationVideoTemplate.A06) || !C24750yX.areEqual(this.A07, inspirationVideoTemplate.A07) || !C24750yX.areEqual(this.A08, inspirationVideoTemplate.A08) || !C24750yX.areEqual(this.A09, inspirationVideoTemplate.A09) || !C24750yX.areEqual(this.A0A, inspirationVideoTemplate.A0A) || !C24750yX.areEqual(this.A0B, inspirationVideoTemplate.A0B) || !C24750yX.areEqual(this.A01, inspirationVideoTemplate.A01) || !C24750yX.areEqual(this.A03, inspirationVideoTemplate.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A03(this.A02))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((InspirationVideoTemplateAudioTrack) c4ggA16.next(), i);
            }
        }
        C18P.A10(parcel, this.A04);
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        AbstractC44815L6u.A0x(parcel, this.A01);
        ImmutableList immutableList2 = this.A03;
        if (immutableList2 == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
        while (c4ggA162.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoTrack) c4ggA162.next(), i);
        }
    }
}
