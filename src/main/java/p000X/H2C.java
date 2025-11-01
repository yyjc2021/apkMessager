package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2C implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("reviewed_timestamp_ms", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("token", (byte) 11, 2);
    public static final C58942lE A02 = ECF.A0z("visibility", (byte) 8, 3);
    public Long reviewed_timestamp_ms;
    public String token;
    public EnumC32560FPk visibility;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.reviewed_timestamp_ms != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.reviewed_timestamp_ms);
        }
        if (this.token != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.token);
        }
        if (this.visibility != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32560FPk enumC32560FPk = this.visibility;
            abstractC30253EFc.A0w(enumC32560FPk == null ? 0 : enumC32560FPk.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2C) {
                    H2C h2c = (H2C) obj;
                    Long l = this.reviewed_timestamp_ms;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2c.reviewed_timestamp_ms;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.token;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h2c.token;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            EnumC32560FPk enumC32560FPk = this.visibility;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32560FPk);
                            EnumC32560FPk enumC32560FPk2 = h2c.visibility;
                            if (!GTE.A06(enumC32560FPk, enumC32560FPk2, zA1S3, AnonymousClass001.A1S(enumC32560FPk2))) {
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
        return ECK.A06(this.reviewed_timestamp_ms, this.token, this.visibility);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
