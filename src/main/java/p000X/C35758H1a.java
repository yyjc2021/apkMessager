package p000X;

import java.io.Serializable;

/* renamed from: X.H1a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35758H1a implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("adminFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("adminType", (byte) 10);
    public Long adminFbId;
    public Long adminType;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.adminFbId == null) {
            throw FEj.A02(this, "Required field 'adminFbId' was not present! Struct: ");
        }
        if (this.adminType == null) {
            throw FEj.A02(this, "Required field 'adminType' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.adminFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.adminFbId);
        }
        if (this.adminType != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.adminType);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35758H1a) {
                    C35758H1a c35758H1a = (C35758H1a) obj;
                    Long l = this.adminFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35758H1a.adminFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.adminType;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35758H1a.adminType;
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
        return ECK.A05(this.adminFbId, this.adminType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
