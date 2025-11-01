package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6EX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EX extends AbstractC187088rA {
    public final int A00;
    public final List A01;
    public final boolean A02;
    public final InterfaceC21902AcM A03;

    @NeverInline
    public C6EX(C1520979q c1520979q) {
        super(c1520979q);
        this.A03 = C5W3.A0K;
        this.A02 = c1520979q.A02;
        this.A01 = c1520979q.A01;
        this.A00 = c1520979q.A00;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C1520979q c1520979q = new C1520979q(this);
        c1520979q.A01 = C17700kr.A00;
        c1520979q.A00 = -1;
        c1520979q.A02 = this.A02;
        c1520979q.A01 = this.A01;
        return c1520979q;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6EX;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A03;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6EX) {
                C6EX c6ex = (C6EX) obj;
                if (this.A02 != c6ex.A02 || !C24750yX.areEqual(this.A01, c6ex.A01) || this.A00 != c6ex.A00 || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(super.hashCode() * 31, this.A02)) + this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[PresenceMessage isTyping=");
        sbA0k.append(this.A02);
        sbA0k.append(", typingStatus");
        sbA0k.append(this.A00);
        sbA0k.append(" super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
