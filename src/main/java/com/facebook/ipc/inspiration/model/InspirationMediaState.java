package com.facebook.ipc.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.C53727QZq;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PeS;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationMediaState implements Parcelable {
    public static volatile PhT A0F;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(80);
    public int A00;
    public int A01;
    public int A02;
    public PhT A03;
    public PeS A04;
    public SmartTrimTrimmerBackupData A05;
    public String A06;
    public String A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0018 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:65:0x0005, B:67:0x000d, B:68:0x0015, B:69:0x0018, B:73:0x0025, B:75:0x002d, B:76:0x0034, B:78:0x003c, B:79:0x0043, B:81:0x004b, B:82:0x0056, B:84:0x005e, B:85:0x0066, B:87:0x006e, B:88:0x0079, B:90:0x0081, B:91:0x0088, B:93:0x0090, B:94:0x0097, B:96:0x009f, B:97:0x00a7, B:99:0x00af, B:100:0x00b7, B:102:0x00bf, B:103:0x00c8, B:105:0x00d0, B:106:0x00d8, B:108:0x00e1, B:109:0x00e9, B:111:0x00f1, B:112:0x00f9, B:114:0x0101, B:70:0x001b), top: B:120:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53727QZq c53727QZq = new C53727QZq();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2085051731:
                                if (!strA0q.equals("is_original_media_from_network")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53727QZq.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1542733097:
                                if (strA0q.equals("is_media_saved")) {
                                    c53727QZq.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1370086443:
                                if (strA0q.equals("media_download_state")) {
                                    c53727QZq.A04 = (PeS) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeS.class);
                                    break;
                                }
                                break;
                            case -967395162:
                                if (strA0q.equals("media_content_path")) {
                                    c53727QZq.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -705197351:
                                if (strA0q.equals("smart_trim_trimmer_backup_data")) {
                                    c53727QZq.A05 = (SmartTrimTrimmerBackupData) AbstractC39481nm.A03(abstractC78133k5, c4mv, SmartTrimTrimmerBackupData.class);
                                    break;
                                }
                                break;
                            case -580081494:
                                if (strA0q.equals("is_media_saving")) {
                                    c53727QZq.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -165766929:
                                if (strA0q.equals("captured_orientation")) {
                                    c53727QZq.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -7031965:
                                if (strA0q.equals("media_fb_id")) {
                                    c53727QZq.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 6897192:
                                if (strA0q.equals("bottom_gradient_color")) {
                                    c53727QZq.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    c53727QZq.A00(AbstractC50866Og1.A0O(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 821184310:
                                if (strA0q.equals("has_overlay_outside_media")) {
                                    c53727QZq.A09 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 842046910:
                                if (strA0q.equals("top_gradient_color")) {
                                    c53727QZq.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 953193285:
                                if (strA0q.equals("is_media_saved_to_draft")) {
                                    c53727QZq.A0C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1944646153:
                                if (strA0q.equals("in_app_capture_originated")) {
                                    c53727QZq.A0A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMediaState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMediaState(c53727QZq);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMediaState inspirationMediaState = (InspirationMediaState) obj;
            c4mk.A0m();
            int i = inspirationMediaState.A00;
            c4mk.A16("bottom_gradient_color");
            c4mk.A0q(i);
            int i2 = inspirationMediaState.A01;
            c4mk.A16("captured_orientation");
            c4mk.A0q(i2);
            boolean z = inspirationMediaState.A09;
            c4mk.A16("has_overlay_outside_media");
            c4mk.A1D(z);
            boolean z2 = inspirationMediaState.A0A;
            c4mk.A16("in_app_capture_originated");
            c4mk.A1D(z2);
            boolean z3 = inspirationMediaState.A0B;
            c4mk.A16("is_media_saved");
            c4mk.A1D(z3);
            boolean z4 = inspirationMediaState.A0C;
            c4mk.A16("is_media_saved_to_draft");
            c4mk.A1D(z4);
            boolean z5 = inspirationMediaState.A0D;
            c4mk.A16("is_media_saving");
            c4mk.A1D(z5);
            boolean z6 = inspirationMediaState.A0E;
            c4mk.A16("is_original_media_from_network");
            c4mk.A1D(z6);
            AbstractC39481nm.A0E(c4mk, "media_content_path", inspirationMediaState.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMediaState.A04, "media_download_state");
            AbstractC39481nm.A0E(c4mk, "media_fb_id", inspirationMediaState.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMediaState.A00(), "media_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMediaState.A05, "smart_trim_trimmer_backup_data");
            ECK.A1W(c4mk, "top_gradient_color", inspirationMediaState.A02);
        }
    }

    public InspirationMediaState(C53727QZq c53727QZq) {
        this.A00 = c53727QZq.A00;
        this.A01 = c53727QZq.A01;
        this.A09 = c53727QZq.A09;
        this.A0A = c53727QZq.A0A;
        this.A0B = c53727QZq.A0B;
        this.A0C = c53727QZq.A0C;
        this.A0D = c53727QZq.A0D;
        this.A0E = c53727QZq.A0E;
        String str = c53727QZq.A06;
        C2N6.A07(str, "mediaContentPath");
        this.A06 = str;
        this.A04 = c53727QZq.A04;
        this.A07 = c53727QZq.A07;
        this.A03 = c53727QZq.A03;
        this.A05 = c53727QZq.A05;
        this.A02 = c53727QZq.A02;
        this.A08 = Collections.unmodifiableSet(c53727QZq.A08);
        PhT phTA00 = A00();
        if (phTA00 == PhT.A08 || phTA00 == PhT.A0A || phTA00 == PhT.A09) {
            Preconditions.checkState(this.A0A, "Capture media source must be in-app capture originated!", new Object[0]);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhT A00() {
        if (this.A08.contains("mediaSource")) {
            return this.A03;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = PhT.A08;
                }
            }
        }
        return A0F;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMediaState) {
                InspirationMediaState inspirationMediaState = (InspirationMediaState) obj;
                if (this.A00 != inspirationMediaState.A00 || this.A01 != inspirationMediaState.A01 || this.A09 != inspirationMediaState.A09 || this.A0A != inspirationMediaState.A0A || this.A0B != inspirationMediaState.A0B || this.A0C != inspirationMediaState.A0C || this.A0D != inspirationMediaState.A0D || this.A0E != inspirationMediaState.A0E || !C24750yX.areEqual(this.A06, inspirationMediaState.A06) || this.A04 != inspirationMediaState.A04 || !C24750yX.areEqual(this.A07, inspirationMediaState.A07) || A00() != inspirationMediaState.A00() || !C24750yX.areEqual(this.A05, inspirationMediaState.A05) || this.A02 != inspirationMediaState.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A05, (C2N6.A04(this.A07, (C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(((this.A00 + 31) * 31) + this.A01, this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E)) * 31) + AbstractC165647oU.A08(this.A04)) * 31) + ECJ.A01(A00())) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A06);
        C18P.A0x(parcel, this.A04);
        C18P.A10(parcel, this.A07);
        C18P.A0x(parcel, this.A03);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
