package p000X;

/* renamed from: X.NcQ */
/* loaded from: classes9.dex */
public final class C48869NcQ implements C0TX {
    public final /* synthetic */ M7R A00;

    public C48869NcQ(M7R m7r) {
        this.A00 = m7r;
    }

    @Override // p000X.C0TX
    public void onCancel() {
        ((AbstractC49868O1u) this.A00).A00.deleteObservers();
    }
}
