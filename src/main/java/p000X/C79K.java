package p000X;

import java.util.List;

/* renamed from: X.79K */
/* loaded from: classes4.dex */
public abstract class C79K extends AbstractC187088rA implements InterfaceC164647mX {
    public final String A00;
    public final List A01;

    public C79K(C79J c79j) {
        super(c79j);
        this.A00 = c79j.A00;
        this.A01 = c79j.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return (obj instanceof C79K) && (obj instanceof AbstractC187088rA);
    }

    public C79J A07() {
        return this instanceof C5WZ ? new C118365ha((C5WZ) this) : new C6FR((C130856Dp) this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C79K) {
                C79K c79k = (C79K) obj;
                if (!C24750yX.areEqual(this.A00, c79k.A00) || !C24750yX.areEqual(this.A01, c79k.A01) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return AnonymousClass002.A03(this.A01, super.hashCode() * 31) + C18P.A06(this.A00);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[AbstractSubMessage siblingMessageIds=");
        sbA0k.append(this.A01);
        sbA0k.append(", parentMessageId=");
        sbA0k.append(this.A00);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
