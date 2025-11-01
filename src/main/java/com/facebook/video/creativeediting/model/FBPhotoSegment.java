package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBPhotoSegment implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(83);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public FBLayoutTransform A05;
    public FBLayoutTransform A06;
    public FBMask A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public Boolean A0C;
    public Boolean A0D;
    public Integer A0E;
    public Integer A0F;
    public Integer A0G;
    public Integer A0H;
    public Integer A0I;
    public Integer A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0045 A[Catch: Exception -> 0x01fb, TryCatch #0 {Exception -> 0x01fb, blocks: (B:3:0x002e, B:5:0x0038, B:6:0x0042, B:7:0x0045, B:11:0x0052, B:13:0x005a, B:14:0x005f, B:16:0x0067, B:17:0x0070, B:19:0x0078, B:20:0x007d, B:22:0x0086, B:23:0x008b, B:25:0x0093, B:26:0x0098, B:28:0x00a0, B:29:0x00a7, B:31:0x00af, B:32:0x00b4, B:34:0x00bd, B:35:0x00c4, B:37:0x00cc, B:38:0x00d4, B:40:0x00dd, B:41:0x00e3, B:43:0x00ec, B:44:0x00f2, B:46:0x00fa, B:47:0x0100, B:49:0x0109, B:50:0x010f, B:52:0x0117, B:53:0x0121, B:55:0x0129, B:56:0x012f, B:58:0x0138, B:59:0x013e, B:61:0x0146, B:62:0x014c, B:64:0x0154, B:65:0x015a, B:67:0x0162, B:68:0x0168, B:70:0x0170, B:71:0x017a, B:73:0x0183, B:74:0x0189, B:76:0x0192, B:77:0x0198, B:79:0x01a0, B:80:0x01a6, B:82:0x01ae, B:83:0x01b9, B:85:0x01c1, B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01dd, B:92:0x01e3, B:94:0x01eb, B:8:0x0048), top: B:100:0x002e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            ImmutableList immutableListA01 = null;
            int iA1y = 0;
            FBLayoutTransform fBLayoutTransform = null;
            FBLayoutTransform fBLayoutTransform2 = null;
            int iA1y2 = 0;
            boolean zA1S = false;
            Boolean boolA0h = null;
            Boolean boolA0h2 = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            FBMask fBMask = null;
            ImmutableList immutableListA012 = null;
            ImmutableList immutableListA013 = null;
            Integer numA0l2 = null;
            Integer numA0l3 = null;
            int iA1y3 = 0;
            ImmutableList immutableListA014 = null;
            Integer numA0l4 = null;
            String strA04 = null;
            Integer numA0l5 = null;
            String strA042 = null;
            String strA043 = null;
            Integer numA0l6 = null;
            int iA1y4 = 0;
            int iA1y5 = -1;
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1937839566:
                                if (!strA0q.equals("mask_keyframes")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBMaskKeyframe.class);
                                    break;
                                }
                            case -1499874987:
                                if (strA0q.equals("is_reels_overlay")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1451088956:
                                if (strA0q.equals("is_overlapping_transition_segment")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1399009967:
                                if (strA0q.equals("is_auto_enhance_applied")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1316408056:
                                if (strA0q.equals("file_path")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "filePath");
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1104119464:
                                if (strA0q.equals("video_effect_filter_id")) {
                                    numA0l6 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1061235957:
                                if (strA0q.equals("transition_in_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -987496864:
                                if (strA0q.equals("fb_crop_transform")) {
                                    fBLayoutTransform = (FBLayoutTransform) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBLayoutTransform.class);
                                    break;
                                }
                                break;
                            case -958105457:
                                if (strA0q.equals("reels_overlay_end_time_in_main_video_ms")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -947936213:
                                if (strA0q.equals("is_remote_url")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -753448353:
                                if (strA0q.equals("is_hidden")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -53303088:
                                if (strA0q.equals("transition_out_duration_in_ms")) {
                                    numA0l5 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 3344108:
                                if (strA0q.equals("mask")) {
                                    fBMask = (FBMask) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBMask.class);
                                    break;
                                }
                                break;
                            case 3601339:
                                if (strA0q.equals("uuid")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 55068821:
                                if (strA0q.equals("duration_in_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 98412165:
                                if (strA0q.equals("transition_in_duration_in_ms")) {
                                    numA0l4 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 263995537:
                                if (strA0q.equals("opacity_keyframes")) {
                                    immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBOpacityKeyframe.class);
                                    break;
                                }
                                break;
                            case 561426098:
                                if (strA0q.equals("transform_keyframes")) {
                                    immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBTransformKeyframe.class);
                                    break;
                                }
                                break;
                            case 1276970518:
                                if (strA0q.equals("reels_overlay_start_time_in_main_video_ms")) {
                                    numA0l3 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1513709782:
                                if (strA0q.equals("crop_keyframes")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBCropKeyframe.class);
                                    break;
                                }
                                break;
                            case 1584681990:
                                if (strA0q.equals("is_ghost_track")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1640279510:
                                if (strA0q.equals("transition_out_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1692523878:
                                if (strA0q.equals("color_filter_id")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1692850618:
                                if (strA0q.equals("fb_layout_transform")) {
                                    fBLayoutTransform2 = (FBLayoutTransform) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBLayoutTransform.class);
                                    break;
                                }
                                break;
                            case 1860737858:
                                if (strA0q.equals("auto_enhance_strength")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBPhotoSegment.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBPhotoSegment(fBLayoutTransform, fBLayoutTransform2, fBMask, immutableListA01, immutableListA012, immutableListA013, immutableListA014, boolA0h, boolA0h2, numA0l, numA0l2, numA0l3, numA0l4, numA0l5, numA0l6, strA044, strA04, strA042, strA043, iA1y5, iA1y, iA1y2, iA1y3, iA1y4, zA1S, zA1S2, zA1S3, zA1S4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBPhotoSegment fBPhotoSegment = (FBPhotoSegment) obj;
            c4mk.A0m();
            int i = fBPhotoSegment.A00;
            c4mk.A16("auto_enhance_strength");
            c4mk.A0q(i);
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0E, "color_filter_id");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "crop_keyframes", fBPhotoSegment.A08);
            int i2 = fBPhotoSegment.A01;
            c4mk.A16("duration_in_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBPhotoSegment.A05, "fb_crop_transform");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBPhotoSegment.A06, "fb_layout_transform");
            AbstractC39481nm.A0E(c4mk, "file_path", fBPhotoSegment.A0K);
            int i3 = fBPhotoSegment.A02;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i3);
            boolean z = fBPhotoSegment.A0O;
            c4mk.A16("is_auto_enhance_applied");
            c4mk.A1D(z);
            AbstractC39481nm.A09(c4mk, fBPhotoSegment.A0C, "is_ghost_track");
            AbstractC39481nm.A09(c4mk, fBPhotoSegment.A0D, "is_hidden");
            boolean z2 = fBPhotoSegment.A0P;
            c4mk.A16("is_overlapping_transition_segment");
            c4mk.A1D(z2);
            boolean z3 = fBPhotoSegment.A0Q;
            c4mk.A16("is_reels_overlay");
            c4mk.A1D(z3);
            boolean z4 = fBPhotoSegment.A0R;
            c4mk.A16("is_remote_url");
            c4mk.A1D(z4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBPhotoSegment.A07, "mask");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "mask_keyframes", fBPhotoSegment.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "opacity_keyframes", fBPhotoSegment.A0A);
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0F, "reels_overlay_end_time_in_main_video_ms");
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0G, "reels_overlay_start_time_in_main_video_ms");
            int i4 = fBPhotoSegment.A03;
            c4mk.A16("rotation");
            c4mk.A0q(i4);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "transform_keyframes", fBPhotoSegment.A0B);
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0H, "transition_in_duration_in_ms");
            AbstractC39481nm.A0E(c4mk, "transition_in_id", fBPhotoSegment.A0L);
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0I, "transition_out_duration_in_ms");
            AbstractC39481nm.A0E(c4mk, "transition_out_id", fBPhotoSegment.A0M);
            AbstractC39481nm.A0E(c4mk, "uuid", fBPhotoSegment.A0N);
            AbstractC39481nm.A0C(c4mk, fBPhotoSegment.A0J, "video_effect_filter_id");
            ECK.A1W(c4mk, Property.ICON_TEXT_FIT_WIDTH, fBPhotoSegment.A04);
        }
    }

    public FBPhotoSegment(FBLayoutTransform fBLayoutTransform, FBLayoutTransform fBLayoutTransform2, FBMask fBMask, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A00 = i;
        this.A0E = num;
        this.A08 = immutableList;
        this.A01 = i2;
        this.A05 = fBLayoutTransform;
        this.A06 = fBLayoutTransform2;
        C2N6.A07(str, "filePath");
        this.A0K = str;
        this.A02 = i3;
        this.A0O = z;
        this.A0C = bool;
        this.A0D = bool2;
        this.A0P = z2;
        this.A0Q = z3;
        this.A0R = z4;
        this.A07 = fBMask;
        this.A09 = immutableList2;
        this.A0A = immutableList3;
        this.A0F = num2;
        this.A0G = num3;
        this.A03 = i4;
        this.A0B = immutableList4;
        this.A0H = num4;
        this.A0L = str2;
        this.A0I = num5;
        this.A0M = str3;
        this.A0N = str4;
        this.A0J = num6;
        this.A04 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBPhotoSegment) {
                FBPhotoSegment fBPhotoSegment = (FBPhotoSegment) obj;
                if (this.A00 != fBPhotoSegment.A00 || !C24750yX.areEqual(this.A0E, fBPhotoSegment.A0E) || !C24750yX.areEqual(this.A08, fBPhotoSegment.A08) || this.A01 != fBPhotoSegment.A01 || !C24750yX.areEqual(this.A05, fBPhotoSegment.A05) || !C24750yX.areEqual(this.A06, fBPhotoSegment.A06) || !C24750yX.areEqual(this.A0K, fBPhotoSegment.A0K) || this.A02 != fBPhotoSegment.A02 || this.A0O != fBPhotoSegment.A0O || !C24750yX.areEqual(this.A0C, fBPhotoSegment.A0C) || !C24750yX.areEqual(this.A0D, fBPhotoSegment.A0D) || this.A0P != fBPhotoSegment.A0P || this.A0Q != fBPhotoSegment.A0Q || this.A0R != fBPhotoSegment.A0R || !C24750yX.areEqual(this.A07, fBPhotoSegment.A07) || !C24750yX.areEqual(this.A09, fBPhotoSegment.A09) || !C24750yX.areEqual(this.A0A, fBPhotoSegment.A0A) || !C24750yX.areEqual(this.A0F, fBPhotoSegment.A0F) || !C24750yX.areEqual(this.A0G, fBPhotoSegment.A0G) || this.A03 != fBPhotoSegment.A03 || !C24750yX.areEqual(this.A0B, fBPhotoSegment.A0B) || !C24750yX.areEqual(this.A0H, fBPhotoSegment.A0H) || !C24750yX.areEqual(this.A0L, fBPhotoSegment.A0L) || !C24750yX.areEqual(this.A0I, fBPhotoSegment.A0I) || !C24750yX.areEqual(this.A0M, fBPhotoSegment.A0M) || !C24750yX.areEqual(this.A0N, fBPhotoSegment.A0N) || !C24750yX.areEqual(this.A0J, fBPhotoSegment.A0J) || this.A04 != fBPhotoSegment.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A0J, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0I, C2N6.A04(this.A0L, C2N6.A04(this.A0H, C2N6.A04(this.A0B, (C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A02((C2N6.A04(this.A0K, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A08, C2N6.A04(this.A0E, this.A00 + 31)) * 31) + this.A01))) * 31) + this.A02, this.A0O))), this.A0P), this.A0Q), this.A0R)))))) * 31) + this.A03))))))) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A0y(parcel, this.A0E);
        ImmutableList immutableList = this.A08;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((FBCropKeyframe) c4ggA16.next(), i);
            }
        }
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A05, i);
        C18P.A0w(parcel, this.A06, i);
        parcel.writeString(this.A0K);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0O ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0C);
        AbstractC93764aE.A0o(parcel, this.A0D);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        C18P.A0w(parcel, this.A07, i);
        ImmutableList immutableList2 = this.A09;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((FBMaskKeyframe) c4ggA162.next(), i);
            }
        }
        ImmutableList immutableList3 = this.A0A;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                parcel.writeParcelable((FBOpacityKeyframe) c4ggA163.next(), i);
            }
        }
        C18P.A0y(parcel, this.A0F);
        C18P.A0y(parcel, this.A0G);
        parcel.writeInt(this.A03);
        ImmutableList immutableList4 = this.A0B;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                parcel.writeParcelable((FBTransformKeyframe) c4ggA164.next(), i);
            }
        }
        C18P.A0y(parcel, this.A0H);
        C18P.A10(parcel, this.A0L);
        C18P.A0y(parcel, this.A0I);
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        C18P.A0y(parcel, this.A0J);
        parcel.writeInt(this.A04);
    }
}
