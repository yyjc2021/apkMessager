package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5I implements InterfaceC36431HSl, Serializable, Cloneable {
    public String height;
    public String rotation;
    public String width;
    public String xCoordinate;
    public String yCoordinate;
    public static final C58942lE A03 = ECF.A0z("xCoordinate", (byte) 11, 1);
    public static final C58942lE A04 = ECK.A0v("yCoordinate", (byte) 11);
    public static final C58942lE A02 = ECK.A0w(Property.ICON_TEXT_FIT_WIDTH, (byte) 11);
    public static final C58942lE A00 = ECH.A0X(Property.ICON_TEXT_FIT_HEIGHT, (byte) 11);
    public static final C58942lE A01 = ECH.A0Y("rotation", (byte) 11);

    public static H5I A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        String strA0l2 = null;
        String strA0l3 = null;
        String strA0l4 = null;
        String strA0l5 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5I h5i = new H5I();
                h5i.xCoordinate = strA0l2;
                h5i.yCoordinate = strA0l3;
                h5i.width = strA0l4;
                h5i.height = strA0l5;
                h5i.rotation = strA0l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5i.A01();
                return h5i;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s == 5 && b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 11) {
                            strA0l5 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 11) {
                        strA0l4 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l3 = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 11) {
                strA0l2 = abstractC30253EFc.A0l();
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    private void A01() {
        if (this.xCoordinate == null) {
            throw FEj.A02(this, "Required field 'xCoordinate' was not present! Struct: ");
        }
        if (this.yCoordinate == null) {
            throw FEj.A02(this, "Required field 'yCoordinate' was not present! Struct: ");
        }
        if (this.width == null) {
            throw FEj.A02(this, "Required field 'width' was not present! Struct: ");
        }
        if (this.height == null) {
            throw FEj.A02(this, "Required field 'height' was not present! Struct: ");
        }
        if (this.rotation == null) {
            throw FEj.A02(this, "Required field 'rotation' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A01();
        abstractC30253EFc.A0r();
        if (this.xCoordinate != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.xCoordinate);
        }
        if (this.yCoordinate != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.yCoordinate);
        }
        if (this.width != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.width);
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.height);
        }
        if (this.rotation != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.rotation);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5I) {
                    H5I h5i = (H5I) obj;
                    String str = this.xCoordinate;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h5i.xCoordinate;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.yCoordinate;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h5i.yCoordinate;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.width;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h5i.width;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                String str7 = this.height;
                                boolean zA1S4 = AnonymousClass001.A1S(str7);
                                String str8 = h5i.height;
                                if (GTE.A0D(str7, str8, zA1S4, AnonymousClass001.A1S(str8))) {
                                    String str9 = this.rotation;
                                    boolean zA1S5 = AnonymousClass001.A1S(str9);
                                    String str10 = h5i.rotation;
                                    if (!GTE.A0D(str9, str10, zA1S5, AnonymousClass001.A1S(str10))) {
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
