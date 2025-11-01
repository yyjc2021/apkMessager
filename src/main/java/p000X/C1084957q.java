package p000X;

import java.util.List;

/* renamed from: X.57q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084957q {
    public static final C38981mM[] A06 = new C38981mM[0];
    public EnumC1085057r A00;
    public List A01;
    public C38981mM[] A02;
    public C38981mM[] A03;
    public final AbstractC65052x4 A04;
    public final boolean A05;

    public C1084957q(EnumC1085057r enumC1085057r, AbstractC65052x4 abstractC65052x4) {
        this.A04 = abstractC65052x4;
        this.A05 = enumC1085057r != null;
        this.A00 = enumC1085057r == null ? EnumC1085057r.DEFAULT : enumC1085057r;
    }

    public void A00(AbstractC63372to abstractC63372to) {
        if (this.A03 == null) {
            AbstractC65052x4 abstractC65052x4 = this.A04;
            int iA0F = abstractC65052x4.A0F();
            if (iA0F == 0) {
                C38981mM[] c38981mMArr = A06;
                this.A02 = c38981mMArr;
                this.A03 = c38981mMArr;
                return;
            }
            this.A02 = new C38981mM[iA0F];
            this.A03 = new C38981mM[iA0F];
            AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
            for (int i = 0; i < iA0F; i++) {
                C38981mM c38981mMA0H = abstractC72713VxA02.A0H(abstractC65052x4.A0H(i));
                if (c38981mMA0H != null && !c38981mMA0H.A02()) {
                    this.A02[i] = c38981mMA0H;
                }
            }
        }
    }

    public boolean A01(AbstractC63372to abstractC63372to) {
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        int length = this.A03.length;
        for (int i = 0; i < length; i++) {
            if (this.A02[i] == null && this.A03[i] == null && (abstractC72713VxA02 == null || abstractC72713VxA02.A05(this.A04.A0H(i)) == null)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("(mode=");
        sbA0k.append(this.A00);
        sbA0k.append(")");
        return AnonymousClass001.A0b(this.A04, sbA0k);
    }
}
