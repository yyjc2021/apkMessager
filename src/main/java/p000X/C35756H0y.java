package p000X;

import java.io.Serializable;

/* renamed from: X.H0y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35756H0y implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("fbid", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("globalMuteUntil", (byte) 10);
    public Long fbid;
    public Long globalMuteUntil;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.globalMuteUntil == null) {
            throw FEj.A02(this, "Required field 'globalMuteUntil' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.globalMuteUntil != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.globalMuteUntil);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35756H0y) {
                    C35756H0y c35756H0y = (C35756H0y) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35756H0y.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.globalMuteUntil;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35756H0y.globalMuteUntil;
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
        return ECK.A05(this.fbid, this.globalMuteUntil);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
