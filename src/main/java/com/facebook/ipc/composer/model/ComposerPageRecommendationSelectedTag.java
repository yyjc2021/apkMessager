package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLPageRecommendationsTag;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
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
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerPageRecommendationSelectedTag implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(86);
    public GraphQLPageRecommendationsTag A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #0 {Exception -> 0x0055, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0033, B:19:0x0044, B:10:0x001d, B:12:0x0025, B:16:0x003b), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            GraphQLPageRecommendationsTag graphQLPageRecommendationsTag = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1949776802) {
                            if (iHashCode == 114586 && strA0q.equals(FalcoACSProvider.TAG)) {
                                graphQLPageRecommendationsTag = (GraphQLPageRecommendationsTag) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLPageRecommendationsTag.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("entrypoint")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPageRecommendationSelectedTag.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPageRecommendationSelectedTag composerPageRecommendationSelectedTag = new ComposerPageRecommendationSelectedTag();
            composerPageRecommendationSelectedTag.A01 = strA04;
            composerPageRecommendationSelectedTag.A00 = graphQLPageRecommendationsTag;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPageRecommendationSelectedTag;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPageRecommendationSelectedTag composerPageRecommendationSelectedTag = (ComposerPageRecommendationSelectedTag) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "entrypoint", composerPageRecommendationSelectedTag.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageRecommendationSelectedTag.A00, FalcoACSProvider.TAG);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPageRecommendationSelectedTag) {
                ComposerPageRecommendationSelectedTag composerPageRecommendationSelectedTag = (ComposerPageRecommendationSelectedTag) obj;
                if (!C24750yX.areEqual(this.A01, composerPageRecommendationSelectedTag.A01) || !C24750yX.areEqual(this.A00, composerPageRecommendationSelectedTag.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        GraphQLPageRecommendationsTag graphQLPageRecommendationsTag = this.A00;
        if (graphQLPageRecommendationsTag == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, graphQLPageRecommendationsTag);
        }
    }
}
