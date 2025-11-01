package p000X;

import java.io.Serializable;

/* renamed from: X.H0g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35738H0g implements InterfaceC36431HSl, Serializable, Cloneable {
    public String extension_data;
    public Long page_id;
    public static final C58942lE A01 = ECF.A0z("page_id", (byte) 10, 1);
    public static final C58942lE A00 = ECF.A0z("extension_data", (byte) 11, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.page_id != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.page_id);
        }
        if (this.extension_data != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.extension_data);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35738H0g) {
                    C35738H0g c35738H0g = (C35738H0g) obj;
                    Long l = this.page_id;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35738H0g.page_id;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.extension_data;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35738H0g.extension_data;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.page_id, this.extension_data);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
