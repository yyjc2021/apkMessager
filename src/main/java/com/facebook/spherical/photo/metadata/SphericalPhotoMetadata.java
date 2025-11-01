package com.facebook.spherical.photo.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SphericalPhotoMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(0);
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public double A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003d A[Catch: Exception -> 0x01a4, TryCatch #0 {Exception -> 0x01a4, blocks: (B:3:0x0028, B:5:0x0032, B:6:0x003a, B:7:0x003d, B:11:0x004a, B:13:0x0052, B:14:0x0057, B:16:0x005f, B:17:0x0064, B:19:0x006c, B:20:0x0071, B:22:0x0079, B:23:0x007e, B:25:0x0086, B:26:0x008b, B:28:0x0093, B:29:0x0098, B:31:0x00a0, B:32:0x00a5, B:34:0x00ad, B:35:0x00b2, B:37:0x00ba, B:38:0x00bf, B:40:0x00c7, B:41:0x00cd, B:43:0x00d5, B:44:0x00db, B:46:0x00e3, B:47:0x00e9, B:49:0x00f1, B:50:0x00f7, B:52:0x00ff, B:53:0x0105, B:55:0x010d, B:56:0x0113, B:58:0x011b, B:59:0x0121, B:61:0x0129, B:62:0x012f, B:64:0x0137, B:65:0x013d, B:67:0x0145, B:68:0x014b, B:70:0x0153, B:8:0x0040), top: B:76:0x0028 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            int iA1y3 = 0;
            int iA1y4 = 0;
            boolean zA1S = false;
            int iA1y5 = 0;
            int iA1y6 = 0;
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            double dA123 = 0.0d;
            double dA124 = 0.0d;
            double dA125 = 0.0d;
            double dA126 = 0.0d;
            double dA127 = 0.0d;
            double dA128 = 0.0d;
            int iA1y7 = 0;
            int iA1y8 = 0;
            String strA04 = null;
            String strA042 = null;
            int iA1y9 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1885321298:
                                if (!strA0q.equals("renderer_projection_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1776694701:
                                if (strA0q.equals("pose_roll_degrees")) {
                                    dA128 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -1564910829:
                                if (strA0q.equals("pre_process_crop_right_pixels")) {
                                    iA1y8 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1471772056:
                                if (strA0q.equals("full_pano_height_pixels")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1441983861:
                                if (strA0q.equals("initial_view_vertical_fov_degrees")) {
                                    dA125 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -1026007844:
                                if (strA0q.equals("cropped_area_image_width_pixels")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -954565497:
                                if (strA0q.equals("initial_vertical_fov_degrees")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -549666807:
                                if (strA0q.equals("cropped_area_top_pixels")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -294194827:
                                if (strA0q.equals("initial_horizontal_fov_degrees")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -240641476:
                                if (strA0q.equals("pose_heading_degrees")) {
                                    dA126 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -133910574:
                                if (strA0q.equals("estimated_metadata")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 231856623:
                                if (strA0q.equals("cropped_area_image_height_pixels")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 294580906:
                                if (strA0q.equals("segmentation_blob_count")) {
                                    iA1y9 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 419478771:
                                if (strA0q.equals("cropped_area_left_pixels")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 681389562:
                                if (strA0q.equals("pose_pitch_degrees")) {
                                    dA127 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 823760682:
                                if (strA0q.equals("projection_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1256977570:
                                if (strA0q.equals("pre_process_crop_left_pixels")) {
                                    iA1y7 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1657871849:
                                if (strA0q.equals("initial_view_pitch_degrees")) {
                                    dA124 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1855965803:
                                if (strA0q.equals("initial_view_heading_degrees")) {
                                    dA123 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1967077699:
                                if (strA0q.equals("full_pano_width_pixels")) {
                                    iA1y6 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SphericalPhotoMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SphericalPhotoMetadata sphericalPhotoMetadata = new SphericalPhotoMetadata();
            sphericalPhotoMetadata.A08 = iA1y;
            sphericalPhotoMetadata.A09 = iA1y2;
            sphericalPhotoMetadata.A0A = iA1y3;
            sphericalPhotoMetadata.A0B = iA1y4;
            sphericalPhotoMetadata.A0J = zA1S;
            sphericalPhotoMetadata.A0C = iA1y5;
            sphericalPhotoMetadata.A0D = iA1y6;
            sphericalPhotoMetadata.A00 = dA12;
            sphericalPhotoMetadata.A01 = dA122;
            sphericalPhotoMetadata.A02 = dA123;
            sphericalPhotoMetadata.A03 = dA124;
            sphericalPhotoMetadata.A04 = dA125;
            sphericalPhotoMetadata.A05 = dA126;
            sphericalPhotoMetadata.A06 = dA127;
            sphericalPhotoMetadata.A07 = dA128;
            sphericalPhotoMetadata.A0E = iA1y7;
            sphericalPhotoMetadata.A0F = iA1y8;
            sphericalPhotoMetadata.A0H = strA04;
            sphericalPhotoMetadata.A0I = strA042;
            sphericalPhotoMetadata.A0G = iA1y9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return sphericalPhotoMetadata;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SphericalPhotoMetadata sphericalPhotoMetadata = (SphericalPhotoMetadata) obj;
            c4mk.A0m();
            int i = sphericalPhotoMetadata.A08;
            c4mk.A16("cropped_area_image_height_pixels");
            c4mk.A0q(i);
            int i2 = sphericalPhotoMetadata.A09;
            c4mk.A16("cropped_area_image_width_pixels");
            c4mk.A0q(i2);
            int i3 = sphericalPhotoMetadata.A0A;
            c4mk.A16("cropped_area_left_pixels");
            c4mk.A0q(i3);
            int i4 = sphericalPhotoMetadata.A0B;
            c4mk.A16("cropped_area_top_pixels");
            c4mk.A0q(i4);
            boolean z = sphericalPhotoMetadata.A0J;
            c4mk.A16("estimated_metadata");
            c4mk.A1D(z);
            int i5 = sphericalPhotoMetadata.A0C;
            c4mk.A16("full_pano_height_pixels");
            c4mk.A0q(i5);
            int i6 = sphericalPhotoMetadata.A0D;
            c4mk.A16("full_pano_width_pixels");
            c4mk.A0q(i6);
            double d = sphericalPhotoMetadata.A00;
            c4mk.A16("initial_horizontal_fov_degrees");
            c4mk.A0o(d);
            double d2 = sphericalPhotoMetadata.A01;
            c4mk.A16("initial_vertical_fov_degrees");
            c4mk.A0o(d2);
            double d3 = sphericalPhotoMetadata.A02;
            c4mk.A16("initial_view_heading_degrees");
            c4mk.A0o(d3);
            double d4 = sphericalPhotoMetadata.A03;
            c4mk.A16("initial_view_pitch_degrees");
            c4mk.A0o(d4);
            double d5 = sphericalPhotoMetadata.A04;
            c4mk.A16("initial_view_vertical_fov_degrees");
            c4mk.A0o(d5);
            double d6 = sphericalPhotoMetadata.A05;
            c4mk.A16("pose_heading_degrees");
            c4mk.A0o(d6);
            double d7 = sphericalPhotoMetadata.A06;
            c4mk.A16("pose_pitch_degrees");
            c4mk.A0o(d7);
            double d8 = sphericalPhotoMetadata.A07;
            c4mk.A16("pose_roll_degrees");
            c4mk.A0o(d8);
            int i7 = sphericalPhotoMetadata.A0E;
            c4mk.A16("pre_process_crop_left_pixels");
            c4mk.A0q(i7);
            int i8 = sphericalPhotoMetadata.A0F;
            c4mk.A16("pre_process_crop_right_pixels");
            c4mk.A0q(i8);
            AbstractC39481nm.A0E(c4mk, "projection_type", sphericalPhotoMetadata.A0H);
            AbstractC39481nm.A0E(c4mk, "renderer_projection_type", sphericalPhotoMetadata.A0I);
            ECK.A1W(c4mk, "segmentation_blob_count", sphericalPhotoMetadata.A0G);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SphericalPhotoMetadata) {
                SphericalPhotoMetadata sphericalPhotoMetadata = (SphericalPhotoMetadata) obj;
                if (this.A08 != sphericalPhotoMetadata.A08 || this.A09 != sphericalPhotoMetadata.A09 || this.A0A != sphericalPhotoMetadata.A0A || this.A0B != sphericalPhotoMetadata.A0B || this.A0J != sphericalPhotoMetadata.A0J || this.A0C != sphericalPhotoMetadata.A0C || this.A0D != sphericalPhotoMetadata.A0D || this.A00 != sphericalPhotoMetadata.A00 || this.A01 != sphericalPhotoMetadata.A01 || this.A02 != sphericalPhotoMetadata.A02 || this.A03 != sphericalPhotoMetadata.A03 || this.A04 != sphericalPhotoMetadata.A04 || this.A05 != sphericalPhotoMetadata.A05 || this.A06 != sphericalPhotoMetadata.A06 || this.A07 != sphericalPhotoMetadata.A07 || this.A0E != sphericalPhotoMetadata.A0E || this.A0F != sphericalPhotoMetadata.A0F || !C24750yX.areEqual(this.A0H, sphericalPhotoMetadata.A0H) || !C24750yX.areEqual(this.A0I, sphericalPhotoMetadata.A0I) || this.A0G != sphericalPhotoMetadata.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A0I, C2N6.A04(this.A0H, (((C2N6.A00(this.A07, C2N6.A00(this.A06, C2N6.A00(this.A05, C2N6.A00(this.A04, C2N6.A00(this.A03, C2N6.A00(this.A02, C2N6.A00(this.A01, C2N6.A00(this.A00, (((C2N6.A02(((((((this.A08 + 31) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A0B, this.A0J) * 31) + this.A0C) * 31) + this.A0D)))))))) * 31) + this.A0E) * 31) + this.A0F)) * 31) + this.A0G;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A0B);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0D);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeDouble(this.A02);
        parcel.writeDouble(this.A03);
        parcel.writeDouble(this.A04);
        parcel.writeDouble(this.A05);
        parcel.writeDouble(this.A06);
        parcel.writeDouble(this.A07);
        parcel.writeInt(this.A0E);
        parcel.writeInt(this.A0F);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        parcel.writeInt(this.A0G);
    }
}
