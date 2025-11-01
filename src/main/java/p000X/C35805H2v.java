package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35805H2v implements InterfaceC36431HSl, Serializable, Cloneable {
    public Float height;
    public Boolean isPinned;
    public Float rotation;
    public Float width;

    /* renamed from: x */
    public Float f2004x;

    /* renamed from: y */
    public Float f2005y;

    /* renamed from: z */
    public Float f2006z;
    public static final C58942lE A04 = ECF.A0z("x", (byte) 19, 1);
    public static final C58942lE A05 = ECF.A0z("y", (byte) 19, 2);
    public static final C58942lE A06 = ECK.A0w("z", (byte) 19);
    public static final C58942lE A00 = ECH.A0X(Property.ICON_TEXT_FIT_HEIGHT, (byte) 19);
    public static final C58942lE A03 = ECH.A0Y(Property.ICON_TEXT_FIT_WIDTH, (byte) 19);
    public static final C58942lE A02 = ECH.A0Z("rotation", (byte) 19);
    public static final C58942lE A01 = ECH.A0a("isPinned", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.f2004x != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.f2004x);
        }
        if (this.f2005y != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.f2005y);
        }
        if (this.f2006z != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.f2006z);
        }
        if (this.height != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.height);
        }
        if (this.width != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.width);
        }
        if (this.rotation != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.rotation);
        }
        if (this.isPinned != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isPinned);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35805H2v) {
                    C35805H2v c35805H2v = (C35805H2v) obj;
                    Float f = this.f2004x;
                    boolean zA1S = AnonymousClass001.A1S(f);
                    Float f2 = c35805H2v.f2004x;
                    if (GTE.A09(f, f2, zA1S, AnonymousClass001.A1S(f2))) {
                        Float f3 = this.f2005y;
                        boolean zA1S2 = AnonymousClass001.A1S(f3);
                        Float f4 = c35805H2v.f2005y;
                        if (GTE.A09(f3, f4, zA1S2, AnonymousClass001.A1S(f4))) {
                            Float f5 = this.f2006z;
                            boolean zA1S3 = AnonymousClass001.A1S(f5);
                            Float f6 = c35805H2v.f2006z;
                            if (GTE.A09(f5, f6, zA1S3, AnonymousClass001.A1S(f6))) {
                                Float f7 = this.height;
                                boolean zA1S4 = AnonymousClass001.A1S(f7);
                                Float f8 = c35805H2v.height;
                                if (GTE.A09(f7, f8, zA1S4, AnonymousClass001.A1S(f8))) {
                                    Float f9 = this.width;
                                    boolean zA1S5 = AnonymousClass001.A1S(f9);
                                    Float f10 = c35805H2v.width;
                                    if (GTE.A09(f9, f10, zA1S5, AnonymousClass001.A1S(f10))) {
                                        Float f11 = this.rotation;
                                        boolean zA1S6 = AnonymousClass001.A1S(f11);
                                        Float f12 = c35805H2v.rotation;
                                        if (GTE.A09(f11, f12, zA1S6, AnonymousClass001.A1S(f12))) {
                                            Boolean bool = this.isPinned;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool);
                                            Boolean bool2 = c35805H2v.isPinned;
                                            if (!GTE.A07(bool, bool2, zA1S7, AnonymousClass001.A1S(bool2))) {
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
        return Arrays.deepHashCode(new Object[]{this.f2004x, this.f2005y, this.f2006z, this.height, this.width, this.rotation, this.isPinned});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
