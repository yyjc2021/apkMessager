package p000X;

import com.facebook.location.platform.api.Location;
import java.io.Serializable;

/* renamed from: X.H1r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35775H1r implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("address", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z(Location.LATITUDE, (byte) 8, 2);
    public static final C58942lE A02 = ECK.A0w("longitude", (byte) 8);
    public String address;
    public Integer latitude;
    public Integer longitude;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.address != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.address);
        }
        if (this.latitude != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.latitude);
        }
        if (this.longitude != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.longitude);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35775H1r) {
                    C35775H1r c35775H1r = (C35775H1r) obj;
                    String str = this.address;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35775H1r.address;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Integer num = this.latitude;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = c35775H1r.latitude;
                        if (GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                            Integer num3 = this.longitude;
                            boolean zA1S3 = AnonymousClass001.A1S(num3);
                            Integer num4 = c35775H1r.longitude;
                            if (!GTE.A0A(num3, num4, zA1S3, AnonymousClass001.A1S(num4))) {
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
        return ECK.A06(this.address, this.latitude, this.longitude);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
