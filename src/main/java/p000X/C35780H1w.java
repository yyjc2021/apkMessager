package p000X;

import java.io.Serializable;

/* renamed from: X.H1w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35780H1w implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long fbid;
    public Long globalMuteUntil;
    public EnumC32547FOx type;
    public static final C58942lE A00 = ECF.A0z("fbid", (byte) 10, 1);
    public static final C58942lE A02 = ECF.A0z("type", (byte) 8, 2);
    public static final C58942lE A01 = ECK.A0w("globalMuteUntil", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.type == null) {
            throw FEj.A02(this, "Required field 'type' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32547FOx enumC32547FOx = this.type;
            abstractC30253EFc.A0w(enumC32547FOx == null ? 0 : enumC32547FOx.value);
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
                if (obj instanceof C35780H1w) {
                    C35780H1w c35780H1w = (C35780H1w) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35780H1w.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        EnumC32547FOx enumC32547FOx = this.type;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC32547FOx);
                        EnumC32547FOx enumC32547FOx2 = c35780H1w.type;
                        if (GTE.A06(enumC32547FOx, enumC32547FOx2, zA1S2, AnonymousClass001.A1S(enumC32547FOx2))) {
                            Long l3 = this.globalMuteUntil;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35780H1w.globalMuteUntil;
                            if (!GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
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
        return ECK.A06(this.fbid, this.type, this.globalMuteUntil);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
