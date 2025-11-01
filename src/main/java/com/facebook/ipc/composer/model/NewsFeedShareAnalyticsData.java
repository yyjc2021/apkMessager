package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.PhJ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class NewsFeedShareAnalyticsData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(37);
    public PhJ A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0042, B:20:0x004a, B:24:0x0057, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0039, B:21:0x004e), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            PhJ phJ = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -2084558552) {
                            if (iHashCode != -799136893) {
                                if (iHashCode == -269852628 && strA0q.equals("share_feed_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("entry_point")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("target_type")) {
                            phJ = (PhJ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhJ.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, NewsFeedShareAnalyticsData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            NewsFeedShareAnalyticsData newsFeedShareAnalyticsData = new NewsFeedShareAnalyticsData();
            newsFeedShareAnalyticsData.A01 = strA04;
            newsFeedShareAnalyticsData.A02 = strA042;
            newsFeedShareAnalyticsData.A00 = phJ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return newsFeedShareAnalyticsData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            NewsFeedShareAnalyticsData newsFeedShareAnalyticsData = (NewsFeedShareAnalyticsData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "entry_point", newsFeedShareAnalyticsData.A01);
            AbstractC39481nm.A0E(c4mk, "share_feed_name", newsFeedShareAnalyticsData.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, newsFeedShareAnalyticsData.A00, "target_type");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NewsFeedShareAnalyticsData) {
                NewsFeedShareAnalyticsData newsFeedShareAnalyticsData = (NewsFeedShareAnalyticsData) obj;
                if (!C24750yX.areEqual(this.A01, newsFeedShareAnalyticsData.A01) || !C24750yX.areEqual(this.A02, newsFeedShareAnalyticsData.A02) || this.A00 != newsFeedShareAnalyticsData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A03(this.A01));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        PhJ phJ = this.A00;
        if (phJ == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, phJ);
        }
    }
}
