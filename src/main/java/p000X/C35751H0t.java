package p000X;

import java.io.Serializable;

/* renamed from: X.H0t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35751H0t implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("unseenNotifCount", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("unseenNotifWithDeltaCount", (byte) 10);
    public Long unseenNotifCount;
    public Long unseenNotifWithDeltaCount;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.unseenNotifCount == null) {
            throw FEj.A01(this, "Required field 'unseenNotifCount' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.unseenNotifCount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.unseenNotifCount);
        }
        if (this.unseenNotifWithDeltaCount != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.unseenNotifWithDeltaCount);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35751H0t) {
                    C35751H0t c35751H0t = (C35751H0t) obj;
                    Long l = this.unseenNotifCount;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35751H0t.unseenNotifCount;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.unseenNotifWithDeltaCount;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35751H0t.unseenNotifWithDeltaCount;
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
        return ECK.A05(this.unseenNotifCount, this.unseenNotifWithDeltaCount);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
