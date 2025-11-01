package com.facebook.pages.app.composer.activity.xytag.model;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC46616MHy;
import p000X.L8J;
import p000X.MJ4;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class TagItem implements Parcelable {
    public static volatile MJ4 A0D;
    public static final Parcelable.Creator CREATOR = L8J.A00(31);
    public int A00;
    public MJ4 A01;
    public EnumC46616MHy A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Set A0A;
    public boolean A0B;
    public boolean A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0028 A[Catch: Exception -> 0x012b, TryCatch #0 {Exception -> 0x012b, blocks: (B:3:0x0011, B:5:0x001b, B:6:0x0025, B:7:0x0028, B:11:0x0035, B:13:0x003d, B:14:0x0042, B:16:0x004a, B:17:0x0055, B:19:0x005d, B:20:0x0062, B:22:0x006a, B:23:0x006f, B:25:0x0077, B:26:0x007c, B:28:0x0084, B:29:0x0089, B:31:0x0091, B:32:0x0096, B:34:0x009e, B:35:0x00a3, B:37:0x00ac, B:38:0x00bf, B:40:0x00c7, B:41:0x00d2, B:43:0x00db, B:44:0x00e7, B:46:0x00ef, B:8:0x002b), top: B:52:0x0011 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            Boolean bool = null;
            String strA042 = null;
            int iA1y = 0;
            String strA043 = null;
            EnumC46616MHy enumC46616MHy = null;
            MJ4 mj4 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            String strA044 = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1724546052:
                                if (!strA1q.equals("description")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1512716424:
                                if (strA1q.equals("tag_platform")) {
                                    enumC46616MHy = (EnumC46616MHy) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC46616MHy.class);
                                    break;
                                }
                                break;
                            case -877823864:
                                if (strA1q.equals("image_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "imageUri");
                                    break;
                                }
                                break;
                            case -763807553:
                                if (strA1q.equals("tag_type")) {
                                    mj4 = (MJ4) AbstractC39481nm.A03(abstractC78133k5, c4mv, MJ4.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(mj4, "tagType", hashSetA0x);
                                    break;
                                }
                                break;
                            case -743169470:
                                if (strA1q.equals("is_product_on_sale")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -321043326:
                                if (strA1q.equals("product_launch_date_time")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 5363158:
                                if (strA1q.equals("product_sale_price_label")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 379784222:
                                if (strA1q.equals("product_full_price_label")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1565553213:
                                if (strA1q.equals("is_verified")) {
                                    bool = (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
                                    break;
                                }
                                break;
                            case 1734464660:
                                if (strA1q.equals("is_drop_product")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TagItem.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            TagItem tagItem = new TagItem();
            tagItem.A04 = strA04;
            C2N6.A07(strA0z, "id");
            tagItem.A05 = strA0z;
            C2N6.A07(strA044, "imageUri");
            tagItem.A06 = strA044;
            tagItem.A0B = zA1S;
            tagItem.A0C = zA1S2;
            tagItem.A03 = bool;
            C2N6.A07(strA0z2, "name");
            tagItem.A07 = strA0z2;
            tagItem.A08 = strA042;
            tagItem.A00 = iA1y;
            tagItem.A09 = strA043;
            tagItem.A02 = enumC46616MHy;
            tagItem.A01 = mj4;
            tagItem.A0A = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return tagItem;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TagItem tagItem = (TagItem) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "description", tagItem.A04);
            AbstractC39481nm.A0E(c4mk, "id", tagItem.A05);
            AbstractC39481nm.A0E(c4mk, "image_uri", tagItem.A06);
            boolean z = tagItem.A0B;
            c4mk.A16("is_drop_product");
            c4mk.A1D(z);
            boolean z2 = tagItem.A0C;
            c4mk.A16("is_product_on_sale");
            c4mk.A1D(z2);
            AbstractC39481nm.A09(c4mk, tagItem.A03, "is_verified");
            AbstractC39481nm.A0E(c4mk, "name", tagItem.A07);
            AbstractC39481nm.A0E(c4mk, "product_full_price_label", tagItem.A08);
            int i = tagItem.A00;
            c4mk.A16("product_launch_date_time");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "product_sale_price_label", tagItem.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, tagItem.A02, "tag_platform");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, tagItem.A00(), "tag_type");
            c4mk.A0j();
        }
    }

    public MJ4 A00() {
        if (this.A0A.contains("tagType")) {
            return this.A01;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = MJ4.A04;
                }
            }
        }
        return A0D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TagItem) {
                TagItem tagItem = (TagItem) obj;
                if (!C24750yX.areEqual(this.A04, tagItem.A04) || !C24750yX.areEqual(this.A05, tagItem.A05) || !C24750yX.areEqual(this.A06, tagItem.A06) || this.A0B != tagItem.A0B || this.A0C != tagItem.A0C || !C24750yX.areEqual(this.A03, tagItem.A03) || !C24750yX.areEqual(this.A07, tagItem.A07) || !C24750yX.areEqual(this.A08, tagItem.A08) || this.A00 != tagItem.A00 || !C24750yX.areEqual(this.A09, tagItem.A09) || this.A02 != tagItem.A02 || A00() != tagItem.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A03(this.A04))), this.A0B), this.A0C)))) * 31) + this.A00) * 31) + AbstractC165647oU.A08(this.A02);
        return (iA04 * 31) + ECJ.A01(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A03);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A09);
        C18P.A0x(parcel, this.A02);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
