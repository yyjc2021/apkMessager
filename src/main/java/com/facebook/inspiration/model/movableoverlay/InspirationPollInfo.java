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
import p000X.AbstractC36440HSv;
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
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PhX;
import p000X.QZ5;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPollInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A0K;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(63);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public PhX A07;
    public InspirationOverlayPosition A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public Set A0H;
    public boolean A0I;
    public boolean A0J;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0018 A[Catch: Exception -> 0x018f, TryCatch #0 {Exception -> 0x018f, blocks: (B:82:0x0005, B:84:0x000d, B:85:0x0015, B:86:0x0018, B:90:0x0025, B:92:0x002e, B:93:0x0035, B:95:0x003d, B:96:0x0044, B:98:0x004c, B:99:0x0057, B:101:0x005f, B:102:0x0067, B:104:0x006f, B:105:0x0076, B:107:0x007e, B:108:0x0085, B:110:0x008b, B:112:0x009e, B:113:0x00ab, B:115:0x00b3, B:116:0x00c0, B:118:0x00c8, B:119:0x00d5, B:121:0x00dd, B:122:0x00ea, B:124:0x00f2, B:125:0x00fa, B:127:0x0102, B:128:0x010a, B:130:0x0112, B:131:0x011f, B:133:0x0127, B:134:0x012f, B:136:0x0137, B:137:0x013f, B:139:0x0147, B:140:0x0154, B:142:0x015c, B:143:0x0164, B:145:0x016c, B:146:0x0174, B:148:0x017c, B:87:0x001b), top: B:154:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QZ5 qz5 = new QZ5();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2115337775:
                                if (!strA0q.equals("text_color")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qz5.A06 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -2078085608:
                                if (strA0q.equals("poll_view_height_percentage")) {
                                    qz5.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -2030994180:
                                if (strA0q.equals("sticker_type")) {
                                    qz5.A07 = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    break;
                                }
                                break;
                            case -1030340122:
                                if (strA0q.equals("question_text")) {
                                    qz5.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -843789090:
                                if (strA0q.equals("is_edited")) {
                                    qz5.A0I = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -661613907:
                                if (strA0q.equals("rotation_degree")) {
                                    qz5.A04 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    InspirationOverlayPosition inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    qz5.A08 = inspirationOverlayPositionA0M;
                                    C2N6.A07(inspirationOverlayPositionA0M, "overlayPosition");
                                    if (!qz5.A0H.contains("overlayPosition")) {
                                        HashSet hashSetA0y = C18N.A0y(qz5.A0H);
                                        qz5.A0H = hashSetA0y;
                                        hashSetA0y.add("overlayPosition");
                                        break;
                                    }
                                }
                                break;
                            case -158003919:
                                if (strA0q.equals("poll_style")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0E = strA04;
                                    C2N6.A07(strA04, "pollStyle");
                                    break;
                                }
                                break;
                            case -70836312:
                                if (strA0q.equals("first_option_text")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0C = strA042;
                                    C2N6.A07(strA042, "firstOptionText");
                                    break;
                                }
                                break;
                            case 7854806:
                                if (strA0q.equals("gratitude_prompt")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0D = strA043;
                                    C2N6.A07(strA043, "gratitudePrompt");
                                    break;
                                }
                                break;
                            case 264410142:
                                if (strA0q.equals("poll_view_top_percentage")) {
                                    qz5.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 437581965:
                                if (strA0q.equals("poll_view_width_percentage")) {
                                    qz5.A03 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 525132633:
                                if (strA0q.equals("add_yours_prompt_id")) {
                                    String strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0A = strA044;
                                    C2N6.A07(strA044, "addYoursPromptId");
                                    break;
                                }
                                break;
                            case 1114664461:
                                if (strA0q.equals("is_gratitude_question")) {
                                    qz5.A0J = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1220211896:
                                if (strA0q.equals("poll_view_left_percentage")) {
                                    qz5.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1344473964:
                                if (strA0q.equals("second_option_text")) {
                                    String strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0G = strA045;
                                    C2N6.A07(strA045, "secondOptionText");
                                    break;
                                }
                                break;
                            case 1380336888:
                                if (strA0q.equals("add_yours_group_id")) {
                                    qz5.A09 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2036780306:
                                if (strA0q.equals("background_color")) {
                                    qz5.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2141619179:
                                if (strA0q.equals("add_yours_prompt_text")) {
                                    String strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz5.A0B = strA046;
                                    C2N6.A07(strA046, "addYoursPromptText");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPollInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationPollInfo(qz5);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPollInfo inspirationPollInfo = (InspirationPollInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0D(c4mk, inspirationPollInfo.A09, "add_yours_group_id");
            AbstractC39481nm.A0E(c4mk, "add_yours_prompt_id", inspirationPollInfo.A0A);
            AbstractC39481nm.A0E(c4mk, "add_yours_prompt_text", inspirationPollInfo.A0B);
            int i = inspirationPollInfo.A05;
            c4mk.A16("background_color");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "first_option_text", inspirationPollInfo.A0C);
            AbstractC39481nm.A0E(c4mk, "gratitude_prompt", inspirationPollInfo.A0D);
            boolean z = inspirationPollInfo.A0I;
            c4mk.A16("is_edited");
            c4mk.A1D(z);
            boolean z2 = inspirationPollInfo.A0J;
            c4mk.A16("is_gratitude_question");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPollInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "poll_style", inspirationPollInfo.A0E);
            float f = inspirationPollInfo.A00;
            c4mk.A16("poll_view_height_percentage");
            c4mk.A0p(f);
            float f2 = inspirationPollInfo.A01;
            c4mk.A16("poll_view_left_percentage");
            c4mk.A0p(f2);
            float f3 = inspirationPollInfo.A02;
            c4mk.A16("poll_view_top_percentage");
            c4mk.A0p(f3);
            float f4 = inspirationPollInfo.A03;
            c4mk.A16("poll_view_width_percentage");
            c4mk.A0p(f4);
            AbstractC39481nm.A0E(c4mk, "question_text", inspirationPollInfo.A0F);
            float f5 = inspirationPollInfo.A04;
            c4mk.A16("rotation_degree");
            c4mk.A0p(f5);
            AbstractC39481nm.A0E(c4mk, "second_option_text", inspirationPollInfo.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPollInfo.A07, "sticker_type");
            ECK.A1W(c4mk, "text_color", inspirationPollInfo.A06);
        }
    }

    public InspirationPollInfo(PhX phX, InspirationOverlayPosition inspirationOverlayPosition, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, Set set, float f, float f2, float f3, float f4, float f5, int i, int i2, boolean z, boolean z2) {
        this.A09 = l;
        C2N6.A07(str, "addYoursPromptId");
        this.A0A = str;
        C2N6.A07(str2, "addYoursPromptText");
        this.A0B = str2;
        this.A05 = i;
        C2N6.A07(str3, "firstOptionText");
        this.A0C = str3;
        C2N6.A07(str4, "gratitudePrompt");
        this.A0D = str4;
        this.A0I = z;
        this.A0J = z2;
        this.A08 = inspirationOverlayPosition;
        C2N6.A07(str5, "pollStyle");
        this.A0E = str5;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        C2N6.A07(str6, "questionText");
        this.A0F = str6;
        this.A04 = f5;
        C2N6.A07(str7, "secondOptionText");
        this.A0G = str7;
        this.A07 = phX;
        this.A06 = i2;
        this.A0H = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationPollInfo(QZ5 qz5) {
        this.A09 = qz5.A09;
        String str = qz5.A0A;
        C2N6.A07(str, "addYoursPromptId");
        this.A0A = str;
        String str2 = qz5.A0B;
        C2N6.A07(str2, "addYoursPromptText");
        this.A0B = str2;
        this.A05 = qz5.A05;
        String str3 = qz5.A0C;
        C2N6.A07(str3, "firstOptionText");
        this.A0C = str3;
        String str4 = qz5.A0D;
        C2N6.A07(str4, "gratitudePrompt");
        this.A0D = str4;
        this.A0I = qz5.A0I;
        this.A0J = qz5.A0J;
        this.A08 = qz5.A08;
        String str5 = qz5.A0E;
        C2N6.A07(str5, "pollStyle");
        this.A0E = str5;
        this.A00 = qz5.A00;
        this.A01 = qz5.A01;
        this.A02 = qz5.A02;
        this.A03 = qz5.A03;
        String str6 = qz5.A0F;
        C2N6.A07(str6, "questionText");
        this.A0F = str6;
        this.A04 = qz5.A04;
        String str7 = qz5.A0G;
        C2N6.A07(str7, "secondOptionText");
        this.A0G = str7;
        this.A07 = qz5.A07;
        this.A06 = qz5.A06;
        this.A0H = Collections.unmodifiableSet(qz5.A0H);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A0H)) {
            return this.A08;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0K;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPollInfo) {
                InspirationPollInfo inspirationPollInfo = (InspirationPollInfo) obj;
                if (!C24750yX.areEqual(this.A09, inspirationPollInfo.A09) || !C24750yX.areEqual(this.A0A, inspirationPollInfo.A0A) || !C24750yX.areEqual(this.A0B, inspirationPollInfo.A0B) || this.A05 != inspirationPollInfo.A05 || !C24750yX.areEqual(this.A0C, inspirationPollInfo.A0C) || !C24750yX.areEqual(this.A0D, inspirationPollInfo.A0D) || this.A0I != inspirationPollInfo.A0I || this.A0J != inspirationPollInfo.A0J || !C24750yX.areEqual(A00(), inspirationPollInfo.A00()) || !C24750yX.areEqual(this.A0E, inspirationPollInfo.A0E) || this.A00 != inspirationPollInfo.A00 || this.A01 != inspirationPollInfo.A01 || this.A02 != inspirationPollInfo.A02 || this.A03 != inspirationPollInfo.A03 || !C24750yX.areEqual(this.A0F, inspirationPollInfo.A0F) || this.A04 != inspirationPollInfo.A04 || !C24750yX.areEqual(this.A0G, inspirationPollInfo.A0G) || this.A07 != inspirationPollInfo.A07 || this.A06 != inspirationPollInfo.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0G, AbstractC36440HSv.A05(C2N6.A04(this.A0F, AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A0E, C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, (C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A03(this.A09))) * 31) + this.A05)), this.A0I), this.A0J))), this.A00), this.A01), this.A02), this.A03)), this.A04));
        return (((iA04 * 31) + AbstractC165647oU.A08(this.A07)) * 31) + this.A06;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0z(parcel, this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A05);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        AbstractC44815L6u.A0y(parcel, this.A08, i);
        parcel.writeString(this.A0E);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeString(this.A0F);
        parcel.writeFloat(this.A04);
        parcel.writeString(this.A0G);
        C18P.A0x(parcel, this.A07);
        parcel.writeInt(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0H);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
