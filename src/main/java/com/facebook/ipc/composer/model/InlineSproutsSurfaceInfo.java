package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Map;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.PhU;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InlineSproutsSurfaceInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(29);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableMap A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002c, B:13:0x0034, B:14:0x003e, B:16:0x0046, B:17:0x004b, B:19:0x0053, B:20:0x005f, B:22:0x0067, B:23:0x006c, B:25:0x0074, B:26:0x0086, B:28:0x008e, B:8:0x0023), top: B:34:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableMap immutableMapA0Z = RegularImmutableMap.A03;
            ImmutableMap immutableMapA0Z2 = immutableMapA0Z;
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1996089830:
                                if (!strA0q.equals("sprouts")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PhU.class);
                                    C2N6.A07(immutableListM410of2, "sprouts");
                                    break;
                                }
                            case -1092213785:
                                if (strA0q.equals("sprout_surface")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -127403002:
                                if (strA0q.equals("bottom_sprouts")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, PhU.class);
                                    C2N6.A07(immutableListM410of, "bottomSprouts");
                                    break;
                                }
                                break;
                            case 835102449:
                                if (strA0q.equals("ranker_request_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1666722613:
                                if (strA0q.equals("sprout_metadata")) {
                                    immutableMapA0Z2 = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(PhU.class), InlineSproutsMetadata.class);
                                    C2N6.A07(immutableMapA0Z2, "sproutMetadata");
                                    break;
                                }
                                break;
                            case 2065618760:
                                if (strA0q.equals("bottom_sprouts_metadata")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(PhU.class), InlineSproutsMetadata.class);
                                    C2N6.A07(immutableMapA0Z, "bottomSproutsMetadata");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InlineSproutsSurfaceInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InlineSproutsSurfaceInfo inlineSproutsSurfaceInfo = new InlineSproutsSurfaceInfo();
            C2N6.A07(immutableListM410of, "bottomSprouts");
            inlineSproutsSurfaceInfo.A00 = immutableListM410of;
            C2N6.A07(immutableMapA0Z, "bottomSproutsMetadata");
            inlineSproutsSurfaceInfo.A02 = immutableMapA0Z;
            inlineSproutsSurfaceInfo.A04 = strA04;
            C2N6.A07(immutableMapA0Z2, "sproutMetadata");
            inlineSproutsSurfaceInfo.A03 = immutableMapA0Z2;
            inlineSproutsSurfaceInfo.A05 = strA042;
            C2N6.A07(immutableListM410of2, "sprouts");
            inlineSproutsSurfaceInfo.A01 = immutableListM410of2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inlineSproutsSurfaceInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineSproutsSurfaceInfo inlineSproutsSurfaceInfo = (InlineSproutsSurfaceInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bottom_sprouts", inlineSproutsSurfaceInfo.A00);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inlineSproutsSurfaceInfo.A02, "bottom_sprouts_metadata");
            AbstractC39481nm.A0E(c4mk, "ranker_request_id", inlineSproutsSurfaceInfo.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inlineSproutsSurfaceInfo.A03, "sprout_metadata");
            AbstractC39481nm.A0E(c4mk, "sprout_surface", inlineSproutsSurfaceInfo.A05);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sprouts", inlineSproutsSurfaceInfo.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InlineSproutsSurfaceInfo) {
                InlineSproutsSurfaceInfo inlineSproutsSurfaceInfo = (InlineSproutsSurfaceInfo) obj;
                if (!C24750yX.areEqual(this.A00, inlineSproutsSurfaceInfo.A00) || !C24750yX.areEqual(this.A02, inlineSproutsSurfaceInfo.A02) || !C24750yX.areEqual(this.A04, inlineSproutsSurfaceInfo.A04) || !C24750yX.areEqual(this.A03, inlineSproutsSurfaceInfo.A03) || !C24750yX.areEqual(this.A05, inlineSproutsSurfaceInfo.A05) || !C24750yX.areEqual(this.A01, inlineSproutsSurfaceInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC93734aB.A1J(parcel, (PhU) c4ggA0a.next());
        }
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A02);
        while (c4ggA0Y.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0Y);
            AbstractC93734aB.A1J(parcel, (PhU) entryA13.getKey());
            parcel.writeParcelable((Parcelable) entryA13.getValue(), i);
        }
        C18P.A10(parcel, this.A04);
        C4GG c4ggA0Y2 = ECJ.A0Y(parcel, this.A03);
        while (c4ggA0Y2.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0Y2);
            AbstractC93734aB.A1J(parcel, (PhU) entryA132.getKey());
            parcel.writeParcelable((Parcelable) entryA132.getValue(), i);
        }
        C18P.A10(parcel, this.A05);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            AbstractC93734aB.A1J(parcel, (PhU) c4ggA0a2.next());
        }
    }
}
