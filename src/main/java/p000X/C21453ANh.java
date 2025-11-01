package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.ANh */
/* loaded from: classes5.dex */
public final class C21453ANh implements InterfaceC22190AhJ {
    public int A00 = 5;

    public C21453ANh() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC22190AhJ
    public int Ay3() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22190AhJ
    public CharSequence BLD(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return C18O.A0j("\n", AbstractC12100Xa.A0p(AbstractC18130li.A0N(charSequence, new String[]{"\n"}, 0), this.A00), null);
    }

    @Override // p000X.InterfaceC22190AhJ
    public boolean D92(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return C18O.A0w(charSequence, "\n", 0).size() > this.A00;
    }
}
