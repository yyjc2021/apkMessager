package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H27 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean enabled;
    public String name;
    public String title;
    public static final C58942lE A01 = new C58942lE("name", HIL.A00(29), (byte) 11, 1);
    public static final C58942lE A00 = ECK.A0u("enabled");
    public static final C58942lE A02 = ECK.A12("title", HIL.A00(30), (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.name == null) {
            throw FEj.A02(this, "Required field 'name' was not present! Struct: ");
        }
        if (this.enabled == null) {
            throw FEj.A02(this, "Required field 'enabled' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.name != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.name);
        }
        if (this.enabled != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.enabled);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.title);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H27) {
                    H27 h27 = (H27) obj;
                    String str = this.name;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h27.name;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Boolean bool = this.enabled;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h27.enabled;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            String str3 = this.title;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h27.title;
                            if (!GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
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
        return ECK.A06(this.name, this.enabled, this.title);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
