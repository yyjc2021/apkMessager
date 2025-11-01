package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tjv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59193Tjv implements InterfaceC36431HSl, Serializable, Cloneable {
    public List unsubscribeGenericTopics;
    public List unsubscribeTopics;
    public static final C58942lE A01 = ECF.A0z("unsubscribeTopics", (byte) 15, 1);
    public static final C58942lE A00 = ECK.A0v("unsubscribeGenericTopics", (byte) 15);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.unsubscribeTopics != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.unsubscribeTopics);
            Iterator it = this.unsubscribeTopics.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A0w(C18P.A08(it));
            }
        }
        if (this.unsubscribeGenericTopics != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.unsubscribeGenericTopics);
            Iterator it2 = this.unsubscribeGenericTopics.iterator();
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
                if (obj instanceof C59193Tjv) {
                    C59193Tjv c59193Tjv = (C59193Tjv) obj;
                    List list = this.unsubscribeTopics;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c59193Tjv.unsubscribeTopics;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.unsubscribeGenericTopics;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c59193Tjv.unsubscribeGenericTopics;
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
        return ECK.A05(this.unsubscribeTopics, this.unsubscribeGenericTopics);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
