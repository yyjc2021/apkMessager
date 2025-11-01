package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.messenger.NuxAccountSwitchCompleteFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nrn */
/* loaded from: classes9.dex */
public final class C49627Nrn implements C4GZ {

    /* renamed from: $t */
    public final int f2905$t;
    public final Object A00;

    public C49627Nrn(Object obj, int i) {
        this.f2905$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cb  */
    @Override // p000X.C4GZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpo() throws Resources.NotFoundException {
        Resources resources;
        int i;
        String string;
        int i2;
        String strA02;
        LithoView lithoView;
        C38662IUd c38662IUd;
        switch (this.f2905$t) {
            case 0:
                NeueNuxContactImportFragment.A02((NeueNuxContactImportFragment) this.A00);
                return;
            case 1:
                NuxAccountSwitchCompleteFragment nuxAccountSwitchCompleteFragment = (NuxAccountSwitchCompleteFragment) this.A00;
                CallerContext callerContext = NuxAccountSwitchCompleteFragment.A08;
                InterfaceC12750aj interfaceC12750aj = nuxAccountSwitchCompleteFragment.A03;
                if (interfaceC12750aj != null && interfaceC12750aj.get() != null && ((User) nuxAccountSwitchCompleteFragment.A03.get()).A04() != null) {
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(nuxAccountSwitchCompleteFragment.requireContext(), 66203);
                    LithoView lithoView2 = nuxAccountSwitchCompleteFragment.A01;
                    int i3 = C24973BoQ.A04;
                    FbUserSession fbUserSession = nuxAccountSwitchCompleteFragment.A00;
                    AnonymousClass066.A00(fbUserSession);
                    InterfaceC12750aj interfaceC12750aj2 = nuxAccountSwitchCompleteFragment.A03;
                    View.OnClickListener onClickListener = nuxAccountSwitchCompleteFragment.A04;
                    AbstractC22363AkO.A1U(fbUserSession, migColorScheme, interfaceC12750aj2, onClickListener);
                    C24973BoQ c24973BoQ = new C24973BoQ();
                    c24973BoQ.A01 = fbUserSession;
                    c24973BoQ.A02 = migColorScheme;
                    c24973BoQ.A03 = interfaceC12750aj2;
                    c24973BoQ.A00 = onClickListener;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38662IUd = c24973BoQ;
                    lithoView = lithoView2;
                    break;
                } else {
                    nuxAccountSwitchCompleteFragment.A1e(null, null);
                    return;
                }
                break;
            case 2:
                RequestCodeFragment requestCodeFragment = (RequestCodeFragment) this.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC165617oR.A0l(requestCodeFragment, 66203);
                LithoView lithoView3 = requestCodeFragment.A01;
                C41681s6 c41681s6 = lithoView3.A0A;
                C38662IUd c38662IUd2 = new C38662IUd();
                C46122Lrc c46122Lrc = new C46122Lrc(c38662IUd2, c41681s6, 0, 0);
                c46122Lrc.A03 = new String[]{"colorScheme", "confirmButtonTextRes", "confirmClickListener", "countrySpinnerStateContainer", "description", "editFieldStateContainer", "fbUserSession", "logoImage", "notNowButtonTextRes", "notNowClickListener", "title"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(11);
                c46122Lrc.A02 = bitSetA1D;
                c46122Lrc.A01 = c38662IUd2;
                c46122Lrc.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession2 = requestCodeFragment.A00;
                AnonymousClass066.A00(fbUserSession2);
                c46122Lrc.A01.A05 = fbUserSession2;
                c46122Lrc.A02.set(6);
                Context contextRequireContext = requestCodeFragment.requireContext();
                String str = requestCodeFragment.A06;
                if (!"messenger_android_pna".equals(str)) {
                    boolean zEquals = "messenger_android_pna_device_prefill".equals(str);
                    int i4 = C01892.phone_confirmation;
                    if (zEquals) {
                        i4 = C01892.phone_illustration;
                    }
                    c46122Lrc.A01.A02 = contextRequireContext.getDrawable(i4);
                    c46122Lrc.A02.set(7);
                    C48100Mth c48100Mth = requestCodeFragment.A03;
                    AnonymousClass066.A00(c48100Mth);
                    AnonymousClass066.A00(requestCodeFragment.A00);
                    String str2 = requestCodeFragment.A06;
                    if (!"messenger_android_pna_device_prefill".equals(str2) || (strA02 = ((N2y) c48100Mth.A01.get()).A02()) == null) {
                        if ("messenger_android_pna".equals(str2)) {
                            resources = c48100Mth.A00.getResources();
                            i = 2132024970;
                        } else {
                            boolean zEquals2 = "messenger_android_pnu".equals(str2);
                            resources = c48100Mth.A00.getResources();
                            i = 2132029446;
                            if (zEquals2) {
                                i = 2132024977;
                            }
                        }
                        string = resources.getString(i);
                    } else {
                        string = StringLocaleUtil.A00(c48100Mth.A00.getResources().getString(2132024972), strA02);
                    }
                    c46122Lrc.A01.A0B = string;
                    c46122Lrc.A02.set(10);
                    C48100Mth c48100Mth2 = requestCodeFragment.A03;
                    String str3 = requestCodeFragment.A06;
                    C48312Mz6 c48312Mz6 = (C48312Mz6) AbstractC272018e.A09(c48100Mth2.A02, 115520);
                    if ("messenger_android_pna".equals(str3) || "messenger_android_pna_device_prefill".equals(str3)) {
                        i2 = 2132024971;
                    } else {
                        i2 = 2132029447;
                        if ("messenger_android_pnu".equals(str3)) {
                            i2 = 2132024976;
                        }
                    }
                    SpannableString spannableStringA01 = c48312Mz6.A01(c48100Mth2.A03, i2);
                    C38662IUd c38662IUd3 = c46122Lrc.A01;
                    c38662IUd3.A09 = spannableStringA01;
                    BitSet bitSet = c46122Lrc.A02;
                    bitSet.set(4);
                    c38662IUd3.A03 = ViewOnClickListenerC48818NbV.A00(requestCodeFragment, 90);
                    bitSet.set(2);
                    c38662IUd3.A04 = ViewOnClickListenerC48818NbV.A00(requestCodeFragment, 89);
                    bitSet.set(9);
                    c38662IUd3.A06 = requestCodeFragment.A0A;
                    bitSet.set(3);
                    c38662IUd3.A07 = requestCodeFragment.A0B;
                    bitSet.set(5);
                    String str4 = requestCodeFragment.A06;
                    boolean zEquals3 = "messenger_android_pna".equals(str4);
                    if (!zEquals3) {
                        int i5 = "messenger_android_pna_device_prefill".equals(str4) ? 2132024973 : 2132029716;
                        c38662IUd3.A00 = i5;
                        bitSet.set(1);
                        if (!zEquals3) {
                            int i6 = "messenger_android_pna_device_prefill".equals(str4) ? 2132024974 : 2132029717;
                            c38662IUd3.A01 = i6;
                            bitSet.set(8);
                            c38662IUd3.A08 = migColorScheme2;
                            bitSet.set(0);
                            c38662IUd3.A0A = str4;
                            AbstractC88894Cm.A05(bitSet, c46122Lrc.A03, 11);
                            c46122Lrc.A0D();
                            c38662IUd = c46122Lrc.A01;
                            lithoView = lithoView3;
                            break;
                        }
                    }
                }
                break;
            default:
                LTN ltn = (LTN) this.A00;
                CallerContext callerContext2 = LTN.A09;
                C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
                C48719NNc.A01(ltn.getContext(), ltn.A01, AbstractC44810L6p.A0H(ltn.A07));
                Window window = ltn.requireActivity().getWindow();
                if (window != null) {
                    c93774aF.A02(window, ECF.A0v(ltn.A05));
                    return;
                }
                return;
        }
        lithoView.A10(c38662IUd);
    }
}
