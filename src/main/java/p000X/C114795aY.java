package p000X;

import android.content.Context;

/* renamed from: X.5aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114795aY implements InterfaceC13230bV {
    public static boolean A01;
    public final Context A00;

    public C114795aY(Context context) {
        this.A00 = context;
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A10;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        String strA00;
        C24750yX.A0G(c19700oY, 0);
        if (!A01 || (strA00 = AbstractC13920cd.A00(this.A00, "anr_timeout_setting", false)) == null) {
            return;
        }
        c19700oY.A0A(AbstractC19630oQ.A4M, strA00);
    }
}
