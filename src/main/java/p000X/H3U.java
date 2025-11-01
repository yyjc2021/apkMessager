package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3U implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer durationMs;
    public Integer height;
    public FPV imageSource;
    public Map imageURIMap;
    public String imageURIMapFormat;
    public EnumC32571FPv videoSource;
    public String videoThumbnailUri;
    public String videoUri;
    public String videoUriFallback;
    public EnumC32551FPb viewMode;
    public Integer width;
    public static final C58942lE A0A = ECF.A0z(Property.ICON_TEXT_FIT_WIDTH, (byte) 8, 1);
    public static final C58942lE A01 = ECK.A0v(Property.ICON_TEXT_FIT_HEIGHT, (byte) 8);
    public static final C58942lE A09 = ECK.A0w("viewMode", (byte) 8);
    public static final C58942lE A03 = ECF.A0z("imageURIMap", DalvikInternals.IOPRIO_CLASS_SHIFT, 4);
    public static final C58942lE A02 = ECH.A0Y("imageSource", (byte) 8);
    public static final C58942lE A04 = ECF.A0z("imageURIMapFormat", (byte) 11, 6);
    public static final C58942lE A00 = ECH.A0a("durationMs", (byte) 8);
    public static final C58942lE A06 = ECF.A0z("videoThumbnailUri", (byte) 11, 8);
    public static final C58942lE A08 = ECH.A0b("videoUri", (byte) 11);
    public static final C58942lE A05 = ECF.A0z("videoSource", (byte) 8, 10);
    public static final C58942lE A07 = new C58942lE("videoUriFallback", (byte) 11, 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.width != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.width);
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.height);
        }
        if (this.viewMode != null) {
            abstractC30253EFc.A0y(A09);
            EnumC32551FPb enumC32551FPb = this.viewMode;
            abstractC30253EFc.A0w(enumC32551FPb == null ? 0 : enumC32551FPb.value);
        }
        if (this.imageURIMap != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0a(abstractC30253EFc, this.imageURIMap);
            Iterator itA12 = AnonymousClass001.A12(this.imageURIMap);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA12);
            }
        }
        if (this.imageSource != null) {
            abstractC30253EFc.A0y(A02);
            FPV fpv = this.imageSource;
            abstractC30253EFc.A0w(fpv == null ? 0 : fpv.value);
        }
        if (this.imageURIMapFormat != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.imageURIMapFormat);
        }
        if (this.durationMs != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.durationMs);
        }
        if (this.videoThumbnailUri != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.videoThumbnailUri);
        }
        if (this.videoUri != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.videoUri);
        }
        if (this.videoSource != null) {
            abstractC30253EFc.A0y(A05);
            EnumC32571FPv enumC32571FPv = this.videoSource;
            abstractC30253EFc.A0w(enumC32571FPv != null ? enumC32571FPv.value : 0);
        }
        if (this.videoUriFallback != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.videoUriFallback);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3U) {
                    H3U h3u = (H3U) obj;
                    Integer num = this.width;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = h3u.width;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Integer num3 = this.height;
                        boolean zA1S2 = AnonymousClass001.A1S(num3);
                        Integer num4 = h3u.height;
                        if (GTE.A0A(num3, num4, zA1S2, AnonymousClass001.A1S(num4))) {
                            EnumC32551FPb enumC32551FPb = this.viewMode;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32551FPb);
                            EnumC32551FPb enumC32551FPb2 = h3u.viewMode;
                            if (GTE.A06(enumC32551FPb, enumC32551FPb2, zA1S3, AnonymousClass001.A1S(enumC32551FPb2))) {
                                Map map = this.imageURIMap;
                                boolean zA1S4 = AnonymousClass001.A1S(map);
                                Map map2 = h3u.imageURIMap;
                                if (GTE.A0F(map, map2, zA1S4, AnonymousClass001.A1S(map2))) {
                                    FPV fpv = this.imageSource;
                                    boolean zA1S5 = AnonymousClass001.A1S(fpv);
                                    FPV fpv2 = h3u.imageSource;
                                    if (GTE.A06(fpv, fpv2, zA1S5, AnonymousClass001.A1S(fpv2))) {
                                        String str = this.imageURIMapFormat;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = h3u.imageURIMapFormat;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            Integer num5 = this.durationMs;
                                            boolean zA1S7 = AnonymousClass001.A1S(num5);
                                            Integer num6 = h3u.durationMs;
                                            if (GTE.A0A(num5, num6, zA1S7, AnonymousClass001.A1S(num6))) {
                                                String str3 = this.videoThumbnailUri;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = h3u.videoThumbnailUri;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    String str5 = this.videoUri;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str5);
                                                    String str6 = h3u.videoUri;
                                                    if (GTE.A0D(str5, str6, zA1S9, AnonymousClass001.A1S(str6))) {
                                                        EnumC32571FPv enumC32571FPv = this.videoSource;
                                                        boolean zA1S10 = AnonymousClass001.A1S(enumC32571FPv);
                                                        EnumC32571FPv enumC32571FPv2 = h3u.videoSource;
                                                        if (GTE.A06(enumC32571FPv, enumC32571FPv2, zA1S10, AnonymousClass001.A1S(enumC32571FPv2))) {
                                                            String str7 = this.videoUriFallback;
                                                            boolean zA1S11 = AnonymousClass001.A1S(str7);
                                                            String str8 = h3u.videoUriFallback;
                                                            if (!GTE.A0D(str7, str8, zA1S11, AnonymousClass001.A1S(str8))) {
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
        return Arrays.deepHashCode(new Object[]{this.width, this.height, this.viewMode, this.imageURIMap, this.imageSource, this.imageURIMapFormat, this.durationMs, this.videoThumbnailUri, this.videoUri, this.videoSource, this.videoUriFallback});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
