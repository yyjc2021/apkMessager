package com.facebook.ipc.composer.model;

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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerPostToInstagramData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(93);
    public ImmutableList A00;
    public String A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: Exception -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x0048, B:20:0x0050, B:24:0x0062, B:12:0x0027, B:14:0x002f, B:15:0x003b, B:17:0x0043, B:21:0x0059), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -973479914) {
                            if (iHashCode != 909998443) {
                                if (iHashCode == 1900752539 && strA0q.equals("selected_instagram_account_for_crossposting")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "selectedInstagramAccountForCrossposting");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("list_of_cross_universe_instagram_data")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, CrossUniverseSingleInstagramData.class);
                                C2N6.A07(immutableListM410of, "listOfCrossUniverseInstagramData");
                            }
                        } else if (strA0q.equals("is_business_instagram_account")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPostToInstagramData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPostToInstagramData composerPostToInstagramData = new ComposerPostToInstagramData();
            composerPostToInstagramData.A02 = zA1S;
            C2N6.A07(immutableListM410of, "listOfCrossUniverseInstagramData");
            composerPostToInstagramData.A00 = immutableListM410of;
            C2N6.A07(strA04, "selectedInstagramAccountForCrossposting");
            composerPostToInstagramData.A01 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPostToInstagramData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPostToInstagramData composerPostToInstagramData = (ComposerPostToInstagramData) obj;
            c4mk.A0m();
            boolean z = composerPostToInstagramData.A02;
            c4mk.A16("is_business_instagram_account");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "list_of_cross_universe_instagram_data", composerPostToInstagramData.A00);
            AbstractC39481nm.A0E(c4mk, "selected_instagram_account_for_crossposting", composerPostToInstagramData.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPostToInstagramData) {
                ComposerPostToInstagramData composerPostToInstagramData = (ComposerPostToInstagramData) obj;
                if (this.A02 != composerPostToInstagramData.A02 || !C24750yX.areEqual(this.A00, composerPostToInstagramData.A00) || !C24750yX.areEqual(this.A01, composerPostToInstagramData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((CrossUniverseSingleInstagramData) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A01);
    }
}
