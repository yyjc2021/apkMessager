package p000X;

import java.io.Serializable;

/* renamed from: X.H0v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35753H0v implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("fbid", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("settingDeliveryTime", (byte) 10);
    public Long fbid;
    public Long settingDeliveryTime;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.settingDeliveryTime == null) {
            throw FEj.A02(this, "Required field 'settingDeliveryTime' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.settingDeliveryTime != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.settingDeliveryTime);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35753H0v) {
                    C35753H0v c35753H0v = (C35753H0v) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35753H0v.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.settingDeliveryTime;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35753H0v.settingDeliveryTime;
                        if (!GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.fbid, this.settingDeliveryTime);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
