package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.AGy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21316AGy implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("number", (byte) 8, 1);
    public final Integer number;

    public C21316AGy(Integer num) {
        this.number = num;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.number != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0w(this.number.intValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21316AGy) {
                    Integer num = this.number;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = ((C21316AGy) obj).number;
                    if (!GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.number});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
