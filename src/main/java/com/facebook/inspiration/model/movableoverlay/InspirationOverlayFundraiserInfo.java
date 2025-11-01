package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECE;
import p000X.EnumC39391nP;
import p000X.PhX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationOverlayFundraiserInfo implements Parcelable {
    public static volatile PhX A07;
    public static volatile InspirationOverlayPosition A08;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(50);
    public int A00;
    public PhX A01;
    public InspirationOverlayPosition A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x009f, TryCatch #0 {Exception -> 0x009f, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x0041, B:16:0x0049, B:17:0x0053, B:19:0x0059, B:20:0x0064, B:22:0x0070, B:23:0x007a, B:25:0x0082, B:26:0x008c, B:28:0x0094, B:8:0x0021), top: B:34:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            PhX phX = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2030994180:
                                if (!strA0q.equals("sticker_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(phX, "stickerType", hashSetA0x);
                                    break;
                                }
                            case -761937713:
                                if (strA0q.equals("fundraiser_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "fundraiserId");
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                                    break;
                                }
                                break;
                            case 620927995:
                                if (strA0q.equals(ECE.A00(159))) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "fundraiserStickerStyle");
                                    break;
                                }
                                break;
                            case 1523404155:
                                if (strA0q.equals("creation_source")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "creationSource");
                                    break;
                                }
                                break;
                            case 1938174114:
                                if (strA0q.equals("fundraiser_sticker_version")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayFundraiserInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayFundraiserInfo(phX, inspirationOverlayPositionA0M, strA04, strA042, strA043, hashSetA0x, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayFundraiserInfo inspirationOverlayFundraiserInfo = (InspirationOverlayFundraiserInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "creation_source", inspirationOverlayFundraiserInfo.A03);
            AbstractC39481nm.A0E(c4mk, "fundraiser_id", inspirationOverlayFundraiserInfo.A04);
            AbstractC39481nm.A0E(c4mk, ECE.A00(159), inspirationOverlayFundraiserInfo.A05);
            int i = inspirationOverlayFundraiserInfo.A00;
            c4mk.A16("fundraiser_sticker_version");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayFundraiserInfo.A01(), "overlay_position");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayFundraiserInfo.A00(), "sticker_type");
            c4mk.A0j();
        }
    }

    public InspirationOverlayFundraiserInfo(PhX phX, InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, String str3, Set set, int i) {
        C2N6.A07(str, "creationSource");
        this.A03 = str;
        C2N6.A07(str2, "fundraiserId");
        this.A04 = str2;
        C2N6.A07(str3, "fundraiserStickerStyle");
        this.A05 = str3;
        this.A00 = i;
        this.A02 = inspirationOverlayPosition;
        this.A01 = phX;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A06.contains("stickerType")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = PhX.A17;
                }
            }
        }
        return A07;
    }

    public InspirationOverlayPosition A01() {
        if (AbstractC44813L6s.A1S(this.A06)) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = AbstractC44814L6t.A0L();
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayFundraiserInfo) {
                InspirationOverlayFundraiserInfo inspirationOverlayFundraiserInfo = (InspirationOverlayFundraiserInfo) obj;
                if (!C24750yX.areEqual(this.A03, inspirationOverlayFundraiserInfo.A03) || !C24750yX.areEqual(this.A04, inspirationOverlayFundraiserInfo.A04) || !C24750yX.areEqual(this.A05, inspirationOverlayFundraiserInfo.A05) || this.A00 != inspirationOverlayFundraiserInfo.A00 || !C24750yX.areEqual(A01(), inspirationOverlayFundraiserInfo.A01()) || A00() != inspirationOverlayFundraiserInfo.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(A01(), (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03))) * 31) + this.A00);
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
        AbstractC44815L6u.A0y(parcel, this.A02, i);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
