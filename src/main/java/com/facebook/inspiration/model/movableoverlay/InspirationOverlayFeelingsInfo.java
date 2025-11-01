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
public final class InspirationOverlayFeelingsInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A08;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(49);
    public InspirationOverlayPosition A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00b4, TryCatch #0 {Exception -> 0x00b4, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002c, B:13:0x0035, B:14:0x0040, B:16:0x0048, B:17:0x0052, B:19:0x005a, B:20:0x0064, B:22:0x006a, B:23:0x0075, B:25:0x007d, B:26:0x0087, B:28:0x0090, B:29:0x009b, B:31:0x00a3, B:8:0x0022), top: B:37:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            String strA046 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1902891955:
                                if (!strA0q.equals("verb_text")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "verbText");
                                    break;
                                }
                            case -1489595877:
                                if (strA0q.equals("object_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "objectId");
                                    break;
                                }
                                break;
                            case -1277195731:
                                if (strA0q.equals("object_text")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "objectText");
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
                            case 1139962748:
                                if (strA0q.equals("bubble_position")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "bubblePosition");
                                    break;
                                }
                                break;
                            case 1404348147:
                                if (strA0q.equals("taggable_activity_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "taggableActivityId");
                                    break;
                                }
                                break;
                            case 1638774433:
                                if (strA0q.equals("icon_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "iconId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayFeelingsInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayFeelingsInfo(inspirationOverlayPositionA0M, strA04, strA042, strA043, strA044, strA045, strA046, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayFeelingsInfo inspirationOverlayFeelingsInfo = (InspirationOverlayFeelingsInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "bubble_position", inspirationOverlayFeelingsInfo.A01);
            AbstractC39481nm.A0E(c4mk, "icon_id", inspirationOverlayFeelingsInfo.A02);
            AbstractC39481nm.A0E(c4mk, "object_id", inspirationOverlayFeelingsInfo.A03);
            AbstractC39481nm.A0E(c4mk, "object_text", inspirationOverlayFeelingsInfo.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayFeelingsInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "taggable_activity_id", inspirationOverlayFeelingsInfo.A05);
            AbstractC39481nm.A0E(c4mk, "verb_text", inspirationOverlayFeelingsInfo.A06);
            c4mk.A0j();
        }
    }

    public InspirationOverlayFeelingsInfo(InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, String str3, String str4, String str5, String str6, Set set) {
        C2N6.A07(str, "bubblePosition");
        this.A01 = str;
        C2N6.A07(str2, "iconId");
        this.A02 = str2;
        C2N6.A07(str3, "objectId");
        this.A03 = str3;
        C2N6.A07(str4, "objectText");
        this.A04 = str4;
        this.A00 = inspirationOverlayPosition;
        C2N6.A07(str5, "taggableActivityId");
        this.A05 = str5;
        C2N6.A07(str6, "verbText");
        this.A06 = str6;
        this.A07 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A07)) {
            return this.A00;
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
            if (obj instanceof InspirationOverlayFeelingsInfo) {
                InspirationOverlayFeelingsInfo inspirationOverlayFeelingsInfo = (InspirationOverlayFeelingsInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationOverlayFeelingsInfo.A01) || !C24750yX.areEqual(this.A02, inspirationOverlayFeelingsInfo.A02) || !C24750yX.areEqual(this.A03, inspirationOverlayFeelingsInfo.A03) || !C24750yX.areEqual(this.A04, inspirationOverlayFeelingsInfo.A04) || !C24750yX.areEqual(A00(), inspirationOverlayFeelingsInfo.A00()) || !C24750yX.areEqual(this.A05, inspirationOverlayFeelingsInfo.A05) || !C24750yX.areEqual(this.A06, inspirationOverlayFeelingsInfo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        AbstractC44815L6u.A0z(parcel, this.A00, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
