package p000X;

import java.io.Serializable;

/* renamed from: X.H1h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35765H1h implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("messageId", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z("timestampMS", (byte) 10, 2);
    public String messageId;
    public Long timestampMS;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageId == null) {
            throw FEj.A02(this, "Required field 'messageId' was not present! Struct: ");
        }
        if (this.timestampMS == null) {
            throw FEj.A02(this, "Required field 'timestampMS' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.timestampMS != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.timestampMS);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35765H1h) {
                    C35765H1h c35765H1h = (C35765H1h) obj;
                    String str = this.messageId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35765H1h.messageId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.timestampMS;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35765H1h.timestampMS;
                        if (!GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.messageId, this.timestampMS);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
