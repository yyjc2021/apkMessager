package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H0n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35745H0n implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("options", (byte) 15, 1);
    public static final C58942lE A01 = ECF.A0z("topic", (byte) 11, 2);
    public List options;
    public String topic;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.options != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.options);
            Iterator it = this.options.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.topic != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.topic);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35745H0n) {
                    C35745H0n c35745H0n = (C35745H0n) obj;
                    List list = this.options;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35745H0n.options;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        String str = this.topic;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35745H0n.topic;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.options, this.topic);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
