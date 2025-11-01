package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DQ0 implements InterfaceC21880Abz {
    public ImmutableList A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DQ0) {
                DQ0 dq0 = (DQ0) obj;
                if (!C24750yX.areEqual(this.A00, dq0.A00) || !C24750yX.areEqual(this.A01, dq0.A01) || !C24750yX.areEqual(this.A02, dq0.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JoiningCallWithBlockedUserViewState{blockedUsers=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(118));
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(226));
        return AbstractC165647oU.A0b(this.A02, sbA0k);
    }
}
