package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2J implements InterfaceC36431HSl, Serializable, Cloneable {
    public FPM appIdFilterSessionFilterType;
    public FPM appVersionFilterSessionFilterType;
    public FPM endpointFilterSessionFilterType;
    public static final C58942lE A02 = ECF.A0z("endpointFilterSessionFilterType", (byte) 8, 1);
    public static final C58942lE A00 = ECK.A0v("appIdFilterSessionFilterType", (byte) 8);
    public static final C58942lE A01 = ECK.A0w("appVersionFilterSessionFilterType", (byte) 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.endpointFilterSessionFilterType != null) {
            abstractC30253EFc.A0y(A02);
            FPM fpm = this.endpointFilterSessionFilterType;
            abstractC30253EFc.A0w(fpm == null ? 0 : fpm.value);
        }
        if (this.appIdFilterSessionFilterType != null) {
            abstractC30253EFc.A0y(A00);
            FPM fpm2 = this.appIdFilterSessionFilterType;
            abstractC30253EFc.A0w(fpm2 == null ? 0 : fpm2.value);
        }
        if (this.appVersionFilterSessionFilterType != null) {
            abstractC30253EFc.A0y(A01);
            FPM fpm3 = this.appVersionFilterSessionFilterType;
            abstractC30253EFc.A0w(fpm3 != null ? fpm3.value : 0);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2J) {
                    H2J h2j = (H2J) obj;
                    FPM fpm = this.endpointFilterSessionFilterType;
                    boolean zA1S = AnonymousClass001.A1S(fpm);
                    FPM fpm2 = h2j.endpointFilterSessionFilterType;
                    if (GTE.A06(fpm, fpm2, zA1S, AnonymousClass001.A1S(fpm2))) {
                        FPM fpm3 = this.appIdFilterSessionFilterType;
                        boolean zA1S2 = AnonymousClass001.A1S(fpm3);
                        FPM fpm4 = h2j.appIdFilterSessionFilterType;
                        if (GTE.A06(fpm3, fpm4, zA1S2, AnonymousClass001.A1S(fpm4))) {
                            FPM fpm5 = this.appVersionFilterSessionFilterType;
                            boolean zA1S3 = AnonymousClass001.A1S(fpm5);
                            FPM fpm6 = h2j.appVersionFilterSessionFilterType;
                            if (!GTE.A06(fpm5, fpm6, zA1S3, AnonymousClass001.A1S(fpm6))) {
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
        return ECK.A06(this.endpointFilterSessionFilterType, this.appIdFilterSessionFilterType, this.appVersionFilterSessionFilterType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
