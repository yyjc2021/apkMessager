package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC39960Ixh;
import p000X.PgG;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StoryViewerCardEntryPointData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(30);
    public PgG A00;
    public EnumC39960Ixh A01;
    public EnumC39960Ixh A02;
    public PrivacyTextWithEntitiesData A03;
    public StoryViewerCardCtaEntryPointData A04;
    public ImmutableList A05;
    public Boolean A06;
    public Boolean A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x010b, TryCatch #0 {Exception -> 0x010b, blocks: (B:3:0x000c, B:5:0x0016, B:6:0x0020, B:7:0x0023, B:11:0x0030, B:13:0x0038, B:14:0x003d, B:16:0x0045, B:17:0x004e, B:19:0x0056, B:20:0x005f, B:22:0x0067, B:23:0x006c, B:25:0x0074, B:26:0x007d, B:28:0x0085, B:29:0x008a, B:31:0x0092, B:32:0x0097, B:34:0x009f, B:35:0x00a9, B:37:0x00b1, B:38:0x00b9, B:40:0x00c4, B:41:0x00ca, B:43:0x00d2, B:44:0x00d8, B:46:0x00e0, B:8:0x0026), top: B:52:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            PgG pgG = null;
            ImmutableList immutableListA01 = null;
            EnumC39960Ixh enumC39960Ixh = null;
            String strA042 = null;
            StoryViewerCardCtaEntryPointData storyViewerCardCtaEntryPointData = null;
            String strA043 = null;
            PrivacyTextWithEntitiesData privacyTextWithEntitiesData = null;
            Boolean boolA0h = null;
            Boolean boolA0h2 = null;
            EnumC39960Ixh enumC39960Ixh2 = null;
            String strA044 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1946581633:
                                if (!strA0q.equals("header_style")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    enumC39960Ixh = (EnumC39960Ixh) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39960Ixh.class);
                                    break;
                                }
                            case -1323727521:
                                if (strA0q.equals("subheader_text")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -629092476:
                                if (strA0q.equals(ECE.A00(5))) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3063907:
                                if (strA0q.equals("ctas")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, StoryViewerCardCtaEntryPointData.class);
                                    break;
                                }
                                break;
                            case 157482768:
                                if (strA0q.equals("preview_cta_data")) {
                                    storyViewerCardCtaEntryPointData = (StoryViewerCardCtaEntryPointData) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryViewerCardCtaEntryPointData.class);
                                    break;
                                }
                                break;
                            case 928717775:
                                if (strA0q.equals("should_client_blur")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1184148383:
                                if (strA0q.equals("header_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1345352095:
                                if (strA0q.equals("privacy_text_with_entities")) {
                                    privacyTextWithEntitiesData = (PrivacyTextWithEntitiesData) AbstractC39481nm.A03(abstractC78133k5, c4mv, PrivacyTextWithEntitiesData.class);
                                    break;
                                }
                                break;
                            case 1427833563:
                                if (strA0q.equals("background_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1661338681:
                                if (strA0q.equals("cta_layout")) {
                                    pgG = (PgG) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgG.class);
                                    break;
                                }
                                break;
                            case 1913643967:
                                if (strA0q.equals("subheader_style")) {
                                    enumC39960Ixh2 = (EnumC39960Ixh) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39960Ixh.class);
                                    break;
                                }
                                break;
                            case 1917139701:
                                if (strA0q.equals("should_hide_music_pill_cta")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryViewerCardEntryPointData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryViewerCardEntryPointData storyViewerCardEntryPointData = new StoryViewerCardEntryPointData();
            storyViewerCardEntryPointData.A08 = strA04;
            storyViewerCardEntryPointData.A00 = pgG;
            storyViewerCardEntryPointData.A05 = immutableListA01;
            storyViewerCardEntryPointData.A01 = enumC39960Ixh;
            storyViewerCardEntryPointData.A09 = strA042;
            storyViewerCardEntryPointData.A04 = storyViewerCardCtaEntryPointData;
            storyViewerCardEntryPointData.A0A = strA043;
            storyViewerCardEntryPointData.A03 = privacyTextWithEntitiesData;
            storyViewerCardEntryPointData.A06 = boolA0h;
            storyViewerCardEntryPointData.A07 = boolA0h2;
            storyViewerCardEntryPointData.A02 = enumC39960Ixh2;
            storyViewerCardEntryPointData.A0B = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyViewerCardEntryPointData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryViewerCardEntryPointData storyViewerCardEntryPointData = (StoryViewerCardEntryPointData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "background_uri", storyViewerCardEntryPointData.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardEntryPointData.A00, "cta_layout");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ctas", storyViewerCardEntryPointData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardEntryPointData.A01, "header_style");
            AbstractC39481nm.A0E(c4mk, "header_text", storyViewerCardEntryPointData.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardEntryPointData.A04, "preview_cta_data");
            AbstractC39481nm.A0E(c4mk, ECE.A00(5), storyViewerCardEntryPointData.A0A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardEntryPointData.A03, "privacy_text_with_entities");
            AbstractC39481nm.A09(c4mk, storyViewerCardEntryPointData.A06, "should_client_blur");
            AbstractC39481nm.A09(c4mk, storyViewerCardEntryPointData.A07, "should_hide_music_pill_cta");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardEntryPointData.A02, "subheader_style");
            AbstractC39481nm.A0E(c4mk, "subheader_text", storyViewerCardEntryPointData.A0B);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryViewerCardEntryPointData) {
                StoryViewerCardEntryPointData storyViewerCardEntryPointData = (StoryViewerCardEntryPointData) obj;
                if (!C24750yX.areEqual(this.A08, storyViewerCardEntryPointData.A08) || this.A00 != storyViewerCardEntryPointData.A00 || !C24750yX.areEqual(this.A05, storyViewerCardEntryPointData.A05) || this.A01 != storyViewerCardEntryPointData.A01 || !C24750yX.areEqual(this.A09, storyViewerCardEntryPointData.A09) || !C24750yX.areEqual(this.A04, storyViewerCardEntryPointData.A04) || !C24750yX.areEqual(this.A0A, storyViewerCardEntryPointData.A0A) || !C24750yX.areEqual(this.A03, storyViewerCardEntryPointData.A03) || !C24750yX.areEqual(this.A06, storyViewerCardEntryPointData.A06) || !C24750yX.areEqual(this.A07, storyViewerCardEntryPointData.A07) || this.A02 != storyViewerCardEntryPointData.A02 || !C24750yX.areEqual(this.A0B, storyViewerCardEntryPointData.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A04, C2N6.A04(this.A09, (C2N6.A04(this.A05, (C2N6.A03(this.A08) * 31) + AbstractC165647oU.A08(this.A00)) * 31) + AbstractC165647oU.A08(this.A01))))))) * 31) + ECJ.A01(this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A08);
        C18P.A0x(parcel, this.A00);
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((StoryViewerCardCtaEntryPointData) c4ggA16.next(), i);
            }
        }
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A09);
        C18P.A0w(parcel, this.A04, i);
        C18P.A10(parcel, this.A0A);
        C18P.A0w(parcel, this.A03, i);
        AbstractC93764aE.A0o(parcel, this.A06);
        AbstractC93764aE.A0o(parcel, this.A07);
        C18P.A0x(parcel, this.A02);
        String str = this.A0B;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
