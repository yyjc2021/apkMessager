package com.facebook.photos.creativeediting.utilities.rendermodel;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class RenderInfo {
    public final int A00;
    public final int A01;
    public final ImmutableList A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #0 {Exception -> 0x0066, blocks: (B:3:0x0006, B:5:0x000e, B:18:0x0040, B:20:0x0048, B:24:0x005c, B:12:0x0026, B:14:0x002e, B:15:0x0033, B:17:0x003b, B:21:0x0053), top: B:30:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -368723401) {
                            if (iHashCode != 2073270) {
                                if (iHashCode == 1324711382 && strA0q.equals("photo_overlay_item_render_info_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, PhotoOverlayItemRenderInfo.class);
                                    C2N6.A07(immutableListM410of, "photoOverlayItemRenderInfoList");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("bitmap_width")) {
                                iA1y2 = abstractC78133k5.A1y();
                            }
                        } else if (strA0q.equals("bitmap_height")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RenderInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new RenderInfo(immutableListM410of, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RenderInfo renderInfo = (RenderInfo) obj;
            c4mk.A0m();
            int i = renderInfo.A00;
            c4mk.A16("bitmap_height");
            c4mk.A0q(i);
            int i2 = renderInfo.A01;
            c4mk.A16("bitmap_width");
            c4mk.A0q(i2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "photo_overlay_item_render_info_list", renderInfo.A02);
            c4mk.A0j();
        }
    }

    public RenderInfo(ImmutableList immutableList, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        C2N6.A07(immutableList, "photoOverlayItemRenderInfoList");
        this.A02 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RenderInfo) {
                RenderInfo renderInfo = (RenderInfo) obj;
                if (this.A00 != renderInfo.A00 || this.A01 != renderInfo.A01 || !C24750yX.areEqual(this.A02, renderInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, ((this.A00 + 31) * 31) + this.A01);
    }
}
