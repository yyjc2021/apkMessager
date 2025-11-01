package p000X;

import java.io.Serializable;

/* renamed from: X.Tjq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59188Tjq implements InterfaceC36431HSl, Serializable, Cloneable {
    public SLk parameters;
    public SYD type;
    public static final C58942lE A01 = AbstractC56226RyZ.A0Z();
    public static final C58942lE A00 = ECF.A0z("parameters", (byte) 12, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A01);
            SYD syd = this.type;
            abstractC30253EFc.A0w(syd == null ? 0 : syd.value);
        }
        if (this.parameters != null) {
            abstractC30253EFc.A0y(A00);
            this.parameters.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59188Tjq) {
                    C59188Tjq c59188Tjq = (C59188Tjq) obj;
                    SYD syd = this.type;
                    boolean zA1S = AnonymousClass001.A1S(syd);
                    SYD syd2 = c59188Tjq.type;
                    if (GTE.A06(syd, syd2, zA1S, AnonymousClass001.A1S(syd2))) {
                        SLk sLk = this.parameters;
                        boolean zA1S2 = AnonymousClass001.A1S(sLk);
                        SLk sLk2 = c59188Tjq.parameters;
                        if (!GTE.A05(sLk, sLk2, zA1S2, AnonymousClass001.A1S(sLk2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.type, this.parameters);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
