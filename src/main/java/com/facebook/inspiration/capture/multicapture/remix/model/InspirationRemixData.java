package com.facebook.inspiration.capture.multicapture.remix.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.Pg8;
import p000X.QZ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationRemixData implements Parcelable {
    public static volatile Pg8 A0H;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(38);
    public int A00;
    public int A01;
    public Pg8 A02;
    public MediaData A03;
    public PersistableRect A04;
    public PersistableRect A05;
    public PersistableRect A06;
    public PersistableRect A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x0040, B:17:0x0047, B:19:0x004f, B:20:0x005b, B:22:0x0067, B:23:0x006e, B:25:0x007a, B:26:0x0081, B:28:0x008d, B:29:0x0094, B:31:0x009c, B:32:0x00a9, B:34:0x00b1, B:35:0x00be, B:37:0x00c6, B:38:0x00ce, B:40:0x00d6, B:41:0x00e3, B:43:0x00eb, B:44:0x00f3, B:46:0x00ff, B:47:0x0107, B:49:0x0113, B:50:0x011b, B:52:0x0123, B:53:0x012b, B:55:0x0133, B:56:0x013b, B:58:0x0143, B:8:0x001b), top: B:64:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QZ3 qz3 = new QZ3();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2052253513:
                                if (!strA0q.equals("reaction_reels_attempt_number")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qz3.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1842259870:
                                if (strA0q.equals(AbstractC44809L6o.A00(145))) {
                                    qz3.A05 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1827885879:
                                if (strA0q.equals("original_video_download_session_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz3.A0A = strA04;
                                    C2N6.A07(strA04, "originalVideoDownloadSessionId");
                                    break;
                                }
                                break;
                            case -1486541248:
                                if (strA0q.equals(AbstractC44809L6o.A00(143))) {
                                    qz3.A04 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -952085993:
                                if (strA0q.equals(AbstractC44809L6o.A00(144))) {
                                    qz3.A03 = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -839978145:
                                if (strA0q.equals(AbstractC44809L6o.A00(153))) {
                                    qz3.A06 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -464988219:
                                if (strA0q.equals("selected_layout_configuration")) {
                                    qz3.A00((Pg8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg8.class));
                                    break;
                                }
                                break;
                            case -254576839:
                                if (strA0q.equals("remix_layout_type")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz3.A0D = strA042;
                                    C2N6.A07(strA042, "remixLayoutType");
                                    break;
                                }
                                break;
                            case 80928639:
                                if (strA0q.equals("original_video_duration_ms")) {
                                    qz3.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 227731981:
                                if (strA0q.equals("original_video_id")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    qz3.A0B = strA043;
                                    C2N6.A07(strA043, "originalVideoId");
                                    break;
                                }
                                break;
                            case 625036134:
                                if (strA0q.equals("is_original_video_ready")) {
                                    qz3.A0G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1088090979:
                                if (strA0q.equals(AbstractC44809L6o.A00(154))) {
                                    qz3.A07 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1224465036:
                                if (strA0q.equals(AbstractC44809L6o.A00(121))) {
                                    qz3.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1608272908:
                                if (strA0q.equals("is_in_stitch_mode")) {
                                    qz3.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1960625033:
                                if (strA0q.equals("original_video_owner_name")) {
                                    qz3.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1985487929:
                                if (strA0q.equals("music_video_id")) {
                                    qz3.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationRemixData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationRemixData(qz3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationRemixData inspirationRemixData = (InspirationRemixData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, AbstractC44809L6o.A00(121), inspirationRemixData.A08);
            boolean z = inspirationRemixData.A0F;
            c4mk.A16("is_in_stitch_mode");
            c4mk.A1D(z);
            boolean z2 = inspirationRemixData.A0G;
            c4mk.A16("is_original_video_ready");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "music_video_id", inspirationRemixData.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A04, AbstractC44809L6o.A00(143));
            AbstractC39481nm.A0E(c4mk, "original_video_download_session_id", inspirationRemixData.A0A);
            int i = inspirationRemixData.A00;
            c4mk.A16("original_video_duration_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "original_video_id", inspirationRemixData.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A03, AbstractC44809L6o.A00(144));
            AbstractC39481nm.A0E(c4mk, "original_video_owner_name", inspirationRemixData.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A05, AbstractC44809L6o.A00(145));
            int i2 = inspirationRemixData.A01;
            c4mk.A16("reaction_reels_attempt_number");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A06, AbstractC44809L6o.A00(153));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A07, AbstractC44809L6o.A00(154));
            AbstractC39481nm.A0E(c4mk, "remix_layout_type", inspirationRemixData.A0D);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRemixData.A00(), "selected_layout_configuration");
            c4mk.A0j();
        }
    }

    public InspirationRemixData(QZ3 qz3) {
        this.A08 = qz3.A08;
        this.A0F = qz3.A0F;
        this.A0G = qz3.A0G;
        this.A09 = qz3.A09;
        this.A04 = qz3.A04;
        String str = qz3.A0A;
        C2N6.A07(str, "originalVideoDownloadSessionId");
        this.A0A = str;
        this.A00 = qz3.A00;
        String str2 = qz3.A0B;
        C2N6.A07(str2, "originalVideoId");
        this.A0B = str2;
        this.A03 = qz3.A03;
        this.A0C = qz3.A0C;
        this.A05 = qz3.A05;
        this.A01 = qz3.A01;
        this.A06 = qz3.A06;
        this.A07 = qz3.A07;
        String str3 = qz3.A0D;
        C2N6.A07(str3, "remixLayoutType");
        this.A0D = str3;
        this.A02 = qz3.A02;
        this.A0E = Collections.unmodifiableSet(qz3.A0E);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pg8 A00() {
        if (this.A0E.contains("selectedLayoutConfiguration")) {
            return this.A02;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = Pg8.A0B;
                }
            }
        }
        return A0H;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationRemixData) {
                InspirationRemixData inspirationRemixData = (InspirationRemixData) obj;
                if (!C24750yX.areEqual(this.A08, inspirationRemixData.A08) || this.A0F != inspirationRemixData.A0F || this.A0G != inspirationRemixData.A0G || !C24750yX.areEqual(this.A09, inspirationRemixData.A09) || !C24750yX.areEqual(this.A04, inspirationRemixData.A04) || !C24750yX.areEqual(this.A0A, inspirationRemixData.A0A) || this.A00 != inspirationRemixData.A00 || !C24750yX.areEqual(this.A0B, inspirationRemixData.A0B) || !C24750yX.areEqual(this.A03, inspirationRemixData.A03) || !C24750yX.areEqual(this.A0C, inspirationRemixData.A0C) || !C24750yX.areEqual(this.A05, inspirationRemixData.A05) || this.A01 != inspirationRemixData.A01 || !C24750yX.areEqual(this.A06, inspirationRemixData.A06) || !C24750yX.areEqual(this.A07, inspirationRemixData.A07) || !C24750yX.areEqual(this.A0D, inspirationRemixData.A0D) || A00() != inspirationRemixData.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0D, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A0C, C2N6.A04(this.A03, C2N6.A04(this.A0B, (C2N6.A04(this.A0A, C2N6.A04(this.A04, C2N6.A04(this.A09, C2N6.A02(C2N6.A02(C2N6.A03(this.A08), this.A0F), this.A0G)))) * 31) + this.A00)))) * 31) + this.A01)));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        C18P.A10(parcel, this.A09);
        AbstractC50866Og1.A12(parcel, this.A04, i);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0B);
        AbstractC50866Og1.A0z(parcel, this.A03, i);
        C18P.A10(parcel, this.A0C);
        AbstractC50866Og1.A12(parcel, this.A05, i);
        parcel.writeInt(this.A01);
        AbstractC50866Og1.A12(parcel, this.A06, i);
        AbstractC50866Og1.A12(parcel, this.A07, i);
        parcel.writeString(this.A0D);
        C18P.A0x(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
