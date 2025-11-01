package p000X;

/* renamed from: X.5Wd */
/* loaded from: classes4.dex */
public final class C5Wd extends AbstractC187088rA {
    public final C5WZ A00;
    public final InterfaceC21902AcM A01;

    public C5Wd(C7M8 c7m8) {
        super(c7m8);
        this.A01 = C5W3.A0C;
        C5WZ c5wz = c7m8.A00;
        if (c5wz == null) {
            throw C18N.A0j();
        }
        this.A00 = c5wz;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C7M8 c7m8 = new C7M8(this);
        c7m8.A00 = this.A00;
        return c7m8;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C5Wd;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C5Wd) && C24750yX.areEqual(this.A00, ((C5Wd) obj).A00) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return C18N.A07(this.A00, super.hashCode() * 31);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[LocalGifMessage photoMessage=");
        AbstractC93764aE.A1C(sbA0k, this.A00);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
