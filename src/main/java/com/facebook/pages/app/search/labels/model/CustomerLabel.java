package com.facebook.pages.app.search.labels.model;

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
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.FMF;
import p000X.FML;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class CustomerLabel implements Parcelable {
    public static volatile FML A0C;
    public static volatile FMF A0D;
    public static final Parcelable.Creator CREATOR = new L8J(33);
    public long A00;
    public FML A01;
    public FMF A02;
    public String A03;
    public String A04;
    public Set A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0029 A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:3:0x0012, B:5:0x001c, B:6:0x0026, B:7:0x0029, B:11:0x0036, B:13:0x003e, B:14:0x0043, B:16:0x004b, B:17:0x0055, B:19:0x005d, B:20:0x0062, B:22:0x006a, B:23:0x006f, B:25:0x0077, B:26:0x0089, B:28:0x0091, B:29:0x0096, B:31:0x009e, B:32:0x00a3, B:34:0x00ab, B:35:0x00b1, B:37:0x00b9, B:38:0x00bf, B:40:0x00c7, B:41:0x00d8, B:43:0x00e0, B:8:0x002c), top: B:49:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            FMF fmf = null;
            long jA16 = 0;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            FML fml = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1960017006:
                                if (!strA1q.equals("is_ai_label")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1649677066:
                                if (strA1q.equals("label_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "labelName");
                                    break;
                                }
                                break;
                            case -1305633994:
                                if (strA1q.equals("is_applied_on_wa_thread")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -723339186:
                                if (strA1q.equals("is_priority_label")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -363404850:
                                if (strA1q.equals("data_silo")) {
                                    fmf = (FMF) AbstractC39481nm.A03(abstractC78133k5, c4mv, FMF.class);
                                    C2N6.A07(fmf, "dataSilo");
                                    hashSetA0x = AbstractC22362AkN.A13("dataSilo", hashSetA0x);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA1q.equals("color")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 518866783:
                                if (strA1q.equals("is_synced_with_smb")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 680914910:
                                if (strA1q.equals("is_detected_outcomes_label")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1874684019:
                                if (strA1q.equals("platform")) {
                                    fml = (FML) AbstractC39481nm.A03(abstractC78133k5, c4mv, FML.class);
                                    C2N6.A07(fml, "platform");
                                    hashSetA0x = AbstractC22362AkN.A13("platform", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1989867837:
                                if (strA1q.equals("is_ad_response_label")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CustomerLabel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CustomerLabel(fml, fmf, strA04, strA042, hashSetA0x, jA16, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CustomerLabel customerLabel = (CustomerLabel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "color", customerLabel.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, customerLabel.A01(), "data_silo");
            long j = customerLabel.A00;
            c4mk.A16("id");
            c4mk.A0u(j);
            boolean z = customerLabel.A06;
            c4mk.A16("is_ad_response_label");
            c4mk.A1D(z);
            boolean z2 = customerLabel.A07;
            c4mk.A16("is_ai_label");
            c4mk.A1D(z2);
            boolean z3 = customerLabel.A08;
            c4mk.A16("is_applied_on_wa_thread");
            c4mk.A1D(z3);
            boolean z4 = customerLabel.A09;
            c4mk.A16("is_detected_outcomes_label");
            c4mk.A1D(z4);
            boolean z5 = customerLabel.A0A;
            c4mk.A16("is_priority_label");
            c4mk.A1D(z5);
            boolean z6 = customerLabel.A0B;
            c4mk.A16("is_synced_with_smb");
            c4mk.A1D(z6);
            AbstractC39481nm.A0E(c4mk, "label_name", customerLabel.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, customerLabel.A00(), "platform");
            c4mk.A0j();
        }
    }

    public CustomerLabel(FML fml, FMF fmf, String str, String str2, Set set, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A03 = str;
        this.A02 = fmf;
        this.A00 = j;
        this.A06 = z;
        this.A07 = z2;
        this.A08 = z3;
        this.A09 = z4;
        this.A0A = z5;
        this.A0B = z6;
        C2N6.A07(str2, "labelName");
        this.A04 = str2;
        this.A01 = fml;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FML A00() {
        if (this.A05.contains("platform")) {
            return this.A01;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = FML.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
        }
        return A0C;
    }

    public FMF A01() {
        if (this.A05.contains("dataSilo")) {
            return this.A02;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = FMF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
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
            if (obj instanceof CustomerLabel) {
                CustomerLabel customerLabel = (CustomerLabel) obj;
                if (!C24750yX.areEqual(this.A03, customerLabel.A03) || A01() != customerLabel.A01() || this.A00 != customerLabel.A00 || this.A06 != customerLabel.A06 || this.A07 != customerLabel.A07 || this.A08 != customerLabel.A08 || this.A09 != customerLabel.A09 || this.A0A != customerLabel.A0A || this.A0B != customerLabel.A0B || !C24750yX.areEqual(this.A04, customerLabel.A04) || A00() != customerLabel.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A01((C2N6.A03(this.A03) * 31) + AbstractC165647oU.A08(A01()), this.A00), this.A06), this.A07), this.A08), this.A09), this.A0A), this.A0B));
        return (iA04 * 31) + ECJ.A01(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A0x(parcel, this.A02);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A04);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
