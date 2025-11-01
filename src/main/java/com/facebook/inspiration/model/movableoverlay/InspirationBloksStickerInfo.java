package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationBloksStickerInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A0B;
    public static volatile InspirationOverlayPosition A0C;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(22);
    public float A00;
    public InspirationOverlayPosition A01;
    public InspirationOverlayPosition A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:3:0x0012, B:5:0x001a, B:6:0x0022, B:7:0x0025, B:11:0x0032, B:13:0x003a, B:14:0x003f, B:16:0x0047, B:17:0x0051, B:19:0x0059, B:20:0x0063, B:22:0x006b, B:23:0x0075, B:25:0x007d, B:26:0x0088, B:28:0x0090, B:29:0x009a, B:31:0x00a2, B:32:0x00ad, B:34:0x00b3, B:35:0x00bf, B:37:0x00c7, B:38:0x00cd, B:40:0x00d9, B:8:0x0028), top: B:46:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            boolean zA1S = false;
            float fA1e = 0.0f;
            InspirationOverlayPosition inspirationOverlayPositionA0M2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1712611956:
                                if (!strA0q.equals(ECE.A00(34))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, ECE.A00(19));
                                    break;
                                }
                            case -911257794:
                                if (strA0q.equals("sponsorship_label_height_percentage")) {
                                    fA1e = abstractC78133k5.A1e();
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
                            case 390721939:
                                if (strA0q.equals("bloks_sticker_style_string")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "bloksStickerStyleString");
                                    break;
                                }
                                break;
                            case 846374661:
                                if (strA0q.equals("image_asset_ids")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "imageAssetIds");
                                    break;
                                }
                                break;
                            case 1160925402:
                                if (strA0q.equals("sticker_asset_position")) {
                                    inspirationOverlayPositionA0M2 = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M2, "stickerAssetPosition", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1374225475:
                                if (strA0q.equals("brand_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "brandName");
                                    break;
                                }
                                break;
                            case 1376653744:
                                if (strA0q.equals("parent_comment_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "parentCommentId");
                                    break;
                                }
                                break;
                            case 1933093926:
                                if (strA0q.equals("bloks_version")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "bloksVersion");
                                    break;
                                }
                                break;
                            case 1959446805:
                                if (strA0q.equals("should_show_sponsorship_label")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationBloksStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationBloksStickerInfo(inspirationOverlayPositionA0M, inspirationOverlayPositionA0M2, immutableListM410of, strA04, strA042, strA043, strA044, strA045, hashSetA0x, fA1e, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationBloksStickerInfo inspirationBloksStickerInfo = (InspirationBloksStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "bloks_sticker_style_string", inspirationBloksStickerInfo.A04);
            AbstractC39481nm.A0E(c4mk, "bloks_version", inspirationBloksStickerInfo.A05);
            AbstractC39481nm.A0E(c4mk, "brand_name", inspirationBloksStickerInfo.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "image_asset_ids", inspirationBloksStickerInfo.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBloksStickerInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "parent_comment_id", inspirationBloksStickerInfo.A07);
            boolean z = inspirationBloksStickerInfo.A0A;
            c4mk.A16("should_show_sponsorship_label");
            c4mk.A1D(z);
            float f = inspirationBloksStickerInfo.A00;
            c4mk.A16("sponsorship_label_height_percentage");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, ECE.A00(34), inspirationBloksStickerInfo.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBloksStickerInfo.A01(), "sticker_asset_position");
            c4mk.A0j();
        }
    }

    public InspirationBloksStickerInfo(InspirationOverlayPosition inspirationOverlayPosition, InspirationOverlayPosition inspirationOverlayPosition2, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, Set set, float f, boolean z) {
        C2N6.A07(str, "bloksStickerStyleString");
        this.A04 = str;
        C2N6.A07(str2, "bloksVersion");
        this.A05 = str2;
        C2N6.A07(str3, "brandName");
        this.A06 = str3;
        C2N6.A07(immutableList, "imageAssetIds");
        this.A03 = immutableList;
        this.A01 = inspirationOverlayPosition;
        C2N6.A07(str4, "parentCommentId");
        this.A07 = str4;
        this.A0A = z;
        this.A00 = f;
        C2N6.A07(str5, ECE.A00(19));
        this.A08 = str5;
        this.A02 = inspirationOverlayPosition2;
        this.A09 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A09)) {
            return this.A01;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0B;
    }

    public InspirationOverlayPosition A01() {
        if (this.A09.contains("stickerAssetPosition")) {
            return this.A02;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationBloksStickerInfo) {
                InspirationBloksStickerInfo inspirationBloksStickerInfo = (InspirationBloksStickerInfo) obj;
                if (!C24750yX.areEqual(this.A04, inspirationBloksStickerInfo.A04) || !C24750yX.areEqual(this.A05, inspirationBloksStickerInfo.A05) || !C24750yX.areEqual(this.A06, inspirationBloksStickerInfo.A06) || !C24750yX.areEqual(this.A03, inspirationBloksStickerInfo.A03) || !C24750yX.areEqual(A00(), inspirationBloksStickerInfo.A00()) || !C24750yX.areEqual(this.A07, inspirationBloksStickerInfo.A07) || this.A0A != inspirationBloksStickerInfo.A0A || this.A00 != inspirationBloksStickerInfo.A00 || !C24750yX.areEqual(this.A08, inspirationBloksStickerInfo.A08) || !C24750yX.areEqual(A01(), inspirationBloksStickerInfo.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A04(this.A08, AbstractC36440HSv.A05(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A03(this.A04)))))), this.A0A), this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A08);
        AbstractC44815L6u.A0y(parcel, this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
