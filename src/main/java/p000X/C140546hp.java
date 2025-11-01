package p000X;

/* renamed from: X.6hp */
/* loaded from: classes4.dex */
public final class C140546hp extends C140526hn {
    public final Integer A00;
    public final boolean A01;

    public C140546hp(boolean z) {
        super(null, null, true);
        this.A01 = z;
        this.A00 = C0RG.A00;
    }

    @Override // p000X.C140526hn, p000X.InterfaceC22233AiB
    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        if (!this.A01) {
            return super.BEd(interfaceC21908AcS);
        }
        C5W0 c5w0 = ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A05;
        String str = c5w0.A0A;
        if (str != null) {
            return str;
        }
        String str2 = c5w0.A07;
        C24750yX.A0C(str2);
        return str2;
    }

    public C140546hp() {
        super(null, null, true);
        this.A01 = false;
        this.A00 = C0RG.A00;
    }
}
