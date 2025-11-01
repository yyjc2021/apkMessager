package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H29 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer offset;
    public String reaction;
    public Long timestamp;
    public static final C58942lE A01 = new C58942lE("reaction", HIL.A00(34), (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("offset", (byte) 8, 2);
    public static final C58942lE A02 = ECF.A0z("timestamp", (byte) 10, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.reaction == null) {
            throw FEj.A01(this, "Required field 'reaction' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.reaction != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.reaction);
        }
        if (this.offset != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.offset);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H29) {
                    H29 h29 = (H29) obj;
                    String str = this.reaction;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h29.reaction;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Integer num = this.offset;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = h29.offset;
                        if (GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                            Long l = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h29.timestamp;
                            if (!GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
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
        return ECK.A06(this.reaction, this.offset, this.timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
