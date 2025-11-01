package p000X;

import java.io.Serializable;

/* renamed from: X.H1x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35781H1x implements InterfaceC36431HSl, Serializable, Cloneable {
    public String threadDescription;
    public C35827H3r threadKey;
    public Long timestamp;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A02 = ECF.A0z("timestamp", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A12("threadDescription", HIL.A00(0), (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.timestamp == null) {
            throw FEj.A02(this, "Required field 'timestamp' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.threadDescription != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.threadDescription);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35781H1x) {
                    C35781H1x c35781H1x = (C35781H1x) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35781H1x.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.timestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35781H1x.timestamp;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.threadDescription;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35781H1x.threadDescription;
                            if (!GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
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
        return ECK.A06(this.threadKey, this.timestamp, this.threadDescription);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
