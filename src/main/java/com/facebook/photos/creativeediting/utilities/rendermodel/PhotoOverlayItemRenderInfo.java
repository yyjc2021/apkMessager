package com.facebook.photos.creativeediting.utilities.rendermodel;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.MGI;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class PhotoOverlayItemRenderInfo {
    public static volatile MGI A0E;
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final String A09;
    public final String A0A;
    public final boolean A0B;
    public final MGI A0C;
    public final Set A0D;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:3:0x0012, B:5:0x001c, B:6:0x0024, B:7:0x0027, B:11:0x0034, B:13:0x003c, B:14:0x0041, B:16:0x0049, B:17:0x004e, B:19:0x0056, B:20:0x005b, B:22:0x0064, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0083, B:31:0x008c, B:32:0x0091, B:34:0x0099, B:35:0x009e, B:37:0x00a6, B:38:0x00b8, B:40:0x00c0, B:41:0x00c6, B:43:0x00ce, B:44:0x00d4, B:46:0x00dc, B:47:0x00e2, B:49:0x00ea, B:8:0x002a), top: B:55:0x0012 }] */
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
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            MGI mgi = null;
            float fA1e5 = 0.0f;
            String strA04 = null;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -852420850:
                                if (!strA0q.equals("center_x")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -852420849:
                                if (strA0q.equals("center_y")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -651570263:
                                if (strA0q.equals("offset_top")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA0q.equals("unique_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -368723401:
                                if (strA0q.equals("bitmap_height")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -4561853:
                                if (strA0q.equals("rotate_degrees")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2073270:
                                if (strA0q.equals("bitmap_width")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 210295735:
                                if (strA0q.equals("overlay_item_type")) {
                                    mgi = (MGI) AbstractC39481nm.A03(abstractC78133k5, c4mv, MGI.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(mgi, "overlayItemType", hashSetA0x);
                                    break;
                                }
                                break;
                            case 904171376:
                                if (strA0q.equals("offset_right")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1275910195:
                                if (strA0q.equals("offset_left")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1807382359:
                                if (strA0q.equals("offset_bottom")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 2034544858:
                                if (strA0q.equals("is_frame_item")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PhotoOverlayItemRenderInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new PhotoOverlayItemRenderInfo(mgi, strA04, strA042, hashSetA0x, fA1e, fA1e2, fA1e3, fA1e4, fA1e5, iA1y, iA1y2, iA1y3, iA1y4, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PhotoOverlayItemRenderInfo photoOverlayItemRenderInfo = (PhotoOverlayItemRenderInfo) obj;
            c4mk.A0m();
            int i = photoOverlayItemRenderInfo.A05;
            c4mk.A16("bitmap_height");
            c4mk.A0q(i);
            int i2 = photoOverlayItemRenderInfo.A06;
            c4mk.A16("bitmap_width");
            c4mk.A0q(i2);
            int i3 = photoOverlayItemRenderInfo.A07;
            c4mk.A16("center_x");
            c4mk.A0q(i3);
            int i4 = photoOverlayItemRenderInfo.A08;
            c4mk.A16("center_y");
            c4mk.A0q(i4);
            boolean z = photoOverlayItemRenderInfo.A0B;
            c4mk.A16("is_frame_item");
            c4mk.A1D(z);
            float f = photoOverlayItemRenderInfo.A00;
            c4mk.A16("offset_bottom");
            c4mk.A0p(f);
            float f2 = photoOverlayItemRenderInfo.A01;
            c4mk.A16("offset_left");
            c4mk.A0p(f2);
            float f3 = photoOverlayItemRenderInfo.A02;
            c4mk.A16("offset_right");
            c4mk.A0p(f3);
            float f4 = photoOverlayItemRenderInfo.A03;
            c4mk.A16("offset_top");
            c4mk.A0p(f4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, photoOverlayItemRenderInfo.A00(), "overlay_item_type");
            float f5 = photoOverlayItemRenderInfo.A04;
            c4mk.A16("rotate_degrees");
            c4mk.A0p(f5);
            AbstractC39481nm.A0E(c4mk, "unique_id", photoOverlayItemRenderInfo.A09);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, photoOverlayItemRenderInfo.A0A);
            c4mk.A0j();
        }
    }

    public PhotoOverlayItemRenderInfo(MGI mgi, String str, String str2, Set set, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4, boolean z) {
        this.A05 = i;
        this.A06 = i2;
        this.A07 = i3;
        this.A08 = i4;
        this.A0B = z;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A0C = mgi;
        this.A04 = f5;
        this.A09 = str;
        this.A0A = str2;
        this.A0D = Collections.unmodifiableSet(set);
    }

    public MGI A00() {
        if (this.A0D.contains("overlayItemType")) {
            return this.A0C;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = MGI.A05;
                }
            }
        }
        return A0E;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhotoOverlayItemRenderInfo) {
                PhotoOverlayItemRenderInfo photoOverlayItemRenderInfo = (PhotoOverlayItemRenderInfo) obj;
                if (this.A05 != photoOverlayItemRenderInfo.A05 || this.A06 != photoOverlayItemRenderInfo.A06 || this.A07 != photoOverlayItemRenderInfo.A07 || this.A08 != photoOverlayItemRenderInfo.A08 || this.A0B != photoOverlayItemRenderInfo.A0B || this.A00 != photoOverlayItemRenderInfo.A00 || this.A01 != photoOverlayItemRenderInfo.A01 || this.A02 != photoOverlayItemRenderInfo.A02 || this.A03 != photoOverlayItemRenderInfo.A03 || A00() != photoOverlayItemRenderInfo.A00() || this.A04 != photoOverlayItemRenderInfo.A04 || !C24750yX.areEqual(this.A09, photoOverlayItemRenderInfo.A09) || !C24750yX.areEqual(this.A0A, photoOverlayItemRenderInfo.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, AbstractC36440HSv.A05((AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A02(((((((this.A05 + 31) * 31) + this.A06) * 31) + this.A07) * 31) + this.A08, this.A0B), this.A00), this.A01), this.A02), this.A03) * 31) + AbstractC165647oU.A08(A00()), this.A04)));
    }
}
