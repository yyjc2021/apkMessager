package p000X;

import java.io.Serializable;

/* renamed from: X.H1f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35763H1f implements InterfaceC36431HSl, Serializable, Cloneable {
    public String page_name;
    public String phone_number;
    public static final C58942lE A01 = ECF.A0z("phone_number", (byte) 11, 1);
    public static final C58942lE A00 = ECK.A0v("page_name", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.phone_number == null) {
            throw FEj.A02(this, "Required field 'phone_number' was not present! Struct: ");
        }
        if (this.page_name == null) {
            throw FEj.A02(this, "Required field 'page_name' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.phone_number != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.phone_number);
        }
        if (this.page_name != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.page_name);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35763H1f) {
                    C35763H1f c35763H1f = (C35763H1f) obj;
                    String str = this.phone_number;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35763H1f.phone_number;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.page_name;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35763H1f.page_name;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.phone_number, this.page_name);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
