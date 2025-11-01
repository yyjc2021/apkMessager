package p000X;

import java.io.Serializable;

/* renamed from: X.H1v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35779H1v implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("additional_cta_type", (byte) 8, 1);
    public static final C58942lE A01 = ECF.A0z("phone_number", (byte) 11, 2);
    public static final C58942lE A02 = ECK.A0w("product_info", (byte) 11);
    public FPP additional_cta_type;
    public String phone_number;
    public String product_info;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.additional_cta_type != null) {
            abstractC30253EFc.A0y(A00);
            FPP fpp = this.additional_cta_type;
            abstractC30253EFc.A0w(fpp == null ? 0 : fpp.value);
        }
        if (this.phone_number != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.phone_number);
        }
        if (this.product_info != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.product_info);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35779H1v) {
                    C35779H1v c35779H1v = (C35779H1v) obj;
                    FPP fpp = this.additional_cta_type;
                    boolean zA1S = AnonymousClass001.A1S(fpp);
                    FPP fpp2 = c35779H1v.additional_cta_type;
                    if (GTE.A06(fpp, fpp2, zA1S, AnonymousClass001.A1S(fpp2))) {
                        String str = this.phone_number;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35779H1v.phone_number;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.product_info;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35779H1v.product_info;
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
        return ECK.A06(this.additional_cta_type, this.phone_number, this.product_info);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
