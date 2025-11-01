package p000X;

import com.facebook.location.platform.api.Location;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H26 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String label;
    public Long latitude;
    public Long longitude;
    public static final C58942lE A01 = new C58942lE(Location.LATITUDE, HIL.A00(23), (byte) 10, 1);
    public static final C58942lE A02 = ECK.A11("longitude", HIL.A00(24), (byte) 10);
    public static final C58942lE A00 = ECK.A12("label", HIL.A00(25), (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.latitude == null) {
            throw FEj.A02(this, "Required field 'latitude' was not present! Struct: ");
        }
        if (this.longitude == null) {
            throw FEj.A02(this, "Required field 'longitude' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.latitude != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.latitude);
        }
        if (this.longitude != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.longitude);
        }
        if (this.label != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.label);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H26) {
                    H26 h26 = (H26) obj;
                    Long l = this.latitude;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h26.latitude;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.longitude;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h26.longitude;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            String str = this.label;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h26.label;
                            if (!GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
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
        return ECK.A06(this.latitude, this.longitude, this.label);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
