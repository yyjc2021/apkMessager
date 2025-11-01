package p000X;

/* loaded from: classes9.dex */
public final class Mxz {
    public final /* synthetic */ C46193Lt3 A00;

    public Mxz(C46193Lt3 c46193Lt3) {
        this.A00 = c46193Lt3;
    }

    public void A00() {
        C46193Lt3 c46193Lt3 = this.A00;
        C28051Cd c28051Cd = C46193Lt3.A0x;
        C0M4 c0m4 = c46193Lt3.A0j;
        String strA0B = AbstractC36435HSq.A13(c0m4).A0B();
        Object objA0h = strA0B == null ? EnumC46643MIz.UNKNOWN : AbstractC44814L6t.A0h(EnumC46643MIz.class, EnumC46643MIz.UNKNOWN, strA0B);
        if (!c46193Lt3.isAdded()) {
            AbstractC36435HSq.A13(c0m4).A0D(c46193Lt3.A0m);
            c46193Lt3.A0K = false;
        } else {
            if (objA0h != EnumC46643MIz.MESSENGER_BANNER_ONLY || c46193Lt3.A0K) {
                return;
            }
            c46193Lt3.A1d();
        }
    }
}
