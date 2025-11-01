package p000X;

/* renamed from: X.6EM */
/* loaded from: classes4.dex */
public final class C6EM extends C7MC {
    public InterfaceC21902AcM A00;

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C7M5 c7m5 = new C7M5(this);
        ((C7MB) c7m5).A00 = C18N.A0c();
        ((C7MB) c7m5).A00 = ((C7MC) this).A00;
        return c7m5;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return (obj instanceof C6EM) && (obj instanceof AbstractC187088rA);
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.C7MC, p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C6EM) && super.equals(obj));
    }

    @Override // p000X.C7MC, p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0a("[CompositeAdminMessage ", super.toString(), ']');
    }
}
