package p000X;

/* renamed from: X.6EV */
/* loaded from: classes4.dex */
public final class C6EV extends AbstractC187088rA {
    public InterfaceC21902AcM A00;

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C7M7(this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6EV;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C6EV) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0a("[AttachmentMessage, super=", super.toString(), ']');
    }
}
