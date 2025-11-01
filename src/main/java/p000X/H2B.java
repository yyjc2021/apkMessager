package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2B implements InterfaceC36431HSl, Serializable, Cloneable {
    public List options;
    public String question;
    public C35805H2v tappableObject;
    public static final C58942lE A01 = ECF.A0z("question", (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("options", (byte) 15, 2);
    public static final C58942lE A02 = ECF.A0z("tappableObject", (byte) 12, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.question != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.question);
        }
        if (this.options != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.options);
            Iterator it = this.options.iterator();
            while (it.hasNext()) {
                ((C35767H1j) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.tappableObject != null) {
            abstractC30253EFc.A0y(A02);
            this.tappableObject.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2B) {
                    H2B h2b = (H2B) obj;
                    String str = this.question;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2b.question;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        List list = this.options;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h2b.options;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            C35805H2v c35805H2v = this.tappableObject;
                            boolean zA1S3 = AnonymousClass001.A1S(c35805H2v);
                            C35805H2v c35805H2v2 = h2b.tappableObject;
                            if (!GTE.A05(c35805H2v, c35805H2v2, zA1S3, AnonymousClass001.A1S(c35805H2v2))) {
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
        return ECK.A06(this.question, this.options, this.tappableObject);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
