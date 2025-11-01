package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.uicontrib.datepicker.Date;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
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
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.EnumC52234Pgx;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class LifeEventAttachmentData implements Parcelable {
    public static volatile EnumC52234Pgx A0L;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(31);
    public EnumC52234Pgx A00;
    public Date A01;
    public Date A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003e A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:3:0x0027, B:5:0x0031, B:6:0x003b, B:7:0x003e, B:11:0x004b, B:13:0x0053, B:14:0x005c, B:16:0x0064, B:17:0x0069, B:19:0x0071, B:20:0x0076, B:22:0x007e, B:23:0x0088, B:25:0x0090, B:26:0x009a, B:28:0x00a2, B:29:0x00a7, B:31:0x00af, B:32:0x00b4, B:34:0x00bc, B:35:0x00c1, B:37:0x00c9, B:38:0x00cf, B:40:0x00d7, B:41:0x00e2, B:43:0x00ea, B:44:0x00fc, B:46:0x0104, B:47:0x010a, B:49:0x0112, B:50:0x0118, B:52:0x0120, B:53:0x0126, B:55:0x012e, B:56:0x0134, B:58:0x013c, B:59:0x0142, B:61:0x014a, B:62:0x0150, B:64:0x0158, B:65:0x0163, B:67:0x016b, B:68:0x0175, B:70:0x017d, B:8:0x0041), top: B:76:0x0027 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Date date = null;
            String strA042 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            String strA043 = null;
            String strA044 = null;
            EnumC52234Pgx enumC52234Pgx = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            Date date2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA048 = "";
            String strA049 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1573629589:
                                if (!strA0q.equals("start_date")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    date2 = (Date) AbstractC39481nm.A03(abstractC78133k5, c4mv, Date.class);
                                    break;
                                }
                            case -1544349329:
                                if (strA0q.equals("should_update_relationship_status")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1366308003:
                                if (strA0q.equals("is_employee_current")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -887371344:
                                if (strA0q.equals("relationship_tagged_user_ids")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "relationshipTaggedUserIds");
                                    break;
                                }
                                break;
                            case -675576973:
                                if (strA0q.equals("remote_fb_media_ids")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "remoteFbMediaIds");
                                    break;
                                }
                                break;
                            case -391368613:
                                if (strA0q.equals("has_entity_photo")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 135459270:
                                if (strA0q.equals("school_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 199101243:
                                if (strA0q.equals("has_location_entity_photo")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 208317186:
                                if (strA0q.equals("should_publish_to_news_feed")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 308121520:
                                if (strA0q.equals("life_event_title")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "lifeEventTitle");
                                    break;
                                }
                                break;
                            case 425596642:
                                if (strA0q.equals("life_event_type")) {
                                    enumC52234Pgx = (EnumC52234Pgx) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52234Pgx.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52234Pgx, "lifeEventType", hashSetA0x);
                                    break;
                                }
                                break;
                            case 547196756:
                                if (strA0q.equals("life_event_description")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 552319461:
                                if (strA0q.equals("location_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 693626241:
                                if (strA0q.equals("life_event_sub_type")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 914089036:
                                if (strA0q.equals("employee_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1327691045:
                                if (strA0q.equals("school_type")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1479042980:
                                if (strA0q.equals("is_graduated")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1638774433:
                                if (strA0q.equals("icon_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "iconId");
                                    break;
                                }
                                break;
                            case 1725067410:
                                if (strA0q.equals("end_date")) {
                                    date = (Date) AbstractC39481nm.A03(abstractC78133k5, c4mv, Date.class);
                                    break;
                                }
                                break;
                            case 2080417808:
                                if (strA0q.equals("experience_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, LifeEventAttachmentData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            LifeEventAttachmentData lifeEventAttachmentData = new LifeEventAttachmentData();
            lifeEventAttachmentData.A05 = strA04;
            lifeEventAttachmentData.A01 = date;
            lifeEventAttachmentData.A06 = strA042;
            lifeEventAttachmentData.A0F = zA1S;
            lifeEventAttachmentData.A0G = zA1S2;
            C2N6.A07(strA048, "iconId");
            lifeEventAttachmentData.A07 = strA048;
            lifeEventAttachmentData.A0H = zA1S3;
            lifeEventAttachmentData.A0I = zA1S4;
            lifeEventAttachmentData.A08 = strA043;
            lifeEventAttachmentData.A09 = strA044;
            C2N6.A07(strA049, "lifeEventTitle");
            lifeEventAttachmentData.A0A = strA049;
            lifeEventAttachmentData.A00 = enumC52234Pgx;
            lifeEventAttachmentData.A0B = strA045;
            C2N6.A07(immutableListM410of, "relationshipTaggedUserIds");
            lifeEventAttachmentData.A03 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "remoteFbMediaIds");
            lifeEventAttachmentData.A04 = immutableListM410of2;
            lifeEventAttachmentData.A0C = strA046;
            lifeEventAttachmentData.A0D = strA047;
            lifeEventAttachmentData.A0J = zA1S5;
            lifeEventAttachmentData.A0K = zA1S6;
            lifeEventAttachmentData.A02 = date2;
            lifeEventAttachmentData.A0E = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return lifeEventAttachmentData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            LifeEventAttachmentData lifeEventAttachmentData = (LifeEventAttachmentData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "employee_id", lifeEventAttachmentData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, lifeEventAttachmentData.A01, "end_date");
            AbstractC39481nm.A0E(c4mk, "experience_id", lifeEventAttachmentData.A06);
            boolean z = lifeEventAttachmentData.A0F;
            c4mk.A16("has_entity_photo");
            c4mk.A1D(z);
            boolean z2 = lifeEventAttachmentData.A0G;
            c4mk.A16("has_location_entity_photo");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "icon_id", lifeEventAttachmentData.A07);
            boolean z3 = lifeEventAttachmentData.A0H;
            c4mk.A16("is_employee_current");
            c4mk.A1D(z3);
            boolean z4 = lifeEventAttachmentData.A0I;
            c4mk.A16("is_graduated");
            c4mk.A1D(z4);
            AbstractC39481nm.A0E(c4mk, "life_event_description", lifeEventAttachmentData.A08);
            AbstractC39481nm.A0E(c4mk, "life_event_sub_type", lifeEventAttachmentData.A09);
            AbstractC39481nm.A0E(c4mk, "life_event_title", lifeEventAttachmentData.A0A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, lifeEventAttachmentData.A00(), "life_event_type");
            AbstractC39481nm.A0E(c4mk, "location_id", lifeEventAttachmentData.A0B);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "relationship_tagged_user_ids", lifeEventAttachmentData.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "remote_fb_media_ids", lifeEventAttachmentData.A04);
            AbstractC39481nm.A0E(c4mk, "school_id", lifeEventAttachmentData.A0C);
            AbstractC39481nm.A0E(c4mk, "school_type", lifeEventAttachmentData.A0D);
            boolean z5 = lifeEventAttachmentData.A0J;
            c4mk.A16("should_publish_to_news_feed");
            c4mk.A1D(z5);
            boolean z6 = lifeEventAttachmentData.A0K;
            c4mk.A16("should_update_relationship_status");
            c4mk.A1D(z6);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, lifeEventAttachmentData.A02, "start_date");
            c4mk.A0j();
        }
    }

    public EnumC52234Pgx A00() {
        if (this.A0E.contains("lifeEventType")) {
            return this.A00;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = EnumC52234Pgx.OTHER;
                }
            }
        }
        return A0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LifeEventAttachmentData) {
                LifeEventAttachmentData lifeEventAttachmentData = (LifeEventAttachmentData) obj;
                if (!C24750yX.areEqual(this.A05, lifeEventAttachmentData.A05) || !C24750yX.areEqual(this.A01, lifeEventAttachmentData.A01) || !C24750yX.areEqual(this.A06, lifeEventAttachmentData.A06) || this.A0F != lifeEventAttachmentData.A0F || this.A0G != lifeEventAttachmentData.A0G || !C24750yX.areEqual(this.A07, lifeEventAttachmentData.A07) || this.A0H != lifeEventAttachmentData.A0H || this.A0I != lifeEventAttachmentData.A0I || !C24750yX.areEqual(this.A08, lifeEventAttachmentData.A08) || !C24750yX.areEqual(this.A09, lifeEventAttachmentData.A09) || !C24750yX.areEqual(this.A0A, lifeEventAttachmentData.A0A) || A00() != lifeEventAttachmentData.A00() || !C24750yX.areEqual(this.A0B, lifeEventAttachmentData.A0B) || !C24750yX.areEqual(this.A03, lifeEventAttachmentData.A03) || !C24750yX.areEqual(this.A04, lifeEventAttachmentData.A04) || !C24750yX.areEqual(this.A0C, lifeEventAttachmentData.A0C) || !C24750yX.areEqual(this.A0D, lifeEventAttachmentData.A0D) || this.A0J != lifeEventAttachmentData.A0J || this.A0K != lifeEventAttachmentData.A0K || !C24750yX.areEqual(this.A02, lifeEventAttachmentData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A0B, (C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A03(this.A05))), this.A0F), this.A0G)), this.A0H), this.A0I)))) * 31) + AbstractC165647oU.A08(A00())))))), this.A0J), this.A0K));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        Date date = this.A01;
        if (date == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            date.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A0B);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        Date date2 = this.A02;
        if (date2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            date2.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
