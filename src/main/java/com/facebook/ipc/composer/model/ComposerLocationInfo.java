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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.NQ3;
import p000X.SDY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerLocationInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(75);
    public SDY A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003c, B:16:0x0045, B:17:0x004e, B:19:0x0056, B:20:0x0060, B:22:0x0068, B:23:0x006d, B:25:0x0075, B:8:0x001f), top: B:31:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            SDY sdy = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2052343272:
                                if (!strA0q.equals("is_checkin")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case 14399729:
                                if (strA0q.equals("is_place_attachment_removed")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 540601107:
                                if (strA0q.equals("lightweight_place_picker_search_results_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "lightweightPlacePickerSearchResultsId");
                                    break;
                                }
                                break;
                            case 645590132:
                                if (strA0q.equals("tagged_place")) {
                                    sdy = (SDY) AbstractC39481nm.A03(abstractC78133k5, c4mv, SDY.class);
                                    break;
                                }
                                break;
                            case 1630682420:
                                if (strA0q.equals("lightweight_place_picker_places")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, SDY.class);
                                    C2N6.A07(immutableListM410of, "lightweightPlacePickerPlaces");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerLocationInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerLocationInfo composerLocationInfo = new ComposerLocationInfo();
            composerLocationInfo.A03 = zA1S;
            composerLocationInfo.A04 = zA1S2;
            C2N6.A07(immutableListM410of, "lightweightPlacePickerPlaces");
            composerLocationInfo.A01 = immutableListM410of;
            C2N6.A07(strA04, "lightweightPlacePickerSearchResultsId");
            composerLocationInfo.A02 = strA04;
            composerLocationInfo.A00 = sdy;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerLocationInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerLocationInfo composerLocationInfo = (ComposerLocationInfo) obj;
            c4mk.A0m();
            boolean z = composerLocationInfo.A03;
            c4mk.A16("is_checkin");
            c4mk.A1D(z);
            boolean z2 = composerLocationInfo.A04;
            c4mk.A16("is_place_attachment_removed");
            c4mk.A1D(z2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "lightweight_place_picker_places", composerLocationInfo.A01);
            AbstractC39481nm.A0E(c4mk, "lightweight_place_picker_search_results_id", composerLocationInfo.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerLocationInfo.A00, "tagged_place");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerLocationInfo) {
                ComposerLocationInfo composerLocationInfo = (ComposerLocationInfo) obj;
                if (this.A03 != composerLocationInfo.A03 || this.A04 != composerLocationInfo.A04 || !C24750yX.areEqual(this.A01, composerLocationInfo.A01) || !C24750yX.areEqual(this.A02, composerLocationInfo.A02) || !C24750yX.areEqual(this.A00, composerLocationInfo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A05(this.A03), this.A04))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        NQ3.A0A(parcel, this.A01);
        parcel.writeString(this.A02);
        SDY sdy = this.A00;
        if (sdy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, sdy);
        }
    }
}
