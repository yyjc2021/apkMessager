package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;

/* renamed from: X.K5b */
/* loaded from: classes8.dex */
public final class C42373K5b implements InterfaceC121625o4 {

    /* renamed from: $t */
    public final int f2368$t;
    public final Object A00;

    public C42373K5b(Object obj, int i) {
        this.f2368$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC121625o4
    public final void C11(DialogC39082Ift dialogC39082Ift) {
        switch (this.f2368$t) {
            case 0:
                C24750yX.A0G(dialogC39082Ift, 0);
                AbstractC22352AkD.A1V(this.A00, dialogC39082Ift);
                break;
            case 1:
                ((FbFragmentActivity) this.A00).finish();
                break;
            case 2:
                EGJ egj = (EGJ) this.A00;
                egj.A0F = null;
                EGJ.A0n(egj);
                ((HXO) egj.A1c.get()).A00("dismiss_menu");
                break;
            case 3:
                K4W k4w = (K4W) this.A00;
                CallerContext callerContext = K4W.A0B;
                k4w.A01 = null;
                break;
            case 4:
                C40804JTf c40804JTf = (C40804JTf) this.A00;
                if (c40804JTf.A04) {
                    c40804JTf.A02.invoke();
                    break;
                }
                break;
            default:
                QuicksilverSandboxConsentBottomSheetActivity.A1F(EnumC46648MKa.MAIN_ONBOARDING_VIEW, (QuicksilverSandboxConsentBottomSheetActivity) this.A00, "dismiss");
                break;
        }
    }
}
