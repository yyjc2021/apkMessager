package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7MC */
/* loaded from: classes4.dex */
public abstract class C7MC extends AbstractC187088rA implements InterfaceC164647mX {
    public ImmutableList A00;

    public C7MB A07() {
        if (this instanceof C6BU) {
            C7M6 c7m6 = new C7M6(this);
            ((C7MB) c7m6).A00 = C18N.A0c();
            ((C7MB) c7m6).A00 = this.A00;
            return c7m6;
        }
        C7M5 c7m5 = new C7M5(this);
        ((C7MB) c7m5).A00 = C18N.A0c();
        ((C7MB) c7m5).A00 = this.A00;
        return c7m5;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7MC) && C24750yX.areEqual(this.A00, ((C7MC) obj).A00) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return C18N.A07(this.A00, super.hashCode() * 31);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[AbstractCompositeMessage submessages=");
        AbstractC93764aE.A1C(sbA0k, this.A00);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
