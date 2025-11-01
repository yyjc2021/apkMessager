package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.PhX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationTagStickerOverlayInfo implements Parcelable {
    public static volatile PhX A07;
    public static volatile InspirationOverlayPosition A08;
    public static volatile String A09;
    public static final Parcelable.Creator CREATOR = new C54145QqH(78);
    public PhX A00;
    public InspirationOverlayPosition A01;
    public InspirationTimedElementParams A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00a7, TryCatch #0 {Exception -> 0x00a7, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:29:0x009c, B:14:0x0040, B:16:0x0049, B:17:0x0054, B:19:0x005a, B:20:0x0064, B:22:0x006d, B:23:0x0078, B:25:0x0080, B:26:0x0089, B:28:0x0092, B:8:0x0021), top: B:35:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            InspirationTimedElementParams inspirationTimedElementParams = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            PhX phX = null;
            String strA04 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2030994180:
                                if (strA1q.equals("sticker_type")) {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    str = "stickerType";
                                    C2N6.A07(phX, "stickerType");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -763807553:
                                if (!strA1q.equals("tag_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "tagType");
                                    break;
                                }
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA1q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    str = "overlayPosition";
                                    C2N6.A07(inspirationOverlayPositionA0M, "overlayPosition");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -151588877:
                                if (strA1q.equals("tag_f_b_i_d")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "tagFBID");
                                    break;
                                }
                                break;
                            case 591854694:
                                if (strA1q.equals("inspiration_timed_element_params")) {
                                    inspirationTimedElementParams = (InspirationTimedElementParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTimedElementParams.class);
                                    break;
                                }
                                break;
                            case 818015958:
                                if (strA1q.equals("tag_creation_source")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "tagCreationSource";
                                    C2N6.A07(strA04, "tagCreationSource");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTagStickerOverlayInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTagStickerOverlayInfo(phX, inspirationOverlayPositionA0M, inspirationTimedElementParams, strA04, strA042, strA043, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTagStickerOverlayInfo inspirationTagStickerOverlayInfo = (InspirationTagStickerOverlayInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTagStickerOverlayInfo.A02, "inspiration_timed_element_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTagStickerOverlayInfo.A01(), "overlay_position");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTagStickerOverlayInfo.A00(), "sticker_type");
            AbstractC39481nm.A0E(c4mk, "tag_creation_source", inspirationTagStickerOverlayInfo.A02());
            AbstractC39481nm.A0E(c4mk, "tag_f_b_i_d", inspirationTagStickerOverlayInfo.A04);
            AbstractC39481nm.A0E(c4mk, "tag_type", inspirationTagStickerOverlayInfo.A05);
            c4mk.A0j();
        }
    }

    public InspirationTagStickerOverlayInfo(PhX phX, InspirationOverlayPosition inspirationOverlayPosition, InspirationTimedElementParams inspirationTimedElementParams, String str, String str2, String str3, Set set) {
        this.A02 = inspirationTimedElementParams;
        this.A01 = inspirationOverlayPosition;
        this.A00 = phX;
        this.A03 = str;
        C2N6.A07(str2, "tagFBID");
        this.A04 = str2;
        C2N6.A07(str3, "tagType");
        this.A05 = str3;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A06.contains("stickerType")) {
            return this.A00;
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
            return this.A01;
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

    public String A02() {
        if (this.A06.contains("tagCreationSource")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = "STICKER_TAG";
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTagStickerOverlayInfo) {
                InspirationTagStickerOverlayInfo inspirationTagStickerOverlayInfo = (InspirationTagStickerOverlayInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationTagStickerOverlayInfo.A02) || !C24750yX.areEqual(A01(), inspirationTagStickerOverlayInfo.A01()) || A00() != inspirationTagStickerOverlayInfo.A00() || !C24750yX.areEqual(A02(), inspirationTagStickerOverlayInfo.A02()) || !C24750yX.areEqual(this.A04, inspirationTagStickerOverlayInfo.A04) || !C24750yX.areEqual(this.A05, inspirationTagStickerOverlayInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(A02(), (C2N6.A04(A01(), C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationTimedElementParams inspirationTimedElementParams = this.A02;
        if (inspirationTimedElementParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationTimedElementParams.writeToParcel(parcel, i);
        }
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
