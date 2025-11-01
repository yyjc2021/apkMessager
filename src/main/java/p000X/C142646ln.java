package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142646ln extends AbstractC187088rA {
    public final CharSequence A00;
    public final CharSequence A01;
    public final InterfaceC21902AcM A02;

    @NeverInline
    public C142646ln(C7M9 c7m9) {
        super(c7m9);
        this.A02 = C5W3.A0B;
        this.A01 = c7m9.A01;
        this.A00 = c7m9.A00;
    }

    @Override // p000X.AbstractC187088rA
    public AbstractC187598s8 A05() {
        return new C7M9(this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C142646ln;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A02;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C142646ln) {
                C142646ln c142646ln = (C142646ln) obj;
                if (!AbstractC18140lj.A0a(this.A01, c142646ln.A01) || !AbstractC18140lj.A0a(this.A00, c142646ln.A00) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + AnonymousClass001.A03(this.A01)) * 31;
        CharSequence charSequence = this.A00;
        return iHashCode + (charSequence != null ? charSequence.hashCode() : 0);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[HiddenMessage snippet=");
        sbA0k.append((Object) this.A01);
        sbA0k.append(", contextualSnippet=");
        AbstractC93764aE.A1C(sbA0k, this.A00);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
