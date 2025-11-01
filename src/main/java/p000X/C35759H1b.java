package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H1b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35759H1b implements InterfaceC36431HSl, Serializable, Cloneable {
    public List attributionEntities;
    public String plainText;
    public static final C58942lE A01 = ECF.A0z("plainText", (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("attributionEntities", (byte) 15, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.plainText != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.plainText);
        }
        if (this.attributionEntities != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.attributionEntities);
            Iterator it = this.attributionEntities.iterator();
            while (it.hasNext()) {
                ((H28) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35759H1b) {
                    C35759H1b c35759H1b = (C35759H1b) obj;
                    String str = this.plainText;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35759H1b.plainText;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        List list = this.attributionEntities;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35759H1b.attributionEntities;
                        if (!GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.plainText, this.attributionEntities);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
