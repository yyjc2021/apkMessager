package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40944JYz {
    public KIL A00;
    public final ArrayList A01 = AnonymousClass001.A0t();
    public final ArrayList A02 = AnonymousClass001.A0t();

    public C40944JYz() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        this.A00.BiQ(AbstractC10760Rg.A0Z(str, "_end"));
    }

    public void A01(String str) {
        C24750yX.A0G(str, 0);
        this.A00.BiQ(AbstractC10760Rg.A0Z(str, "_start"));
    }

    public void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A00.A5J(str, str2);
    }
}
