package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerFundraiserForStoryData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(52);
    public GraphQLTextWithEntities A00;
    public GraphQLTextWithEntities A01;
    public GraphQLTextWithEntities A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004b, B:20:0x0055, B:22:0x005d, B:23:0x0066, B:25:0x006e, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GraphQLTextWithEntities graphQLTextWithEntities = null;
            GraphQLTextWithEntities graphQLTextWithEntities2 = null;
            GraphQLTextWithEntities graphQLTextWithEntities3 = null;
            String strA04 = null;
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1199625502:
                                if (!strA1q.equals("all_donations_summary_text")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                            case -1051166146:
                                if (strA1q.equals("detailed_amount_raised_with_charity_text")) {
                                    graphQLTextWithEntities2 = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                            case 1490300194:
                                if (strA1q.equals("charity_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "charityId");
                                    break;
                                }
                                break;
                            case 1782764648:
                                if (strA1q.equals("profile_picture")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1938500829:
                                if (strA1q.equals("donors_social_context_text")) {
                                    graphQLTextWithEntities3 = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerFundraiserForStoryData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerFundraiserForStoryData composerFundraiserForStoryData = new ComposerFundraiserForStoryData();
            composerFundraiserForStoryData.A00 = graphQLTextWithEntities;
            C2N6.A07(strA042, "charityId");
            composerFundraiserForStoryData.A03 = strA042;
            composerFundraiserForStoryData.A01 = graphQLTextWithEntities2;
            composerFundraiserForStoryData.A02 = graphQLTextWithEntities3;
            composerFundraiserForStoryData.A04 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerFundraiserForStoryData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerFundraiserForStoryData composerFundraiserForStoryData = (ComposerFundraiserForStoryData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerFundraiserForStoryData.A00, "all_donations_summary_text");
            AbstractC39481nm.A0E(c4mk, "charity_id", composerFundraiserForStoryData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerFundraiserForStoryData.A01, "detailed_amount_raised_with_charity_text");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerFundraiserForStoryData.A02, "donors_social_context_text");
            AbstractC39481nm.A0E(c4mk, "profile_picture", composerFundraiserForStoryData.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerFundraiserForStoryData) {
                ComposerFundraiserForStoryData composerFundraiserForStoryData = (ComposerFundraiserForStoryData) obj;
                if (!C24750yX.areEqual(this.A00, composerFundraiserForStoryData.A00) || !C24750yX.areEqual(this.A03, composerFundraiserForStoryData.A03) || !C24750yX.areEqual(this.A01, composerFundraiserForStoryData.A01) || !C24750yX.areEqual(this.A02, composerFundraiserForStoryData.A02) || !C24750yX.areEqual(this.A04, composerFundraiserForStoryData.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A03(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0x(parcel, this.A00);
        parcel.writeString(this.A03);
        AbstractC44815L6u.A0x(parcel, this.A01);
        AbstractC44815L6u.A0x(parcel, this.A02);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
