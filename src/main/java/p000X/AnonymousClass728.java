package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.728, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass728 implements InterfaceC163007jk {
    public final C0K4 A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function1 A04;

    public AnonymousClass728(EBO ebo) {
        C186578qG c186578qG = new C186578qG(ebo, 46);
        C186578qG c186578qG2 = new C186578qG(ebo, 47);
        C186578qG c186578qG3 = new C186578qG(ebo, 48);
        C186588qH c186588qH = new C186588qH(ebo, 32);
        this.A01 = c186578qG;
        this.A03 = c186578qG2;
        this.A02 = c186578qG3;
        this.A04 = c186588qH;
        this.A00 = AnonymousClass016.A00(C0RG.A01, new C186578qG(this, 49));
    }

    @Override // p000X.InterfaceC163007jk
    public AbstractC201279go AXG(AnonymousClass724 anonymousClass724) {
        C24750yX.A0G(anonymousClass724, 0);
        if (anonymousClass724 == AnonymousClass724.A02 || anonymousClass724 == AnonymousClass724.A03 || anonymousClass724 == AnonymousClass724.A04) {
            return (AbstractC201279go) this.A00.getValue();
        }
        return null;
    }
}
