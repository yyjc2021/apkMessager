package p000X;

/* renamed from: X.9Co */
/* loaded from: classes5.dex */
public final class C193779Co extends C92Q {
    public final InterfaceC22267Ain A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C193779Co(InterfaceC22267Ain interfaceC22267Ain) {
        super(3);
        C24750yX.A0G(interfaceC22267Ain, 1);
        this.A00 = interfaceC22267Ain;
    }

    @Override // p000X.C92Q
    public boolean equals(Object obj) {
        C193779Co c193779Co;
        if (!(obj instanceof C193779Co) || (c193779Co = (C193779Co) obj) == null) {
            return false;
        }
        return C24750yX.areEqual(c193779Co.A00, this.A00);
    }

    @Override // p000X.C92Q
    public int hashCode() {
        return this.A00.hashCode();
    }
}
