package p000X;

import com.facebook.location.platform.api.Location;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2F implements InterfaceC36431HSl, Serializable, Cloneable {
    public String accuracy;
    public String latitude;
    public String longitude;
    public static final C58942lE A01 = ECF.A0z(Location.LATITUDE, (byte) 11, 1);
    public static final C58942lE A02 = ECK.A0v("longitude", (byte) 11);
    public static final C58942lE A00 = ECK.A0w(Location.ACCURACY, (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.latitude != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.latitude);
        }
        if (this.longitude != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.longitude);
        }
        if (this.accuracy != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.accuracy);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2F) {
                    H2F h2f = (H2F) obj;
                    String str = this.latitude;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2f.latitude;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.longitude;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h2f.longitude;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.accuracy;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h2f.accuracy;
                            if (!GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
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
        return ECK.A06(this.latitude, this.longitude, this.accuracy);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
