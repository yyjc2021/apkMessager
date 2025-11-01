package com.facebook.videocodec.effects.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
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
import p000X.C36455HTq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C58482jf;
import p000X.C64Z;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HTY;
import p000X.I6F;
import p000X.I6G;
import p000X.I8A;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class MsqrdGLConfig implements Parcelable {
    public static volatile I8A A0N;
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(2);
    public float A00;
    public I8A A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[Catch: Exception -> 0x019b, TryCatch #0 {Exception -> 0x019b, blocks: (B:3:0x002a, B:5:0x0034, B:6:0x003e, B:7:0x0041, B:11:0x004e, B:13:0x0056, B:14:0x005d, B:16:0x0065, B:17:0x006a, B:19:0x0072, B:20:0x0077, B:22:0x007f, B:23:0x0089, B:25:0x0091, B:26:0x0096, B:28:0x009e, B:29:0x00a3, B:31:0x00ab, B:32:0x00b0, B:34:0x00b8, B:53:0x0113, B:35:0x00c0, B:37:0x00c8, B:38:0x00ce, B:40:0x00d6, B:41:0x00dc, B:43:0x00e4, B:44:0x00ea, B:46:0x00f2, B:47:0x00f8, B:49:0x0100, B:50:0x0106, B:52:0x010e, B:54:0x0118, B:56:0x0120, B:57:0x0126, B:59:0x012e, B:60:0x0134, B:62:0x013c, B:63:0x0142, B:65:0x014a, B:66:0x0150, B:68:0x0158, B:69:0x015e, B:71:0x0166, B:72:0x016c, B:74:0x0174, B:75:0x017a, B:77:0x0182, B:8:0x0044), top: B:83:0x002a }] */
        /* JADX WARN: Type inference failed for: r0v25, types: [com.google.common.collect.ImmutableList] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String str2;
            float fA1e = 0.0f;
            String strA04 = null;
            ImmutableList immutableListA01 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA042 = null;
            boolean zA1S3 = false;
            String strA043 = null;
            I8A i8a = null;
            String strA044 = null;
            String strA045 = null;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            boolean zA1S10 = false;
            boolean zA1S11 = false;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str3 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA046 = "Msqrd";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1612348394:
                                if (!strA1q.equals("mask_model")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    i8a = (I8A) AbstractC39481nm.A03(abstractC78133k5, c4mv, I8A.class);
                                    C2N6.A07(i8a, "maskModel");
                                    hashSetA0x = AbstractC22362AkN.A13("maskModel", hashSetA0x);
                                    break;
                                }
                            case -1468649040:
                                if (strA1q.equals("uses_x_ray")) {
                                    zA1S11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1411074055:
                                if (strA1q.equals("app_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1091162827:
                                if (strA1q.equals("uses_segmentation")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1081260337:
                                if (strA1q.equals("uses_audio_f_b_a")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -803548981:
                                if (strA1q.equals("page_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -299958482:
                                if (strA1q.equals("uses_body_tracker")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -77102307:
                                if (strA1q.equals("animated_photo_duration")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 3355:
                                str = "id";
                                if (strA1q.equals("id")) {
                                    String strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    str3 = strA047;
                                    str2 = strA047;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 164892760:
                                if (strA1q.equals("uses_world_tracker")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 166185265:
                                if (strA1q.equals("has_location_constraints")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 256772561:
                                if (strA1q.equals("is_logging_disabled")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 410761790:
                                if (strA1q.equals("instruction_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 757376421:
                                str = "instructions";
                                if (strA1q.equals("instructions")) {
                                    ?? A01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, I6G.class);
                                    immutableListM410of = A01;
                                    str2 = A01;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 941637249:
                                if (strA1q.equals("uses_weather")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 969679704:
                                if (strA1q.equals("face_tracker_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1113849080:
                                if (strA1q.equals("manifest_json")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1194415158:
                                if (strA1q.equals("render_key")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "renderKey");
                                    break;
                                }
                                break;
                            case 1493723387:
                                if (strA1q.equals("uses_hand_tracker")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1755081416:
                                if (strA1q.equals("uses_location")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1950344884:
                                if (strA1q.equals("capability_min_version_modeling")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, I6F.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MsqrdGLConfig.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MsqrdGLConfig(i8a, immutableListA01, immutableListM410of, strA04, str3, strA042, strA043, strA044, strA045, strA046, hashSetA0x, fA1e, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6, zA1S7, zA1S8, zA1S9, zA1S10, zA1S11);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MsqrdGLConfig msqrdGLConfig = (MsqrdGLConfig) obj;
            c4mk.A0m();
            float f = msqrdGLConfig.A00;
            c4mk.A16("animated_photo_duration");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "app_id", msqrdGLConfig.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "capability_min_version_modeling", msqrdGLConfig.A02);
            boolean z = msqrdGLConfig.A0C;
            c4mk.A16("face_tracker_enabled");
            c4mk.A1D(z);
            boolean z2 = msqrdGLConfig.A0D;
            c4mk.A16("has_location_constraints");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "id", msqrdGLConfig.A05);
            AbstractC39481nm.A0E(c4mk, "instruction_text", msqrdGLConfig.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "instructions", msqrdGLConfig.A03);
            boolean z3 = msqrdGLConfig.A0E;
            c4mk.A16("is_logging_disabled");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "manifest_json", msqrdGLConfig.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, msqrdGLConfig.A00(), "mask_model");
            AbstractC39481nm.A0E(c4mk, "name", msqrdGLConfig.A08);
            AbstractC39481nm.A0E(c4mk, "page_id", msqrdGLConfig.A09);
            AbstractC39481nm.A0E(c4mk, "render_key", msqrdGLConfig.A0A);
            boolean z4 = msqrdGLConfig.A0F;
            c4mk.A16("uses_audio_f_b_a");
            c4mk.A1D(z4);
            boolean z5 = msqrdGLConfig.A0G;
            c4mk.A16("uses_body_tracker");
            c4mk.A1D(z5);
            boolean z6 = msqrdGLConfig.A0H;
            c4mk.A16("uses_hand_tracker");
            c4mk.A1D(z6);
            boolean z7 = msqrdGLConfig.A0I;
            c4mk.A16("uses_location");
            c4mk.A1D(z7);
            boolean z8 = msqrdGLConfig.A0J;
            c4mk.A16("uses_segmentation");
            c4mk.A1D(z8);
            boolean z9 = msqrdGLConfig.A0K;
            c4mk.A16("uses_weather");
            c4mk.A1D(z9);
            boolean z10 = msqrdGLConfig.A0L;
            c4mk.A16("uses_world_tracker");
            c4mk.A1D(z10);
            boolean z11 = msqrdGLConfig.A0M;
            c4mk.A16("uses_x_ray");
            c4mk.A1D(z11);
            c4mk.A0j();
        }
    }

    public MsqrdGLConfig(I8A i8a, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Set set, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.A00 = f;
        this.A04 = str;
        this.A02 = immutableList;
        this.A0C = z;
        this.A0D = z2;
        C2N6.A07(str2, "id");
        this.A05 = str2;
        this.A06 = str3;
        C2N6.A07(immutableList2, "instructions");
        this.A03 = immutableList2;
        this.A0E = z3;
        this.A07 = str4;
        this.A01 = i8a;
        this.A08 = str5;
        this.A09 = str6;
        C2N6.A07(str7, "renderKey");
        this.A0A = str7;
        this.A0F = z4;
        this.A0G = z5;
        this.A0H = z6;
        this.A0I = z7;
        this.A0J = z8;
        this.A0K = z9;
        this.A0L = z10;
        this.A0M = z11;
        this.A0B = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public I8A A00() {
        if (this.A0B.contains("maskModel")) {
            return this.A01;
        }
        if (A0N == null) {
            synchronized (this) {
                if (A0N == null) {
                    Object obj = HTY.A01;
                    I8A i8a = (I8A) ((C64Z) C58482jf.A00().newTreeBuilder("NativeMask", C64Z.class, -493292361)).getResult(I8A.class, -493292361);
                    C24750yX.A0C(i8a);
                    A0N = i8a;
                }
            }
        }
        return A0N;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsqrdGLConfig) {
                MsqrdGLConfig msqrdGLConfig = (MsqrdGLConfig) obj;
                if (this.A00 != msqrdGLConfig.A00 || !C24750yX.areEqual(this.A04, msqrdGLConfig.A04) || !C24750yX.areEqual(this.A02, msqrdGLConfig.A02) || this.A0C != msqrdGLConfig.A0C || this.A0D != msqrdGLConfig.A0D || !C24750yX.areEqual(this.A05, msqrdGLConfig.A05) || !C24750yX.areEqual(this.A06, msqrdGLConfig.A06) || !C24750yX.areEqual(this.A03, msqrdGLConfig.A03) || this.A0E != msqrdGLConfig.A0E || !C24750yX.areEqual(this.A07, msqrdGLConfig.A07) || !C24750yX.areEqual(A00(), msqrdGLConfig.A00()) || !C24750yX.areEqual(this.A08, msqrdGLConfig.A08) || !C24750yX.areEqual(this.A09, msqrdGLConfig.A09) || !C24750yX.areEqual(this.A0A, msqrdGLConfig.A0A) || this.A0F != msqrdGLConfig.A0F || this.A0G != msqrdGLConfig.A0G || this.A0H != msqrdGLConfig.A0H || this.A0I != msqrdGLConfig.A0I || this.A0J != msqrdGLConfig.A0J || this.A0K != msqrdGLConfig.A0K || this.A0L != msqrdGLConfig.A0L || this.A0M != msqrdGLConfig.A0M) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(A00(), C2N6.A04(this.A07, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A04, Float.floatToIntBits(this.A00) + 31)), this.A0C), this.A0D)))), this.A0E)))))), this.A0F), this.A0G), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        C18P.A10(parcel, this.A04);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A0A(parcel, immutableList);
        }
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        NQ3.A0A(parcel, this.A03);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A10(parcel, this.A07);
        I8A i8a = this.A01;
        if (i8a == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, i8a);
        }
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
