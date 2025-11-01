package com.facebook.ipc.inspiration.model.zoomcrop;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationZoomCropParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(83);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x00c6, TryCatch #0 {Exception -> 0x00c6, blocks: (B:3:0x000e, B:5:0x0016, B:6:0x001e, B:7:0x0021, B:11:0x002e, B:13:0x0036, B:14:0x003b, B:16:0x0043, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0062, B:25:0x006a, B:26:0x006f, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:32:0x0089, B:34:0x0091, B:35:0x0096, B:37:0x009e, B:38:0x00a3, B:40:0x00ac, B:41:0x00b2, B:43:0x00ba, B:8:0x0024), top: B:49:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            float fA1e = 0.0f;
            int iA1y = 0;
            int iA1y2 = 0;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 1.0f;
            float fA1e5 = 1.0f;
            float fA1e6 = 1.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2046308589:
                                if (!strA0q.equals("is_auto_apply")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1817104942:
                                if (strA0q.equals("left_percentage")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1686524421:
                                if (strA0q.equals("is_requesting_reset_toggle")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -755984436:
                                if (strA0q.equals("offset_x")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -755984435:
                                if (strA0q.equals("offset_y")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -558265746:
                                if (strA0q.equals("auto_zoom_scale")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    fA1e6 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 349534606:
                                if (strA0q.equals("full_zoom_scale")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 499015035:
                                if (strA0q.equals("is_smart_crop")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 964805478:
                                if (strA0q.equals("rotation_degrees")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationZoomCropParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationZoomCropParams(fA1e4, fA1e5, fA1e, fA1e2, fA1e6, fA1e3, iA1y, iA1y2, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationZoomCropParams inspirationZoomCropParams = (InspirationZoomCropParams) obj;
            c4mk.A0m();
            float f = inspirationZoomCropParams.A00;
            c4mk.A16("auto_zoom_scale");
            c4mk.A0p(f);
            float f2 = inspirationZoomCropParams.A01;
            c4mk.A16("full_zoom_scale");
            c4mk.A0p(f2);
            boolean z = inspirationZoomCropParams.A08;
            c4mk.A16("is_auto_apply");
            c4mk.A1D(z);
            boolean z2 = inspirationZoomCropParams.A09;
            c4mk.A16("is_requesting_reset_toggle");
            c4mk.A1D(z2);
            boolean z3 = inspirationZoomCropParams.A0A;
            c4mk.A16("is_smart_crop");
            c4mk.A1D(z3);
            float f3 = inspirationZoomCropParams.A02;
            c4mk.A16("left_percentage");
            c4mk.A0p(f3);
            int i = inspirationZoomCropParams.A06;
            c4mk.A16("offset_x");
            c4mk.A0q(i);
            int i2 = inspirationZoomCropParams.A07;
            c4mk.A16("offset_y");
            c4mk.A0q(i2);
            float f4 = inspirationZoomCropParams.A03;
            c4mk.A16("rotation_degrees");
            c4mk.A0p(f4);
            float f5 = inspirationZoomCropParams.A04;
            c4mk.A16("scale");
            c4mk.A0p(f5);
            AbstractC44814L6t.A1M(c4mk, "top_percentage", inspirationZoomCropParams.A05);
        }
    }

    public InspirationZoomCropParams(float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, boolean z, boolean z2, boolean z3) {
        this.A00 = f;
        this.A01 = f2;
        this.A08 = z;
        this.A09 = z2;
        this.A0A = z3;
        this.A02 = f3;
        this.A06 = i;
        this.A07 = i2;
        this.A03 = f4;
        this.A04 = f5;
        this.A05 = f6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationZoomCropParams) {
                InspirationZoomCropParams inspirationZoomCropParams = (InspirationZoomCropParams) obj;
                if (this.A00 != inspirationZoomCropParams.A00 || this.A01 != inspirationZoomCropParams.A01 || this.A08 != inspirationZoomCropParams.A08 || this.A09 != inspirationZoomCropParams.A09 || this.A0A != inspirationZoomCropParams.A0A || this.A02 != inspirationZoomCropParams.A02 || this.A06 != inspirationZoomCropParams.A06 || this.A07 != inspirationZoomCropParams.A07 || this.A03 != inspirationZoomCropParams.A03 || this.A04 != inspirationZoomCropParams.A04 || this.A05 != inspirationZoomCropParams.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05((((AbstractC36440HSv.A05(C2N6.A02(C2N6.A02(C2N6.A02(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A08), this.A09), this.A0A), this.A02) * 31) + this.A06) * 31) + this.A07, this.A03), this.A04), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeFloat(this.A02);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A07);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A05);
    }
}
