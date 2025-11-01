package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H25 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean dropIfKeyExists;
    public String key;

    /* renamed from: op */
    public C32386FEo f2003op;
    public static final C58942lE A01 = ECF.A0z("key", (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z("op", (byte) 12, 2);
    public static final C58942lE A00 = ECK.A0w("dropIfKeyExists", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.key == null) {
            throw FEj.A01(this, "Required field 'key' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.key != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.key);
        }
        if (this.f2003op != null) {
            abstractC30253EFc.A0y(A02);
            this.f2003op.DM3(abstractC30253EFc);
        }
        if (this.dropIfKeyExists != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.dropIfKeyExists);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H25) {
                    H25 h25 = (H25) obj;
                    String str = this.key;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h25.key;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        C32386FEo c32386FEo = this.f2003op;
                        boolean zA1S2 = AnonymousClass001.A1S(c32386FEo);
                        C32386FEo c32386FEo2 = h25.f2003op;
                        if (GTE.A05(c32386FEo, c32386FEo2, zA1S2, AnonymousClass001.A1S(c32386FEo2))) {
                            Boolean bool = this.dropIfKeyExists;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h25.dropIfKeyExists;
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
        return ECK.A06(this.key, this.f2003op, this.dropIfKeyExists);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
