package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3X implements InterfaceC36431HSl, Serializable, Cloneable {
    public Map animatedImageURIMap;
    public String animatedImageURIMapFormat;
    public String blurredImageURI;
    public Integer height;
    public FPV imageSource;
    public Map imageURIMap;
    public String imageURIMapFormat;
    public byte[] miniPreview;
    public String rawImageURI;
    public String rawImageURIFormat;
    public Boolean renderAsSticker;
    public Integer width;
    public static final C58942lE A0B = ECF.A0z(Property.ICON_TEXT_FIT_WIDTH, (byte) 8, 1);
    public static final C58942lE A03 = ECF.A0z(Property.ICON_TEXT_FIT_HEIGHT, (byte) 8, 2);
    public static final C58942lE A05 = ECF.A0z("imageURIMap", DalvikInternals.IOPRIO_CLASS_SHIFT, 3);
    public static final C58942lE A04 = ECH.A0X("imageSource", (byte) 8);
    public static final C58942lE A09 = ECF.A0z("rawImageURI", (byte) 11, 5);
    public static final C58942lE A08 = ECH.A0Z("rawImageURIFormat", (byte) 11);
    public static final C58942lE A00 = ECH.A0a("animatedImageURIMap", DalvikInternals.IOPRIO_CLASS_SHIFT);
    public static final C58942lE A06 = ECF.A0z("imageURIMapFormat", (byte) 11, 8);
    public static final C58942lE A01 = ECH.A0b("animatedImageURIMapFormat", (byte) 11);
    public static final C58942lE A0A = ECF.A0z("renderAsSticker", (byte) 2, 10);
    public static final C58942lE A07 = new C58942lE("miniPreview", (byte) 11, 11);
    public static final C58942lE A02 = ECF.A0z("blurredImageURI", (byte) 11, 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.width != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.width);
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.height);
        }
        if (this.imageURIMap != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 8, (byte) 11, this.imageURIMap.size());
            Iterator itA12 = AnonymousClass001.A12(this.imageURIMap);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA12);
            }
        }
        if (this.imageSource != null) {
            abstractC30253EFc.A0y(A04);
            FPV fpv = this.imageSource;
            abstractC30253EFc.A0w(fpv == null ? 0 : fpv.value);
        }
        if (this.rawImageURI != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.rawImageURI);
        }
        if (this.rawImageURIFormat != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.rawImageURIFormat);
        }
        if (this.animatedImageURIMap != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 8, (byte) 11, this.animatedImageURIMap.size());
            Iterator itA122 = AnonymousClass001.A12(this.animatedImageURIMap);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA122);
            }
        }
        if (this.imageURIMapFormat != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.imageURIMapFormat);
        }
        if (this.animatedImageURIMapFormat != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.animatedImageURIMapFormat);
        }
        if (this.renderAsSticker != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.renderAsSticker);
        }
        if (this.miniPreview != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A15(this.miniPreview);
        }
        if (this.blurredImageURI != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.blurredImageURI);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3X) {
                    H3X h3x = (H3X) obj;
                    Integer num = this.width;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = h3x.width;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Integer num3 = this.height;
                        boolean zA1S2 = AnonymousClass001.A1S(num3);
                        Integer num4 = h3x.height;
                        if (GTE.A0A(num3, num4, zA1S2, AnonymousClass001.A1S(num4))) {
                            Map map = this.imageURIMap;
                            boolean zA1S3 = AnonymousClass001.A1S(map);
                            Map map2 = h3x.imageURIMap;
                            if (GTE.A0F(map, map2, zA1S3, AnonymousClass001.A1S(map2))) {
                                FPV fpv = this.imageSource;
                                boolean zA1S4 = AnonymousClass001.A1S(fpv);
                                FPV fpv2 = h3x.imageSource;
                                if (GTE.A06(fpv, fpv2, zA1S4, AnonymousClass001.A1S(fpv2))) {
                                    String str = this.rawImageURI;
                                    boolean zA1S5 = AnonymousClass001.A1S(str);
                                    String str2 = h3x.rawImageURI;
                                    if (GTE.A0D(str, str2, zA1S5, AnonymousClass001.A1S(str2))) {
                                        String str3 = this.rawImageURIFormat;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = h3x.rawImageURIFormat;
                                        if (GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
                                            Map map3 = this.animatedImageURIMap;
                                            boolean zA1S7 = AnonymousClass001.A1S(map3);
                                            Map map4 = h3x.animatedImageURIMap;
                                            if (GTE.A0F(map3, map4, zA1S7, AnonymousClass001.A1S(map4))) {
                                                String str5 = this.imageURIMapFormat;
                                                boolean zA1S8 = AnonymousClass001.A1S(str5);
                                                String str6 = h3x.imageURIMapFormat;
                                                if (GTE.A0D(str5, str6, zA1S8, AnonymousClass001.A1S(str6))) {
                                                    String str7 = this.animatedImageURIMapFormat;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str7);
                                                    String str8 = h3x.animatedImageURIMapFormat;
                                                    if (GTE.A0D(str7, str8, zA1S9, AnonymousClass001.A1S(str8))) {
                                                        Boolean bool = this.renderAsSticker;
                                                        boolean zA1S10 = AnonymousClass001.A1S(bool);
                                                        Boolean bool2 = h3x.renderAsSticker;
                                                        if (GTE.A07(bool, bool2, zA1S10, AnonymousClass001.A1S(bool2))) {
                                                            byte[] bArr = this.miniPreview;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bArr);
                                                            byte[] bArr2 = h3x.miniPreview;
                                                            if (!(AnonymousClass001.A1S(bArr2) ^ zA1S11) && (!zA1S11 || Arrays.equals(bArr, bArr2))) {
                                                                String str9 = this.blurredImageURI;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str9);
                                                                String str10 = h3x.blurredImageURI;
                                                                if (!GTE.A0D(str9, str10, zA1S12, AnonymousClass001.A1S(str10))) {
                                                                    return false;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.width, this.height, this.imageURIMap, this.imageSource, this.rawImageURI, this.rawImageURIFormat, this.animatedImageURIMap, this.imageURIMapFormat, this.animatedImageURIMapFormat, this.renderAsSticker, this.miniPreview, this.blurredImageURI});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
