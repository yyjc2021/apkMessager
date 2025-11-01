package com.facebook.stories.model;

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
import p000X.AbstractC22351AkC;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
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
import p000X.C51248OoS;
import p000X.ECE;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC121675o9;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AudienceControlData implements Parcelable {
    public static volatile EnumC121675o9 A0O;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(37);
    public int A00;
    public int A01;
    public int A02;
    public EnumC121675o9 A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Set A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003c A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:3:0x0025, B:5:0x002f, B:6:0x0039, B:7:0x003c, B:11:0x0049, B:13:0x0051, B:14:0x0056, B:16:0x005e, B:17:0x0063, B:19:0x006b, B:20:0x0070, B:22:0x0078, B:23:0x007d, B:25:0x0089, B:26:0x0090, B:28:0x0098, B:29:0x009d, B:31:0x00a5, B:32:0x00aa, B:34:0x00b2, B:35:0x00b7, B:37:0x00c3, B:38:0x00c9, B:40:0x00d1, B:41:0x00d7, B:43:0x00e3, B:44:0x00e9, B:46:0x00f1, B:47:0x00f7, B:49:0x00ff, B:50:0x0105, B:52:0x010d, B:53:0x0115, B:55:0x011d, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x013d, B:62:0x0151, B:64:0x0159, B:65:0x015f, B:67:0x0167, B:68:0x016d, B:70:0x0175, B:71:0x017b, B:73:0x0183, B:74:0x0189, B:76:0x0191, B:77:0x0197, B:79:0x01a3, B:8:0x003f), top: B:85:0x0025 }] */
        /* JADX WARN: Type inference failed for: r13v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r13;
            EnumC39391nP enumC39391nPA00;
            Integer numA0l = null;
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            EnumC121675o9 enumC121675o9 = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            Integer numA0l2 = null;
            String strA046 = null;
            String strA047 = null;
            int iA1y = 0;
            String strA048 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            int iA1y2 = 0;
            int iA1y3 = 0;
            String strA0z = "";
            do {
                try {
                    r13 = abstractC78133k5;
                    if (r13.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(r13);
                        switch (strA0q.hashCode()) {
                            case -2015362923:
                                if (!strA0q.equals(AbstractC22351AkC.A00(11))) {
                                    r13.A2B();
                                    break;
                                } else {
                                    iA1y2 = r13.A1y();
                                    break;
                                }
                            case -1829945575:
                                if (strA0q.equals("is_viewer_following")) {
                                    zA1S7 = r13.A1S();
                                    break;
                                }
                                break;
                            case -1292112403:
                                if (strA0q.equals("can_viewer_post_to_bucket")) {
                                    zA1S = r13.A1S();
                                    break;
                                }
                                break;
                            case -1249512767:
                                if (strA0q.equals("gender")) {
                                    iA1y3 = r13.A1y();
                                    break;
                                }
                                break;
                            case -1187543406:
                                if (strA0q.equals("is_secret_crush_matched_on_dating")) {
                                    zA1S4 = r13.A1S();
                                    break;
                                }
                                break;
                            case -885080954:
                                if (strA0q.equals("mailbox_id")) {
                                    strA044 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case -617021961:
                                if (strA0q.equals(AbstractC93724aA.A00(14))) {
                                    enumC121675o9 = (EnumC121675o9) AbstractC39481nm.A03(r13, c4mv, EnumC121675o9.class);
                                    hashSetA0x = AbstractC22362AkN.A13("friendshipStatus", hashSetA0x);
                                    break;
                                }
                                break;
                            case -160985414:
                                if (strA0q.equals("first_name")) {
                                    strA042 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(r13, "id");
                                    break;
                                }
                                break;
                            case 96511:
                                if (strA0q.equals("age")) {
                                    numA0l = AbstractC50866Og1.A0l(r13, c4mv);
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA046 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 178029014:
                                if (strA0q.equals("profile_uri")) {
                                    strA047 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 421072629:
                                if (strA0q.equals(ECE.A00(32))) {
                                    strA045 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 601012448:
                                if (strA0q.equals("dating_account_type")) {
                                    strA04 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 797854486:
                                if (strA0q.equals(ECE.A00(30))) {
                                    zA1S8 = r13.A1S();
                                    break;
                                }
                                break;
                            case 885941787:
                                if (strA0q.equals("is_matched_on_dating")) {
                                    zA1S2 = r13.A1S();
                                    break;
                                }
                                break;
                            case 895256511:
                                if (strA0q.equals("is_shoppable")) {
                                    zA1S5 = r13.A1S();
                                    break;
                                }
                                break;
                            case 978111542:
                                if (strA0q.equals("ranking")) {
                                    iA1y = r13.A1y();
                                    break;
                                }
                                break;
                            case 1565282554:
                                if (strA0q.equals(AbstractC93724aA.A00(419))) {
                                    numA0l2 = AbstractC50866Og1.A0l(r13, c4mv);
                                    break;
                                }
                                break;
                            case 1565553213:
                                if (strA0q.equals("is_verified")) {
                                    zA1S6 = r13.A1S();
                                    break;
                                }
                                break;
                            case 1565793390:
                                if (strA0q.equals("short_name")) {
                                    strA048 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 2013122196:
                                if (strA0q.equals("last_name")) {
                                    strA043 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 2082125956:
                                if (strA0q.equals("is_page")) {
                                    zA1S3 = r13.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r13);
                    r13 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r13, AudienceControlData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r13);
            AudienceControlData audienceControlData = new AudienceControlData();
            audienceControlData.A04 = numA0l;
            audienceControlData.A00 = iA1y2;
            audienceControlData.A0G = zA1S;
            audienceControlData.A06 = strA04;
            audienceControlData.A07 = strA042;
            audienceControlData.A03 = enumC121675o9;
            audienceControlData.A01 = iA1y3;
            ECF.A1W(strA0z);
            audienceControlData.A08 = strA0z;
            audienceControlData.A0H = zA1S2;
            audienceControlData.A0I = zA1S3;
            audienceControlData.A0J = zA1S4;
            audienceControlData.A0K = zA1S5;
            audienceControlData.A0L = zA1S6;
            audienceControlData.A0M = zA1S7;
            audienceControlData.A0N = zA1S8;
            audienceControlData.A09 = strA043;
            audienceControlData.A0A = strA044;
            audienceControlData.A0B = strA045;
            audienceControlData.A05 = numA0l2;
            audienceControlData.A0C = strA046;
            audienceControlData.A0D = strA047;
            audienceControlData.A02 = iA1y;
            audienceControlData.A0E = strA048;
            audienceControlData.A0F = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return audienceControlData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AudienceControlData audienceControlData = (AudienceControlData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, audienceControlData.A04, "age");
            String strA00 = AbstractC22351AkC.A00(11);
            int i = audienceControlData.A00;
            c4mk.A16(strA00);
            c4mk.A0q(i);
            boolean z = audienceControlData.A0G;
            c4mk.A16("can_viewer_post_to_bucket");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "dating_account_type", audienceControlData.A06);
            AbstractC39481nm.A0E(c4mk, "first_name", audienceControlData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, audienceControlData.A00(), AbstractC93724aA.A00(14));
            int i2 = audienceControlData.A01;
            c4mk.A16("gender");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "id", audienceControlData.A08);
            boolean z2 = audienceControlData.A0H;
            c4mk.A16("is_matched_on_dating");
            c4mk.A1D(z2);
            boolean z3 = audienceControlData.A0I;
            c4mk.A16("is_page");
            c4mk.A1D(z3);
            boolean z4 = audienceControlData.A0J;
            c4mk.A16("is_secret_crush_matched_on_dating");
            c4mk.A1D(z4);
            boolean z5 = audienceControlData.A0K;
            c4mk.A16("is_shoppable");
            c4mk.A1D(z5);
            boolean z6 = audienceControlData.A0L;
            c4mk.A16("is_verified");
            c4mk.A1D(z6);
            boolean z7 = audienceControlData.A0M;
            c4mk.A16("is_viewer_following");
            c4mk.A1D(z7);
            String strA002 = ECE.A00(30);
            boolean z8 = audienceControlData.A0N;
            c4mk.A16(strA002);
            c4mk.A1D(z8);
            AbstractC39481nm.A0E(c4mk, "last_name", audienceControlData.A09);
            AbstractC39481nm.A0E(c4mk, "mailbox_id", audienceControlData.A0A);
            AbstractC39481nm.A0E(c4mk, ECE.A00(32), audienceControlData.A0B);
            AbstractC39481nm.A0C(c4mk, audienceControlData.A05, AbstractC93724aA.A00(419));
            AbstractC39481nm.A0E(c4mk, "name", audienceControlData.A0C);
            AbstractC39481nm.A0E(c4mk, "profile_uri", audienceControlData.A0D);
            int i3 = audienceControlData.A02;
            c4mk.A16("ranking");
            c4mk.A0q(i3);
            AbstractC39481nm.A0E(c4mk, "short_name", audienceControlData.A0E);
            c4mk.A0j();
        }
    }

    public EnumC121675o9 A00() {
        if (this.A0F.contains("friendshipStatus")) {
            return this.A03;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
        }
        return A0O;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudienceControlData) {
                AudienceControlData audienceControlData = (AudienceControlData) obj;
                if (!C24750yX.areEqual(this.A04, audienceControlData.A04) || this.A00 != audienceControlData.A00 || this.A0G != audienceControlData.A0G || !C24750yX.areEqual(this.A06, audienceControlData.A06) || !C24750yX.areEqual(this.A07, audienceControlData.A07) || A00() != audienceControlData.A00() || this.A01 != audienceControlData.A01 || !C24750yX.areEqual(this.A08, audienceControlData.A08) || this.A0H != audienceControlData.A0H || this.A0I != audienceControlData.A0I || this.A0J != audienceControlData.A0J || this.A0K != audienceControlData.A0K || this.A0L != audienceControlData.A0L || this.A0M != audienceControlData.A0M || this.A0N != audienceControlData.A0N || !C24750yX.areEqual(this.A09, audienceControlData.A09) || !C24750yX.areEqual(this.A0A, audienceControlData.A0A) || !C24750yX.areEqual(this.A0B, audienceControlData.A0B) || !C24750yX.areEqual(this.A05, audienceControlData.A05) || !C24750yX.areEqual(this.A0C, audienceControlData.A0C) || !C24750yX.areEqual(this.A0D, audienceControlData.A0D) || this.A02 != audienceControlData.A02 || !C24750yX.areEqual(this.A0E, audienceControlData.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0E, (C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A05, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A08, (((C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02((C2N6.A03(this.A04) * 31) + this.A00, this.A0G))) * 31) + AbstractC165647oU.A08(A00())) * 31) + this.A01), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M), this.A0N))))))) * 31) + this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0G ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A0x(parcel, this.A03);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A0y(parcel, this.A05);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeInt(this.A02);
        C18P.A10(parcel, this.A0E);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0F);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
