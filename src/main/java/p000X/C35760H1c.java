package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H1c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35760H1c implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("direction", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z("style", (byte) 15, 2);
    public String direction;
    public List style;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.direction != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.direction);
        }
        if (this.style != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.style);
            Iterator it = this.style.iterator();
            while (it.hasNext()) {
                ((C35761H1d) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35760H1c) {
                    C35760H1c c35760H1c = (C35760H1c) obj;
                    String str = this.direction;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35760H1c.direction;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        List list = this.style;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35760H1c.style;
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
        return ECK.A05(this.direction, this.style);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
