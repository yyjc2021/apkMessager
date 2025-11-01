package p000X;

import java.io.Serializable;

/* renamed from: X.Tjz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59197Tjz implements InterfaceC36431HSl, Serializable, Cloneable {
    public C59201Tk3 newContext;
    public SYM type;
    public static final C58942lE A01 = AbstractC56226RyZ.A0Z();
    public static final C58942lE A00 = AbstractC56226RyZ.A0b();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A01);
            SYM sym = this.type;
            abstractC30253EFc.A0w(sym == null ? 0 : sym.value);
        }
        if (this.newContext != null) {
            abstractC30253EFc.A0y(A00);
            this.newContext.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59197Tjz) {
                    C59197Tjz c59197Tjz = (C59197Tjz) obj;
                    SYM sym = this.type;
                    boolean zA1S = AnonymousClass001.A1S(sym);
                    SYM sym2 = c59197Tjz.type;
                    if (GTE.A06(sym, sym2, zA1S, AnonymousClass001.A1S(sym2))) {
                        C59201Tk3 c59201Tk3 = this.newContext;
                        boolean zA1S2 = AnonymousClass001.A1S(c59201Tk3);
                        C59201Tk3 c59201Tk32 = c59197Tjz.newContext;
                        if (!GTE.A05(c59201Tk3, c59201Tk32, zA1S2, AnonymousClass001.A1S(c59201Tk32))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.type, this.newContext);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
