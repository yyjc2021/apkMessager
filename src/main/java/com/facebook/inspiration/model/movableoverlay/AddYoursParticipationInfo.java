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
import p000X.EnumC39391nP;
import p000X.Pic;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AddYoursParticipationInfo implements Parcelable {
    public static volatile Pic A0F;
    public static volatile InspirationOverlayPosition A0G;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(14);
    public int A00;
    public Pic A01;
    public InspirationOverlayPosition A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Set A0D;
    public boolean A0E;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002d A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0016, B:5:0x0020, B:6:0x002a, B:7:0x002d, B:11:0x003a, B:13:0x0042, B:14:0x0047, B:16:0x0050, B:17:0x0055, B:19:0x005d, B:20:0x0062, B:22:0x006a, B:23:0x006f, B:25:0x0077, B:26:0x0081, B:28:0x0087, B:29:0x0092, B:31:0x009a, B:32:0x009f, B:34:0x00a7, B:35:0x00ac, B:37:0x00b4, B:38:0x00ba, B:40:0x00c2, B:41:0x00c8, B:43:0x00d0, B:44:0x00d6, B:46:0x00de, B:47:0x00ee, B:49:0x00f6, B:50:0x00fc, B:52:0x0104, B:8:0x0030), top: B:58:0x0016 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            int iA1y = 0;
            String strA044 = null;
            boolean zA1S = false;
            String strA045 = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            String strA046 = null;
            Pic pic = null;
            String strA047 = null;
            String strA048 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA049 = "";
            String strA0410 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1949776802:
                                if (!strA0q.equals("entrypoint")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1853231955:
                                if (strA0q.equals("surface")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1735468805:
                                if (strA0q.equals("parent_story_post_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1204712160:
                                if (strA0q.equals("locale_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -798298666:
                                if (strA0q.equals("prompt_id")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "promptId");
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
                            case -305363718:
                                if (strA0q.equals("challenge_prompt_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -286295339:
                                if (strA0q.equals("gallery_target_date_for_goodwill")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 109780401:
                                if (strA0q.equals("style")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 123359812:
                                if (strA0q.equals("is_reels")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA0q.equals("group_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 581948724:
                                if (strA0q.equals("prompt_origination")) {
                                    pic = (Pic) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pic.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pic, "promptOrigination", hashSetA0x);
                                    break;
                                }
                                break;
                            case 864069880:
                                if (strA0q.equals("cta_clicked")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1634460456:
                                if (strA0q.equals("prompt_text")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0410, "promptText");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AddYoursParticipationInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AddYoursParticipationInfo(pic, inspirationOverlayPositionA0M, strA04, strA042, strA043, strA044, strA045, strA046, strA049, strA0410, strA047, strA048, hashSetA0x, iA1y, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AddYoursParticipationInfo addYoursParticipationInfo = (AddYoursParticipationInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "challenge_prompt_id", addYoursParticipationInfo.A03);
            AbstractC39481nm.A0E(c4mk, "cta_clicked", addYoursParticipationInfo.A04);
            AbstractC39481nm.A0E(c4mk, "entrypoint", addYoursParticipationInfo.A05);
            int i = addYoursParticipationInfo.A00;
            c4mk.A16("gallery_target_date_for_goodwill");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "group_id", addYoursParticipationInfo.A06);
            boolean z = addYoursParticipationInfo.A0E;
            c4mk.A16("is_reels");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "locale_id", addYoursParticipationInfo.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, addYoursParticipationInfo.A01(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "parent_story_post_id", addYoursParticipationInfo.A08);
            AbstractC39481nm.A0E(c4mk, "prompt_id", addYoursParticipationInfo.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, addYoursParticipationInfo.A00(), "prompt_origination");
            AbstractC39481nm.A0E(c4mk, "prompt_text", addYoursParticipationInfo.A0A);
            AbstractC39481nm.A0E(c4mk, "style", addYoursParticipationInfo.A0B);
            AbstractC39481nm.A0E(c4mk, "surface", addYoursParticipationInfo.A0C);
            c4mk.A0j();
        }
    }

    public AddYoursParticipationInfo(Pic pic, InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Set set, int i, boolean z) {
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A00 = i;
        this.A06 = str4;
        this.A0E = z;
        this.A07 = str5;
        this.A02 = inspirationOverlayPosition;
        this.A08 = str6;
        C2N6.A07(str7, "promptId");
        this.A09 = str7;
        this.A01 = pic;
        C2N6.A07(str8, "promptText");
        this.A0A = str8;
        this.A0B = str9;
        this.A0C = str10;
        this.A0D = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pic A00() {
        if (this.A0D.contains("promptOrigination")) {
            return this.A01;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = Pic.FB;
                }
            }
        }
        return A0F;
    }

    public InspirationOverlayPosition A01() {
        if (AbstractC44813L6s.A1S(this.A0D)) {
            return this.A02;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AddYoursParticipationInfo) {
                AddYoursParticipationInfo addYoursParticipationInfo = (AddYoursParticipationInfo) obj;
                if (!C24750yX.areEqual(this.A03, addYoursParticipationInfo.A03) || !C24750yX.areEqual(this.A04, addYoursParticipationInfo.A04) || !C24750yX.areEqual(this.A05, addYoursParticipationInfo.A05) || this.A00 != addYoursParticipationInfo.A00 || !C24750yX.areEqual(this.A06, addYoursParticipationInfo.A06) || this.A0E != addYoursParticipationInfo.A0E || !C24750yX.areEqual(this.A07, addYoursParticipationInfo.A07) || !C24750yX.areEqual(A01(), addYoursParticipationInfo.A01()) || !C24750yX.areEqual(this.A08, addYoursParticipationInfo.A08) || !C24750yX.areEqual(this.A09, addYoursParticipationInfo.A09) || A00() != addYoursParticipationInfo.A00() || !C24750yX.areEqual(this.A0A, addYoursParticipationInfo.A0A) || !C24750yX.areEqual(this.A0B, addYoursParticipationInfo.A0B) || !C24750yX.areEqual(this.A0C, addYoursParticipationInfo.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, (C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(A01(), C2N6.A04(this.A07, C2N6.A02(C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03))) * 31) + this.A00), this.A0E))))) * 31) + AbstractC165647oU.A08(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A10(parcel, this.A07);
        AbstractC44815L6u.A0y(parcel, this.A02, i);
        C18P.A10(parcel, this.A08);
        parcel.writeString(this.A09);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0D);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
