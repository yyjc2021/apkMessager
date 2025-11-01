package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4S implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean isHumanMode;
    public Long lastSeqIdOnHmpsRevert;
    public Boolean savingMessages;
    public Long transitionTimestamp;
    public static final C58942lE A02 = ECF.A0z("savingMessages", (byte) 2, 1);
    public static final C58942lE A03 = ECF.A0z("transitionTimestamp", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("isHumanMode", (byte) 2);
    public static final C58942lE A01 = ECH.A0X("lastSeqIdOnHmpsRevert", (byte) 10);

    public static void A00(H4S h4s) {
        if (h4s.savingMessages == null) {
            throw FEj.A02(h4s, "Required field 'savingMessages' was not present! Struct: ");
        }
        if (h4s.transitionTimestamp == null) {
            throw FEj.A02(h4s, "Required field 'transitionTimestamp' was not present! Struct: ");
        }
        if (h4s.isHumanMode == null) {
            throw FEj.A02(h4s, "Required field 'isHumanMode' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.savingMessages != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.savingMessages);
        }
        if (this.transitionTimestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.transitionTimestamp);
        }
        if (this.isHumanMode != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isHumanMode);
        }
        if (this.lastSeqIdOnHmpsRevert != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.lastSeqIdOnHmpsRevert);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4S) {
                    H4S h4s = (H4S) obj;
                    Boolean bool = this.savingMessages;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = h4s.savingMessages;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Long l = this.transitionTimestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h4s.transitionTimestamp;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Boolean bool3 = this.isHumanMode;
                            boolean zA1S3 = AnonymousClass001.A1S(bool3);
                            Boolean bool4 = h4s.isHumanMode;
                            if (GTE.A07(bool3, bool4, zA1S3, AnonymousClass001.A1S(bool4))) {
                                Long l3 = this.lastSeqIdOnHmpsRevert;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h4s.lastSeqIdOnHmpsRevert;
                                if (!GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                }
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
        return ECK.A07(this.savingMessages, this.transitionTimestamp, this.isHumanMode, this.lastSeqIdOnHmpsRevert);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
