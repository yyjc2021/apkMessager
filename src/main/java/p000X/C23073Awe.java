package p000X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.messaging.fxcal.cds.settings.FxCdsSettingsBaseActivity;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.mig.input.phonenumber.countrypicker.MigCountryCodePickerDialogFragment;
import com.facebook.orca.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Awe */
/* loaded from: classes6.dex */
public final class C23073Awe extends AbstractC12040Wu {

    /* renamed from: $t */
    public final int f1044$t;
    public final Object A00;

    public C23073Awe(Object obj, int i) {
        this.f1044$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC12040Wu
    public void A02(Context context, Fragment fragment, C0X0 c0x0) {
        int i;
        C23938BRp c23938BRp;
        C23938BRp c23938BRp2;
        BRU bru;
        C23938BRp c23938BRp3;
        BRU bru2;
        C23938BRp c23938BRp4;
        BRU bru3;
        C34491e2 c34491e2;
        InterfaceC75833dh interfaceC75833dh;
        C37434Hqa c37434Hqa;
        switch (this.f1044$t) {
            case 1:
                boolean zA1a = AbstractC22361AkM.A1a(c0x0, fragment, context);
                C23341B4m c23341B4m = (C23341B4m) this.A00;
                Integer numValueOf = null;
                if (fragment instanceof C34251de) {
                    C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
                    C2ON c2onA01 = C23341B4m.A01(c23341B4m);
                    C0WC c0wc = C23341B4m.A04(c23341B4m).A0D;
                    String str = (c0wc == null || (c23938BRp4 = (C23938BRp) c0wc.getValue()) == null || (bru3 = c23938BRp4.A02) == null) ? null : bru3.A0B;
                    C0WC c0wc2 = C23341B4m.A04(c23341B4m).A0D;
                    String str2 = (c0wc2 == null || (c23938BRp3 = (C23938BRp) c0wc2.getValue()) == null || (bru2 = c23938BRp3.A02) == null) ? null : bru2.A08;
                    C0WC c0wc3 = C23341B4m.A04(c23341B4m).A0D;
                    String str3 = (c0wc3 == null || (c23938BRp2 = (C23938BRp) c0wc3.getValue()) == null || (bru = c23938BRp2.A02) == null) ? null : bru.A0A;
                    C0WC c0wc4 = C23341B4m.A04(c23341B4m).A0D;
                    if (c0wc4 != null && (c23938BRp = (C23938BRp) c0wc4.getValue()) != null) {
                        numValueOf = Integer.valueOf(c23938BRp.A00);
                    }
                    String strA02 = C27840D9e.A02(c23341B4m);
                    if (AbstractC18130li.A0V(String.valueOf(c23341B4m.A0H), "AI_HOME", false) || c23341B4m.A0H == EnumC28021Bz.A09) {
                        i = 2;
                    } else if (C23341B4m.A04(c23341B4m).A0E) {
                        i = 999;
                        if (C23341B4m.A05(c23341B4m) == EnumC28021Bz.A2g) {
                            i = 9;
                        }
                    } else {
                        i = 6;
                    }
                    long jA02 = C27862DAx.A02(str);
                    long jA01 = C27862DAx.A01(str2);
                    if (str2 == null) {
                        str3 = null;
                    }
                    C27862DAx.A05(c2onA01, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_shown", str3, strA02, C27862DAx.A04(false, false, false), C18O.A0x("agent_index", AbstractC93754aD.A0s(numValueOf)), i);
                    c23341B4m.setUserVisibleHint(zA1a);
                    return;
                }
                return;
            case 2:
                ((LWD) this.A00).A0Y(fragment);
                return;
            case 3:
            case 4:
            case 6:
            case 8:
            default:
                return;
            case 5:
                AbstractC93764aE.A13(c0x0, fragment, context);
                ((EW8) this.A00).A1e();
                return;
            case 7:
                if (fragment instanceof C34491e2) {
                    c34491e2 = (C34491e2) fragment;
                    interfaceC75833dh = ((DeletionFlowFragment) this.A00).A0C;
                    break;
                } else {
                    return;
                }
            case 9:
                C18P.A1I(fragment, context);
                MsgrQuicksnapViewerFragment.A0D((MsgrQuicksnapViewerFragment) this.A00, false);
                return;
            case 10:
                if (fragment instanceof C34491e2) {
                    c34491e2 = (C34491e2) fragment;
                    interfaceC75833dh = ((ThreadManagerSeeAllFragment) this.A00).A06;
                    break;
                } else {
                    return;
                }
            case 11:
                AbstractC93764aE.A13(c0x0, fragment, context);
                Object obj = this.A00;
                if (obj == null || !(fragment instanceof C37434Hqa) || (c37434Hqa = (C37434Hqa) fragment) == null) {
                    return;
                }
                c37434Hqa.A0E.add(obj);
                return;
            case 12:
                AbstractC93764aE.A13(c0x0, fragment, context);
                if (fragment instanceof MigCountryCodePickerDialogFragment) {
                    ((MigCountryCodePickerDialogFragment) fragment).A00 = ((C41681s6) this.A00).A0E(C25490BxS.class, "MigPhoneNumberInput", 1236338802);
                    return;
                }
                return;
        }
        c34491e2.A1e(interfaceC75833dh);
    }

    @Override // p000X.AbstractC12040Wu
    public void A05(View view, Fragment fragment, C0X0 c0x0) {
        C09Z c09z;
        switch (this.f1044$t) {
            case 3:
                AbstractC93764aE.A13(c0x0, fragment, view);
                if (fragment instanceof C37434Hqa) {
                    C23360B5g.A01((C23360B5g) this.A00);
                    break;
                }
                break;
            case 11:
                AbstractC93764aE.A13(c0x0, fragment, view);
                Dialog dialog = null;
                if ((fragment instanceof C37434Hqa) && (c09z = (C09Z) fragment) != null) {
                    dialog = c09z.mDialog;
                }
                if (AbstractC93744aC.A1S(fragment) && dialog != null) {
                    C5ET.A00(dialog);
                    break;
                }
                break;
            case 15:
                AbstractC93764aE.A13(c0x0, fragment, view);
                CD4 cd4 = (CD4) this.A00;
                TextView textView = (TextView) view.findViewById(R.id._name_removed__res_0x7f0b15d0);
                if (textView != null) {
                    String strA0v = C18N.A0v(AbstractC22353AkE.A0j(cd4.A04), 1225827947391615522L);
                    C24750yX.A0F(strA0v);
                    if (strA0v.length() <= 0) {
                        strA0v = C18N.A0t(view.getContext(), 2132024221);
                    }
                    textView.setText(strA0v);
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A08(Fragment fragment) {
        switch (this.f1044$t) {
            case 7:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                if (deletionFlowFragment.A06 != fragment && (fragment instanceof C34491e2)) {
                    deletionFlowFragment.A06 = (C34491e2) fragment;
                    DeletionFlowFragment.A01(deletionFlowFragment);
                    break;
                }
                break;
            case 10:
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A00;
                if (threadManagerSeeAllFragment.A03 != fragment && (fragment instanceof C34491e2)) {
                    threadManagerSeeAllFragment.A03 = (C34491e2) fragment;
                    ThreadManagerSeeAllFragment.A01(threadManagerSeeAllFragment);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC12040Wu
    public void A0A(Fragment fragment, C0X0 c0x0) {
        FbFragmentActivity fbFragmentActivity;
        switch (this.f1044$t) {
            case 0:
                MSGBloksActivity mSGBloksActivity = (MSGBloksActivity) this.A00;
                if (mSGBloksActivity.BH4().A0T() != 0 || mSGBloksActivity.isFinishing()) {
                    return;
                }
                mSGBloksActivity.finish();
                return;
            case 1:
            case 2:
            case 3:
            case 7:
            case 10:
            case 11:
            case 12:
            case 15:
            default:
                return;
            case 4:
                C24750yX.A0I(c0x0, fragment);
                List listA11 = AbstractC22353AkE.A11(c0x0);
                C24750yX.A0C(listA11);
                int i = 0;
                if (!(listA11 instanceof Collection) || !listA11.isEmpty()) {
                    for (Object obj : listA11) {
                        AbstractC93754aD.A1J(obj);
                        if ((obj instanceof InterfaceC50494OVh) && (i = i + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                if ((fragment instanceof InterfaceC50494OVh) && i == 0) {
                    AbstractC22352AkD.A1R(this.A00);
                    return;
                }
                return;
            case 5:
                C24750yX.A0I(c0x0, fragment);
                if (AbstractC22353AkE.A11(c0x0).isEmpty()) {
                    AbstractC22359AkK.A1O((EW8) this.A00);
                    return;
                }
                return;
            case 6:
                C24750yX.A0I(c0x0, fragment);
                if (fragment instanceof InterfaceC50494OVh) {
                    List listA112 = AbstractC22353AkE.A11(c0x0);
                    C24750yX.A0C(listA112);
                    if (!(listA112 instanceof Collection) || !listA112.isEmpty()) {
                        Iterator it = listA112.iterator();
                        while (it.hasNext()) {
                            if (it.next() instanceof InterfaceC50494OVh) {
                                return;
                            }
                        }
                    }
                    ((FxCdsSettingsBaseActivity) this.A00).finish();
                    return;
                }
                return;
            case 8:
                C24750yX.A0I(c0x0, fragment);
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                if (!AbstractC22353AkE.A11(fbFragmentActivity.BH4()).isEmpty()) {
                    return;
                }
                fbFragmentActivity.finish();
                return;
            case 9:
                C24750yX.A0I(c0x0, fragment);
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A00;
                View view = msgrQuicksnapViewerFragment.mView;
                if (view != null) {
                    view.post(new RunnableC28626DeB(msgrQuicksnapViewerFragment));
                    return;
                }
                return;
            case 13:
            case 14:
            case 17:
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                fbFragmentActivity.finish();
                return;
            case 16:
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                fbFragmentActivity.BH4().A1H(this);
                fbFragmentActivity.finish();
                return;
            case 18:
                C24750yX.A0I(c0x0, fragment);
                fbFragmentActivity = (FbFragmentActivity) this.A00;
                fbFragmentActivity.finish();
                return;
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        switch (this.f1044$t) {
            case 11:
                C24750yX.A0I(c0x0, fragment);
                if (!(fragment instanceof C37434Hqa)) {
                    return;
                }
                break;
            case 12:
                C24750yX.A0G(c0x0, 0);
                break;
            case 18:
                C24750yX.A0I(c0x0, fragment);
                ((FbFragmentActivity) this.A00).finish();
                return;
            default:
                return;
        }
        c0x0.A1H(this);
    }
}
