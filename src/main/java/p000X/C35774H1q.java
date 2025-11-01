package p000X;

import java.io.Serializable;

/* renamed from: X.H1q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35774H1q implements InterfaceC36431HSl, Serializable, Cloneable {
    public String shareTreatmentName;
    public String shareTreatmentType;
    public static final C58942lE A01 = ECF.A0z("shareTreatmentType", (byte) 11, 1);
    public static final C58942lE A00 = ECK.A0v("shareTreatmentName", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.shareTreatmentType != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.shareTreatmentType);
        }
        if (this.shareTreatmentName != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.shareTreatmentName);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35774H1q) {
                    C35774H1q c35774H1q = (C35774H1q) obj;
                    String str = this.shareTreatmentType;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35774H1q.shareTreatmentType;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.shareTreatmentName;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35774H1q.shareTreatmentName;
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
        return ECK.A05(this.shareTreatmentType, this.shareTreatmentName);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
