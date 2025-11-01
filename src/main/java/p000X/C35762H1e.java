package p000X;

import java.io.Serializable;

/* renamed from: X.H1e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35762H1e implements InterfaceC36431HSl, Serializable, Cloneable {
    public C35824H3o backgroundColorInfo;
    public C35826H3q defaultBackground;
    public static final C58942lE A01 = ECF.A0z("defaultBackground", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("backgroundColorInfo", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.defaultBackground != null) {
            abstractC30253EFc.A0y(A01);
            this.defaultBackground.DM3(abstractC30253EFc);
        }
        if (this.backgroundColorInfo != null) {
            abstractC30253EFc.A0y(A00);
            this.backgroundColorInfo.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35762H1e) {
                    C35762H1e c35762H1e = (C35762H1e) obj;
                    C35826H3q c35826H3q = this.defaultBackground;
                    boolean zA1S = AnonymousClass001.A1S(c35826H3q);
                    C35826H3q c35826H3q2 = c35762H1e.defaultBackground;
                    if (GTE.A05(c35826H3q, c35826H3q2, zA1S, AnonymousClass001.A1S(c35826H3q2))) {
                        C35824H3o c35824H3o = this.backgroundColorInfo;
                        boolean zA1S2 = AnonymousClass001.A1S(c35824H3o);
                        C35824H3o c35824H3o2 = c35762H1e.backgroundColorInfo;
                        if (!GTE.A05(c35824H3o, c35824H3o2, zA1S2, AnonymousClass001.A1S(c35824H3o2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.defaultBackground, this.backgroundColorInfo);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
