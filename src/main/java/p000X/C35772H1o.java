package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H1o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35772H1o implements InterfaceC36431HSl, Serializable, Cloneable {
    public List replies;
    public List suggestions;
    public static final C58942lE A01 = ECF.A0z("suggestions", (byte) 15, 1);
    public static final C58942lE A00 = ECK.A0v("replies", (byte) 15);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.suggestions == null) {
            throw FEj.A01(this, "Required field 'suggestions' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.suggestions != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.suggestions, (byte) 11);
            Iterator it = this.suggestions.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.replies != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.replies, (byte) 11);
            Iterator it2 = this.replies.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35772H1o) {
                    C35772H1o c35772H1o = (C35772H1o) obj;
                    List list = this.suggestions;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35772H1o.suggestions;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.replies;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c35772H1o.replies;
                        if (!GTE.A0E(list3, list4, zA1S2, AnonymousClass001.A1S(list4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.suggestions, this.replies);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
