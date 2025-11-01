package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorConfiguration;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.widget.text.BetterEditTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWC extends C62082rd implements HNW {
    public static final ImmutableList A04 = ImmutableList.m411of((Object) new C52P(48, 56));
    public static final String __redex_internal_original_name = "PaymentContactSelectorFragment";
    public C30415EMd A00;
    public BetterEditTextView A01;
    public LithoView A02;
    public final C0M4 A03 = ECF.A0V(this, 66203);

    @NeverInline
    public static C35323Gq5 A01(EWC ewc) {
        FbUserSession fbUserSessionA09 = ECJ.A09(ewc);
        AbstractC272018e.A05(148007);
        C32960Fg4 c32960Fg4 = new C32960Fg4();
        c32960Fg4.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C35323Gq5(fbUserSessionA09, c32960Fg4);
    }

    public static InterfaceC36393HQs A02(EWC ewc) {
        Bundle bundle = ewc.mArguments;
        Preconditions.checkNotNull(bundle);
        if (((PaymentContactSelectorConfiguration) bundle.getParcelable("contact_selector_config")).A01) {
            return (C35316Gpy) AbstractC165617oR.A0l(ewc, 99291);
        }
        FbUserSession fbUserSessionA09 = ECJ.A09(ewc);
        AbstractC272018e.A05(148007);
        C32960Fg4 c32960Fg4 = new C32960Fg4();
        c32960Fg4.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C35323Gq5(fbUserSessionA09, c32960Fg4);
    }

    /* JADX WARN: Finally extract failed */
    public static void A03(FbUserSession fbUserSession, InterfaceC36393HQs interfaceC36393HQs, EWC ewc) {
        C46950MXr c46950MXr;
        AbstractC272018e.A05(99232);
        C33989FzT c33989FzT = (C33989FzT) C1C7.A04(fbUserSession, 99813);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(646);
        Bundle bundle = ewc.mArguments;
        Preconditions.checkNotNull(bundle);
        String string = bundle.getString(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
        Iterator it = c33989FzT.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                c46950MXr = null;
                break;
            } else {
                c46950MXr = (C46950MXr) it.next();
                if (c46950MXr.A04.equals(string)) {
                    break;
                }
            }
        }
        Context context = ewc.getContext();
        Preconditions.checkNotNull(c46950MXr);
        Bundle bundle2 = bundle.getBundle("extras_bundle");
        AbstractC272018e.A0F(c4mp);
        try {
            F3O f3o = new F3O();
            f3o.A04 = (EJL) C272118f.A01(99552);
            f3o.A03 = AbstractC22352AkD.A0J(context, 66203);
            f3o.A00 = context;
            f3o.A02 = fbUserSession;
            f3o.A05 = c46950MXr;
            f3o.A01 = bundle2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            Context contextRequireContext = ewc.requireContext();
            GLC glc = new GLC(f3o, "payment_contact_selector");
            glc.A01(new F3M(ewc, 10));
            glc.A09.add((Object) ewc);
            glc.A06.add((Object) interfaceC36393HQs);
            C30415EMd c30415EMdA00 = C34259GFd.A00(contextRequireContext, fbUserSession, glc);
            ewc.A00 = c30415EMdA00;
            c30415EMdA00.A0E("");
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A04(EWC ewc, ImmutableList immutableList) {
        LithoView lithoView = ewc.A02;
        if (lithoView != null) {
            C22957AuU c22957AuUA05 = C22945AuI.A05(lithoView.A0A);
            c22957AuUA05.A2O(immutableList);
            C0M4 c0m4 = ewc.A03;
            AbstractC22353AkE.A1G(c22957AuUA05, ECF.A0v(c0m4));
            c22957AuUA05.A0D();
            ewc.A02.A11(c22957AuUA05.A01);
            ECF.A1L(ewc.A02, ECF.A0v(c0m4));
        }
    }

    @Override // p000X.HNW
    public /* bridge */ /* synthetic */ void CD6(boolean z) {
        if (z) {
            return;
        }
        A04(this, A04);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1273920312);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e05fa);
        C0DX.A08(1443753105, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b10cb);
        this.A01 = (BetterEditTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10cf);
        C0M4 c0m4 = this.A03;
        C18P.A11(view, ECF.A0v(c0m4));
        C18P.A11(this.A01, ECF.A0v(c0m4));
        this.A01.setHintTextColor(ECF.A0v(c0m4).BCT());
        this.A01.setHint(getString(2132030165));
        AbstractC22355AkG.A16(this.A01, ECF.A0v(c0m4));
        C18P.A11(this.A02, ECF.A0v(c0m4));
        BetterEditTextView betterEditTextView = this.A01;
        if (betterEditTextView != null) {
            betterEditTextView.requestFocus();
            this.A01.addTextChangedListener(new FG9(this, 1));
        }
        Bundle bundle2 = this.mArguments;
        Preconditions.checkNotNull(bundle2);
        PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = (PaymentContactSelectorConfiguration) bundle2.getParcelable("contact_selector_config");
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        if (!paymentContactSelectorConfiguration.A01) {
            A03(fbUserSessionA09, A02(this), this);
            return;
        }
        A04(this, A04);
        NjN njN = (NjN) C272118f.A01(132068);
        ListenableFuture listenableFutureA07 = njN.A07(fbUserSessionA09, null);
        L7T l7t = new L7T(njN, 48);
        C1E5 c1e5 = C1E5.A01;
        ED8.A03(C2AA.A02(l7t, listenableFutureA07, c1e5), fbUserSessionA09, this, c1e5, 76);
    }
}
