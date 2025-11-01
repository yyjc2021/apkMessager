package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4Z implements InterfaceC36431HSl, Serializable, Cloneable {
    public Double height;
    public Double rotation;
    public Double width;
    public Double xCoordinate;
    public Double yCoordinate;
    public static final C58942lE A03 = ECF.A0z("xCoordinate", (byte) 4, 1);
    public static final C58942lE A04 = ECK.A0v("yCoordinate", (byte) 4);
    public static final C58942lE A02 = ECK.A0w(Property.ICON_TEXT_FIT_WIDTH, (byte) 4);
    public static final C58942lE A00 = new C58942lE(Property.ICON_TEXT_FIT_HEIGHT, (byte) 4, 4);
    public static final C58942lE A01 = ECH.A0Y("rotation", (byte) 4);

    public static void A00(H4Z h4z) {
        if (h4z.xCoordinate == null) {
            throw FEj.A02(h4z, "Required field 'xCoordinate' was not present! Struct: ");
        }
        if (h4z.yCoordinate == null) {
            throw FEj.A02(h4z, "Required field 'yCoordinate' was not present! Struct: ");
        }
        if (h4z.width == null) {
            throw FEj.A02(h4z, "Required field 'width' was not present! Struct: ");
        }
        if (h4z.height == null) {
            throw FEj.A02(h4z, "Required field 'height' was not present! Struct: ");
        }
        if (h4z.rotation == null) {
            throw FEj.A02(h4z, "Required field 'rotation' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.xCoordinate != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A0u(this.xCoordinate.doubleValue());
        }
        if (this.yCoordinate != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A0u(this.yCoordinate.doubleValue());
        }
        if (this.width != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A0u(this.width.doubleValue());
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0u(this.height.doubleValue());
        }
        if (this.rotation != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A0u(this.rotation.doubleValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4Z) {
                    H4Z h4z = (H4Z) obj;
                    Double d = this.xCoordinate;
                    boolean zA1S = AnonymousClass001.A1S(d);
                    Double d2 = h4z.xCoordinate;
                    if (GTE.A08(d, d2, zA1S, AnonymousClass001.A1S(d2))) {
                        Double d3 = this.yCoordinate;
                        boolean zA1S2 = AnonymousClass001.A1S(d3);
                        Double d4 = h4z.yCoordinate;
                        if (GTE.A08(d3, d4, zA1S2, AnonymousClass001.A1S(d4))) {
                            Double d5 = this.width;
                            boolean zA1S3 = AnonymousClass001.A1S(d5);
                            Double d6 = h4z.width;
                            if (GTE.A08(d5, d6, zA1S3, AnonymousClass001.A1S(d6))) {
                                Double d7 = this.height;
                                boolean zA1S4 = AnonymousClass001.A1S(d7);
                                Double d8 = h4z.height;
                                if (GTE.A08(d7, d8, zA1S4, AnonymousClass001.A1S(d8))) {
                                    Double d9 = this.rotation;
                                    boolean zA1S5 = AnonymousClass001.A1S(d9);
                                    Double d10 = h4z.rotation;
                                    if (!GTE.A08(d9, d10, zA1S5, AnonymousClass001.A1S(d10))) {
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
        return ECK.A08(this.xCoordinate, this.yCoordinate, this.width, this.height, this.rotation);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
