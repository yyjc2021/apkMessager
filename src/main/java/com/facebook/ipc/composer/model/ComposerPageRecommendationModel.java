package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.model.GraphQLPageRecommendationsTag;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPageRecommendationModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(85);
    public GraphQLPage A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x003c, B:16:0x0044, B:17:0x0050, B:19:0x0058, B:20:0x005d, B:22:0x0065, B:23:0x006f, B:25:0x0077, B:8:0x0022), top: B:31:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            GraphQLPage graphQLPage = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "POSITIVE";
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1889665549:
                                if (!strA1q.equals("recommended_page")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    graphQLPage = (GraphQLPage) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLPage.class);
                                    break;
                                }
                            case 128727013:
                                if (strA1q.equals("available_page_recommendation_tags")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, GraphQLPageRecommendationsTag.class);
                                    C2N6.A07(immutableListM410of, "availablePageRecommendationTags");
                                    break;
                                }
                                break;
                            case 304613138:
                                if (strA1q.equals("page_is_eligible_for_tags")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 767620096:
                                if (strA1q.equals("recommendation_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "recommendationType");
                                    break;
                                }
                                break;
                            case 1456563005:
                                if (strA1q.equals("selected_tags")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerPageRecommendationSelectedTag.class);
                                    C2N6.A07(immutableListM410of2, "selectedTags");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPageRecommendationModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPageRecommendationModel composerPageRecommendationModel = new ComposerPageRecommendationModel();
            C2N6.A07(immutableListM410of, "availablePageRecommendationTags");
            composerPageRecommendationModel.A01 = immutableListM410of;
            composerPageRecommendationModel.A04 = zA1S;
            C2N6.A07(strA04, "recommendationType");
            composerPageRecommendationModel.A03 = strA04;
            composerPageRecommendationModel.A00 = graphQLPage;
            C2N6.A07(immutableListM410of2, "selectedTags");
            composerPageRecommendationModel.A02 = immutableListM410of2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPageRecommendationModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPageRecommendationModel composerPageRecommendationModel = (ComposerPageRecommendationModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "available_page_recommendation_tags", composerPageRecommendationModel.A01);
            boolean z = composerPageRecommendationModel.A04;
            c4mk.A16("page_is_eligible_for_tags");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "recommendation_type", composerPageRecommendationModel.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageRecommendationModel.A00, "recommended_page");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_tags", composerPageRecommendationModel.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPageRecommendationModel) {
                ComposerPageRecommendationModel composerPageRecommendationModel = (ComposerPageRecommendationModel) obj;
                if (!C24750yX.areEqual(this.A01, composerPageRecommendationModel.A01) || this.A04 != composerPageRecommendationModel.A04 || !C24750yX.areEqual(this.A03, composerPageRecommendationModel.A03) || !C24750yX.areEqual(this.A00, composerPageRecommendationModel.A00) || !C24750yX.areEqual(this.A02, composerPageRecommendationModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A02(C2N6.A03(this.A01), this.A04))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NQ3.A0A(parcel, this.A01);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A03);
        GraphQLPage graphQLPage = this.A00;
        if (graphQLPage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, graphQLPage);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerPageRecommendationSelectedTag) c4ggA0a.next(), i);
        }
    }
}
