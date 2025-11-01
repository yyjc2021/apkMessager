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
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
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
public final class InspirationOverlayAvatarStickerInfo implements Parcelable {
    public static volatile PhX A05;
    public static volatile InspirationOverlayPosition A06;
    public static final Parcelable.Creator CREATOR = new C54145QqH(42);
    public PhX A00;
    public InspirationOverlayPosition A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x007a, TryCatch #0 {Exception -> 0x007a, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003f, B:16:0x0048, B:17:0x004d, B:19:0x0053, B:20:0x005e, B:22:0x006a, B:8:0x001f), top: B:28:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            PhX phX = null;
            String strA04 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2030994180:
                                if (!strA1q.equals("sticker_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(phX, "stickerType", hashSetA0x);
                                    break;
                                }
                            case -881241120:
                                if (strA1q.equals("tag_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA1q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                                    break;
                                }
                                break;
                            case 858994456:
                                if (strA1q.equals(AbstractC93724aA.A00(65))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "avatarStickerTemplateId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayAvatarStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayAvatarStickerInfo(phX, inspirationOverlayPositionA0M, strA042, strA04, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayAvatarStickerInfo inspirationOverlayAvatarStickerInfo = (InspirationOverlayAvatarStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(65), inspirationOverlayAvatarStickerInfo.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayAvatarStickerInfo.A01(), "overlay_position");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayAvatarStickerInfo.A00(), "sticker_type");
            AbstractC39481nm.A0E(c4mk, "tag_id", inspirationOverlayAvatarStickerInfo.A03);
            c4mk.A0j();
        }
    }

    public InspirationOverlayAvatarStickerInfo(PhX phX, InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, Set set) {
        C2N6.A07(str, "avatarStickerTemplateId");
        this.A02 = str;
        this.A01 = inspirationOverlayPosition;
        this.A00 = phX;
        this.A03 = str2;
        this.A04 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A04.contains("stickerType")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = PhX.A17;
                }
            }
        }
        return A05;
    }

    public InspirationOverlayPosition A01() {
        if (AbstractC44813L6s.A1S(this.A04)) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = AbstractC44814L6t.A0L();
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayAvatarStickerInfo) {
                InspirationOverlayAvatarStickerInfo inspirationOverlayAvatarStickerInfo = (InspirationOverlayAvatarStickerInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationOverlayAvatarStickerInfo.A02) || !C24750yX.areEqual(A01(), inspirationOverlayAvatarStickerInfo.A01()) || A00() != inspirationOverlayAvatarStickerInfo.A00() || !C24750yX.areEqual(this.A03, inspirationOverlayAvatarStickerInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (C2N6.A04(A01(), C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
