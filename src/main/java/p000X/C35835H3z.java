package p000X;

import java.io.Serializable;

/* renamed from: X.H3z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35835H3z implements InterfaceC36431HSl, Serializable, Cloneable {
    public String eventType;
    public Boolean isEligible;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("eventType", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("isEligible", (byte) 2);

    public static void A00(C35835H3z c35835H3z) {
        if (c35835H3z.threadKey == null) {
            throw FEj.A00(c35835H3z);
        }
        if (c35835H3z.eventType == null) {
            throw FEj.A02(c35835H3z, "Required field 'eventType' was not present! Struct: ");
        }
        if (c35835H3z.isEligible == null) {
            throw FEj.A02(c35835H3z, "Required field 'isEligible' was not present! Struct: ");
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.eventType != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.eventType);
        }
        if (this.isEligible != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isEligible);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35835H3z) {
                    C35835H3z c35835H3z = (C35835H3z) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35835H3z.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.eventType;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35835H3z.eventType;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Boolean bool = this.isEligible;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c35835H3z.isEligible;
                            if (!GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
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
        return ECK.A06(this.threadKey, this.eventType, this.isEligible);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
