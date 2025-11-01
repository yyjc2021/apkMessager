package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.GsM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35444GsM implements HPQ {
    public boolean A00 = true;

    public C35444GsM() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HPQ
    public String BLd() {
        return "group_creation";
    }

    @Override // p000X.HPQ
    public String getId() {
        return AbstractC10760Rg.A1D("GROUP_CREATION:enable_", this.A00);
    }
}
