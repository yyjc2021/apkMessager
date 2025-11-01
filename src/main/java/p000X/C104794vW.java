package p000X;

import android.app.Activity;
import android.content.Context;
import java.util.List;

/* renamed from: X.4vW */
/* loaded from: classes4.dex */
public final class C104794vW implements InterfaceC164927mz {
    public final Context A00;
    public final InterfaceC164927mz A01;

    public C104794vW(Context context, InterfaceC164927mz interfaceC164927mz) {
        this.A00 = context;
        this.A01 = interfaceC164927mz;
    }

    @Override // p000X.InterfaceC164927mz
    public void BTY(C194959Hk c194959Hk, InterfaceC162697jC interfaceC162697jC) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164927mz
    public void BTt(Context context, C194959Hk c194959Hk, C47797MoQ c47797MoQ) {
        C24750yX.A0G(context, 0);
        this.A01.BTt(context, c194959Hk, c47797MoQ);
    }

    @Override // p000X.InterfaceC164927mz
    public boolean BVb() {
        return this.A01.BVb();
    }

    @Override // p000X.InterfaceC164927mz
    public void BdP(Activity activity, BRR brr, InterfaceC30130E9q interfaceC30130E9q) {
        C24750yX.A0G(activity, 0);
        this.A01.BdP(activity, brr, interfaceC30130E9q);
    }

    @Override // p000X.InterfaceC164927mz
    public void Ci3(EnumC46557MFk enumC46557MFk, BRR brr, String str) {
        C24750yX.A0I(enumC46557MFk, str);
        this.A01.Ci3(enumC46557MFk, brr, str);
    }

    @Override // p000X.InterfaceC164927mz
    public void CkM(MHC mhc, OUE oue, List list, List list2) {
        C24750yX.A0G(mhc, 2);
        this.A01.CkM(mhc, oue, list, list2);
    }

    @Override // p000X.InterfaceC164927mz
    public void D2g(C194959Hk c194959Hk) {
        this.A01.D2g(c194959Hk);
    }

    @Override // p000X.InterfaceC164927mz
    public void DD3(Activity activity, C194959Hk c194959Hk, InterfaceC162697jC interfaceC162697jC) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164927mz
    public void onDestroy() {
        this.A01.onDestroy();
    }
}
