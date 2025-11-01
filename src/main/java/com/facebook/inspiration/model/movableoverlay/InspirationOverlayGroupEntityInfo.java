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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationOverlayGroupEntityInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A07;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(52);
    public int A00;
    public int A01;
    public InspirationOverlayPosition A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x0091, TryCatch #0 {Exception -> 0x0091, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0030, B:14:0x003b, B:16:0x0043, B:17:0x004d, B:19:0x0055, B:20:0x005a, B:22:0x0062, B:23:0x006c, B:25:0x0074, B:26:0x0079, B:28:0x0081, B:8:0x0021), top: B:34:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -561815496:
                                if (!AbstractC44813L6s.A1R(strA0q)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                                    break;
                                }
                            case 3617006:
                                if (strA0q.equals("group_picture_url")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "groupPictureUrl");
                                    break;
                                }
                                break;
                            case 268850001:
                                if (strA0q.equals("group_privacy_type")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA0q.equals("group_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "groupId");
                                    break;
                                }
                                break;
                            case 838573290:
                                if (strA0q.equals("group_member_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1282307147:
                                if (strA0q.equals("group_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "groupName");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayGroupEntityInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayGroupEntityInfo(inspirationOverlayPositionA0M, strA04, strA042, strA043, hashSetA0x, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayGroupEntityInfo inspirationOverlayGroupEntityInfo = (InspirationOverlayGroupEntityInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "group_id", inspirationOverlayGroupEntityInfo.A03);
            int i = inspirationOverlayGroupEntityInfo.A00;
            c4mk.A16("group_member_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "group_name", inspirationOverlayGroupEntityInfo.A04);
            AbstractC39481nm.A0E(c4mk, "group_picture_url", inspirationOverlayGroupEntityInfo.A05);
            int i2 = inspirationOverlayGroupEntityInfo.A01;
            c4mk.A16("group_privacy_type");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayGroupEntityInfo.A00(), "overlay_position");
            c4mk.A0j();
        }
    }

    public InspirationOverlayGroupEntityInfo(InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, String str3, Set set, int i, int i2) {
        C2N6.A07(str, "groupId");
        this.A03 = str;
        this.A00 = i;
        C2N6.A07(str2, "groupName");
        this.A04 = str2;
        C2N6.A07(str3, "groupPictureUrl");
        this.A05 = str3;
        this.A01 = i2;
        this.A02 = inspirationOverlayPosition;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A06)) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = AbstractC44814L6t.A0L();
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayGroupEntityInfo) {
                InspirationOverlayGroupEntityInfo inspirationOverlayGroupEntityInfo = (InspirationOverlayGroupEntityInfo) obj;
                if (!C24750yX.areEqual(this.A03, inspirationOverlayGroupEntityInfo.A03) || this.A00 != inspirationOverlayGroupEntityInfo.A00 || !C24750yX.areEqual(this.A04, inspirationOverlayGroupEntityInfo.A04) || !C24750yX.areEqual(this.A05, inspirationOverlayGroupEntityInfo.A05) || this.A01 != inspirationOverlayGroupEntityInfo.A01 || !C24750yX.areEqual(A00(), inspirationOverlayGroupEntityInfo.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A03(this.A03) * 31) + this.A00)) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A01);
        AbstractC44815L6u.A0z(parcel, this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
