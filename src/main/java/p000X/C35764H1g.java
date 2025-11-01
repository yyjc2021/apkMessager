package p000X;

import java.io.Serializable;

/* renamed from: X.H1g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35764H1g implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("pinnedMessageId", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z("timestamp", (byte) 10, 2);
    public String pinnedMessageId;
    public Long timestamp;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.pinnedMessageId == null) {
            throw FEj.A02(this, "Required field 'pinnedMessageId' was not present! Struct: ");
        }
        if (this.timestamp == null) {
            throw FEj.A02(this, "Required field 'timestamp' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.pinnedMessageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.pinnedMessageId);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35764H1g) {
                    C35764H1g c35764H1g = (C35764H1g) obj;
                    String str = this.pinnedMessageId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35764H1g.pinnedMessageId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.timestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35764H1g.timestamp;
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
        return ECK.A05(this.pinnedMessageId, this.timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
