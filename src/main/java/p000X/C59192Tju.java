package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tju, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59192Tju implements InterfaceC36431HSl, Serializable, Cloneable {
    public List subscribeGenericTopics;
    public List subscribeTopics;
    public static final C58942lE A01 = ECF.A0z("subscribeTopics", (byte) 15, 1);
    public static final C58942lE A00 = ECK.A0v("subscribeGenericTopics", (byte) 15);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.subscribeTopics != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.subscribeTopics);
            Iterator it = this.subscribeTopics.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A0w(C18P.A08(it));
            }
        }
        if (this.subscribeGenericTopics != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.subscribeGenericTopics);
            Iterator it2 = this.subscribeGenericTopics.iterator();
            while (it2.hasNext()) {
                ((C59191Tjt) it2.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59192Tju) {
                    C59192Tju c59192Tju = (C59192Tju) obj;
                    List list = this.subscribeTopics;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c59192Tju.subscribeTopics;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.subscribeGenericTopics;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c59192Tju.subscribeGenericTopics;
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
        return ECK.A05(this.subscribeTopics, this.subscribeGenericTopics);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
