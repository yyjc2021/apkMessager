package p000X;

import java.io.Serializable;

/* renamed from: X.H0j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35741H0j implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long page_id;
    public Integer timestamp;
    public static final C58942lE A01 = ECF.A0z("timestamp", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("page_id", (byte) 10, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.timestamp);
        }
        if (this.page_id != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.page_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35741H0j) {
                    C35741H0j c35741H0j = (C35741H0j) obj;
                    Integer num = this.timestamp;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = c35741H0j.timestamp;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Long l = this.page_id;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35741H0j.page_id;
                        if (!GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.timestamp, this.page_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
