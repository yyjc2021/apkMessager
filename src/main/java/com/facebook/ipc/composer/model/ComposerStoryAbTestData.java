package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbshorts.sharesheet.coverphotoselector.model.CoverPhotoSelectionResultDataModel;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECE;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerStoryAbTestData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(6);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0034, B:14:0x003e, B:16:0x0046, B:17:0x004d, B:19:0x0055, B:20:0x005f, B:22:0x0067, B:23:0x006c, B:25:0x0074, B:8:0x001f), top: B:31:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            ImmutableList immutableListA012 = null;
            boolean zA1S = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1787667769:
                                if (!strA0q.equals("caption_variants")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                            case -1199093718:
                                if (strA0q.equals("is_auto_a_b_test_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 421528294:
                                if (strA0q.equals("alternative_thumbnail_handles")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "alternativeThumbnailHandles");
                                    break;
                                }
                                break;
                            case 1399477917:
                                if (strA0q.equals("cover_photo_variants_selection_result_data")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, CoverPhotoSelectionResultDataModel.class);
                                    break;
                                }
                                break;
                            case 1866045987:
                                if (strA0q.equals(ECE.A00(MapboxConstants.ANIMATION_DURATION_SHORT))) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "creationEntryPoint");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerStoryAbTestData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerStoryAbTestData(immutableListM410of, immutableListA01, immutableListA012, strA04, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerStoryAbTestData composerStoryAbTestData = (ComposerStoryAbTestData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "alternative_thumbnail_handles", composerStoryAbTestData.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "caption_variants", composerStoryAbTestData.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "cover_photo_variants_selection_result_data", composerStoryAbTestData.A02);
            AbstractC39481nm.A0E(c4mk, ECE.A00(MapboxConstants.ANIMATION_DURATION_SHORT), composerStoryAbTestData.A03);
            AbstractC50866Og1.A1I(c4mk, "is_auto_a_b_test_enabled", composerStoryAbTestData.A04);
        }
    }

    public ComposerStoryAbTestData(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, boolean z) {
        C2N6.A07(immutableList, "alternativeThumbnailHandles");
        this.A00 = immutableList;
        this.A01 = immutableList2;
        this.A02 = immutableList3;
        C2N6.A07(str, "creationEntryPoint");
        this.A03 = str;
        this.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerStoryAbTestData) {
                ComposerStoryAbTestData composerStoryAbTestData = (ComposerStoryAbTestData) obj;
                if (!C24750yX.areEqual(this.A00, composerStoryAbTestData.A00) || !C24750yX.areEqual(this.A01, composerStoryAbTestData.A01) || !C24750yX.areEqual(this.A02, composerStoryAbTestData.A02) || !C24750yX.areEqual(this.A03, composerStoryAbTestData.A03) || this.A04 != composerStoryAbTestData.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerStoryAbTestData{alternativeThumbnailHandles=");
        sbA0k.append(this.A00);
        sbA0k.append(", captionVariants=");
        sbA0k.append(this.A01);
        sbA0k.append(", coverPhotoVariantsSelectionResultData=");
        sbA0k.append(this.A02);
        sbA0k.append(", creationEntryPoint=");
        sbA0k.append(this.A03);
        sbA0k.append(", isAutoABTestEnabled=");
        return AbstractC165647oU.A0c(sbA0k, this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A0A(parcel, immutableList);
        }
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList2);
            while (c4ggA16.hasNext()) {
                ((CoverPhotoSelectionResultDataModel) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
