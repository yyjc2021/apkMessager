package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;

/* renamed from: X.Hed, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36868Hed implements C0NN {

    /* renamed from: $t */
    public final int f2183$t;
    public final Object A00;

    public C36868Hed(Object obj, int i) {
        this.f2183$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // p000X.C0NN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBackStackChanged() {
        InterfaceC50408ORj interfaceC50408ORj;
        C09Z c09z;
        C0X0 childFragmentManager;
        switch (this.f2183$t) {
            case 0:
                c09z = (C09Z) this.A00;
                childFragmentManager = c09z.mHost != null ? c09z.mChildFragmentManager : c09z.getChildFragmentManager();
                if (childFragmentManager.A0T() != 0) {
                    c09z.A10();
                    break;
                }
                break;
            case 1:
                c09z = (C09Z) this.A00;
                if (childFragmentManager.A0T() != 0) {
                }
                break;
            case 2:
                AbstractC44967LEr abstractC44967LEr = (AbstractC44967LEr) this.A00;
                abstractC44967LEr.requireActivity().BH4().A0A.remove(this);
                abstractC44967LEr.A07 = true;
                EnumC46585MGs enumC46585MGs = abstractC44967LEr.A05;
                if (enumC46585MGs != null && (interfaceC50408ORj = abstractC44967LEr.A04) != null) {
                    AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50408ORj;
                    accountLoginActivity.runOnUiThread(new OBH(accountLoginActivity, enumC46585MGs));
                    abstractC44967LEr.A05 = null;
                    break;
                }
                break;
            case 3:
                PaymentPhaseActivity.A1A((PaymentPhaseActivity) this.A00);
                break;
            default:
                AbstractC39424Ioo abstractC39424Ioo = (AbstractC39424Ioo) this.A00;
                abstractC39424Ioo.A0G(C42023Ju0.A00(null, null, AbstractC36435HSq.A1E(abstractC39424Ioo.A02), new C41778JnO(abstractC39424Ioo.getChildFragmentManager().A0T() == 1 ? EnumC40032Iyw.A0r : EnumC40032Iyw.A0k, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43991Kom.A01(abstractC39424Ioo, 41), 2132026375), null, null, null, 16776895, 0L, false, false, true, false));
                break;
        }
    }
}
