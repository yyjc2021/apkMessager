package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.AGs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21312AGs implements InterfaceC36431HSl, Serializable, Cloneable {
    public List eligibleParticipants;
    public C21314AGu matchState;
    public static final C58942lE A01 = new C58942lE("matchState", (byte) 12, 1);
    public static final C58942lE A00 = new C58942lE("eligibleParticipants", (byte) 15, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.matchState != null) {
            abstractC30253EFc.A0y(A01);
            this.matchState.DM3(abstractC30253EFc);
        }
        if (this.eligibleParticipants != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0z(new C83453u7(this.eligibleParticipants.size(), (byte) 11));
            Iterator it = this.eligibleParticipants.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A12(AnonymousClass001.A0h(it));
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21312AGs) {
                    C21312AGs c21312AGs = (C21312AGs) obj;
                    C21314AGu c21314AGu = this.matchState;
                    boolean zA1S = AnonymousClass001.A1S(c21314AGu);
                    C21314AGu c21314AGu2 = c21312AGs.matchState;
                    if (GTE.A05(c21314AGu, c21314AGu2, zA1S, AnonymousClass001.A1S(c21314AGu2))) {
                        List list = this.eligibleParticipants;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c21312AGs.eligibleParticipants;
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
        return Arrays.deepHashCode(new Object[]{this.matchState, this.eligibleParticipants});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
