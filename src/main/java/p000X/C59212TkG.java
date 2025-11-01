package p000X;

import java.io.Serializable;

/* renamed from: X.TkG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59212TkG implements InterfaceC36431HSl, Serializable, Cloneable {
    public Double confidence;
    public FEm data;
    public C59189Tjr target;
    public SY8 type;
    public static final C58942lE A03 = AbstractC56226RyZ.A0Z();
    public static final C58942lE A02 = ECF.A0z("target", (byte) 12, 2);
    public static final C58942lE A01 = ECK.A0w("data", (byte) 12);
    public static final C58942lE A00 = new C58942lE("confidence", (byte) 4, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A03);
            SY8 sy8 = this.type;
            abstractC30253EFc.A0w(sy8 == null ? 0 : sy8.value);
        }
        if (this.target != null) {
            abstractC30253EFc.A0y(A02);
            this.target.DM3(abstractC30253EFc);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A01);
            this.data.DM3(abstractC30253EFc);
        }
        if (this.confidence != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0u(this.confidence.doubleValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59212TkG) {
                    C59212TkG c59212TkG = (C59212TkG) obj;
                    SY8 sy8 = this.type;
                    boolean zA1S = AnonymousClass001.A1S(sy8);
                    SY8 sy82 = c59212TkG.type;
                    if (GTE.A06(sy8, sy82, zA1S, AnonymousClass001.A1S(sy82))) {
                        C59189Tjr c59189Tjr = this.target;
                        boolean zA1S2 = AnonymousClass001.A1S(c59189Tjr);
                        C59189Tjr c59189Tjr2 = c59212TkG.target;
                        if (GTE.A05(c59189Tjr, c59189Tjr2, zA1S2, AnonymousClass001.A1S(c59189Tjr2))) {
                            FEm fEm = this.data;
                            boolean zA1S3 = AnonymousClass001.A1S(fEm);
                            FEm fEm2 = c59212TkG.data;
                            if (GTE.A05(fEm, fEm2, zA1S3, AnonymousClass001.A1S(fEm2))) {
                                Double d = this.confidence;
                                boolean zA1S4 = AnonymousClass001.A1S(d);
                                Double d2 = c59212TkG.confidence;
                                if (!GTE.A08(d, d2, zA1S4, AnonymousClass001.A1S(d2))) {
                                }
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
        return ECK.A07(this.type, this.target, this.data, this.confidence);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
