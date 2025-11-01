package p000X;

import java.util.List;

/* renamed from: X.6BV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BV extends AbstractC187088rA {
    public final List A00;
    public final InterfaceC21902AcM A01;

    public C6BV(C6Fg c6Fg) {
        super(c6Fg);
        this.A01 = C5W3.A07;
        List list = c6Fg.A00;
        this.A00 = list;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("Document list must not be empty");
        }
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C6Fg c6Fg = new C6Fg(this);
        c6Fg.A00 = this.A00;
        return c6Fg;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6BV;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C6BV) && C24750yX.areEqual(this.A00, ((C6BV) obj).A00) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return C18N.A07(this.A00, super.hashCode() * 31);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        List list = this.A00;
        String strA0b = AbstractC12100Xa.A0b(", ", "[", "]", list, C160937gJ.A00, 3);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[DocumentMessage contentCount=");
        sbA0k.append(list.size());
        sbA0k.append(", docs=");
        sbA0k.append(strA0b);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
