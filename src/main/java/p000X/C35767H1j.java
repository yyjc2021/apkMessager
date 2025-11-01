package p000X;

import java.io.Serializable;

/* renamed from: X.H1j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35767H1j implements InterfaceC36431HSl, Serializable, Cloneable {
    public Float fontSize;
    public String text;
    public static final C58942lE A01 = ECF.A0z("text", (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("fontSize", (byte) 19, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.text != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.text);
        }
        if (this.fontSize != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.fontSize);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35767H1j) {
                    C35767H1j c35767H1j = (C35767H1j) obj;
                    String str = this.text;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35767H1j.text;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Float f = this.fontSize;
                        boolean zA1S2 = AnonymousClass001.A1S(f);
                        Float f2 = c35767H1j.fontSize;
                        if (!GTE.A09(f, f2, zA1S2, AnonymousClass001.A1S(f2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.text, this.fontSize);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
