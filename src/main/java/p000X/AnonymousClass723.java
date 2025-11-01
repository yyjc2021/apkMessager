package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.723, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass723 implements InterfaceC163007jk {
    public final EBH A00;
    public final C0K4 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function0 A04;

    public AnonymousClass723(EBH ebh, EBO ebo) {
        C186648qN c186648qN = new C186648qN(ebo, 27);
        C186648qN c186648qN2 = new C186648qN(ebo, 28);
        C186648qN c186648qN3 = new C186648qN(ebo, 29);
        this.A04 = c186648qN;
        this.A03 = c186648qN2;
        this.A02 = c186648qN3;
        this.A00 = ebh;
        this.A01 = AnonymousClass016.A00(C0RG.A01, new C186648qN(this, 30));
    }

    @Override // p000X.InterfaceC163007jk
    public AbstractC201279go AXG(AnonymousClass724 anonymousClass724) {
        C24750yX.A0G(anonymousClass724, 0);
        if (anonymousClass724 == AnonymousClass724.A05) {
            return (AbstractC201279go) this.A01.getValue();
        }
        return null;
    }
}
