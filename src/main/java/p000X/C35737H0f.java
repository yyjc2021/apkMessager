package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H0f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35737H0f implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer thread_id;
    public List uid_to_add;
    public static final C58942lE A01 = ECF.A0z("uid_to_add", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("thread_id", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.uid_to_add != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.uid_to_add);
            Iterator it = this.uid_to_add.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.thread_id != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.thread_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35737H0f) {
                    C35737H0f c35737H0f = (C35737H0f) obj;
                    List list = this.uid_to_add;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35737H0f.uid_to_add;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Integer num = this.thread_id;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = c35737H0f.thread_id;
                        if (!GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.uid_to_add, this.thread_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
