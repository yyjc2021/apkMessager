package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.AGr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21311AGr implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("userId", (byte) 10, 1);
    public Long userId;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.userId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21311AGr) {
                    Long l = this.userId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = ((C21311AGr) obj).userId;
                    if (!GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.userId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
