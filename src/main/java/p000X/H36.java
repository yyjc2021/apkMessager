package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H36 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer durationMs;
    public Integer height;
    public Integer loopCount;
    public Integer rotation;
    public EnumC32571FPv source;
    public String thumbnailUri;
    public String videoUri;
    public Integer width;
    public static final C58942lE A07 = ECF.A0z(Property.ICON_TEXT_FIT_WIDTH, (byte) 8, 1);
    public static final C58942lE A01 = ECK.A0v(Property.ICON_TEXT_FIT_HEIGHT, (byte) 8);
    public static final C58942lE A00 = ECK.A0w("durationMs", (byte) 8);
    public static final C58942lE A05 = ECF.A0z("thumbnailUri", (byte) 11, 4);
    public static final C58942lE A06 = ECH.A0Y("videoUri", (byte) 11);
    public static final C58942lE A04 = ECH.A0Z(Property.SYMBOL_Z_ORDER_SOURCE, (byte) 8);
    public static final C58942lE A03 = ECH.A0a("rotation", (byte) 8);
    public static final C58942lE A02 = new C58942lE("loopCount", (byte) 8, 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.width != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.width);
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.height);
        }
        if (this.durationMs != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.durationMs);
        }
        if (this.thumbnailUri != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.thumbnailUri);
        }
        if (this.videoUri != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.videoUri);
        }
        if (this.source != null) {
            abstractC30253EFc.A0y(A04);
            EnumC32571FPv enumC32571FPv = this.source;
            abstractC30253EFc.A0w(enumC32571FPv == null ? 0 : enumC32571FPv.value);
        }
        if (this.rotation != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.rotation);
        }
        if (this.loopCount != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.loopCount);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H36) {
                    H36 h36 = (H36) obj;
                    Integer num = this.width;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = h36.width;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Integer num3 = this.height;
                        boolean zA1S2 = AnonymousClass001.A1S(num3);
                        Integer num4 = h36.height;
                        if (GTE.A0A(num3, num4, zA1S2, AnonymousClass001.A1S(num4))) {
                            Integer num5 = this.durationMs;
                            boolean zA1S3 = AnonymousClass001.A1S(num5);
                            Integer num6 = h36.durationMs;
                            if (GTE.A0A(num5, num6, zA1S3, AnonymousClass001.A1S(num6))) {
                                String str = this.thumbnailUri;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = h36.thumbnailUri;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    String str3 = this.videoUri;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = h36.videoUri;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        EnumC32571FPv enumC32571FPv = this.source;
                                        boolean zA1S6 = AnonymousClass001.A1S(enumC32571FPv);
                                        EnumC32571FPv enumC32571FPv2 = h36.source;
                                        if (GTE.A06(enumC32571FPv, enumC32571FPv2, zA1S6, AnonymousClass001.A1S(enumC32571FPv2))) {
                                            Integer num7 = this.rotation;
                                            boolean zA1S7 = AnonymousClass001.A1S(num7);
                                            Integer num8 = h36.rotation;
                                            if (GTE.A0A(num7, num8, zA1S7, AnonymousClass001.A1S(num8))) {
                                                Integer num9 = this.loopCount;
                                                boolean zA1S8 = AnonymousClass001.A1S(num9);
                                                Integer num10 = h36.loopCount;
                                                if (!GTE.A0A(num9, num10, zA1S8, AnonymousClass001.A1S(num10))) {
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
        return Arrays.deepHashCode(new Object[]{this.width, this.height, this.durationMs, this.thumbnailUri, this.videoUri, this.source, this.rotation, this.loopCount});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
