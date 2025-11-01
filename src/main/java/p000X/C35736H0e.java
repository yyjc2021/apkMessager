package p000X;

import java.io.Serializable;

/* renamed from: X.H0e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35736H0e implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("id", (byte) 11, 1);

    /* renamed from: id */
    public String f2002id;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.f2002id == null) {
            throw FEj.A01(this, "Required field 'id' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.f2002id != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.f2002id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35736H0e) {
                    String str = this.f2002id;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((C35736H0e) obj).f2002id;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.f2002id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
