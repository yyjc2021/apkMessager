package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderV2View;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.base.Preconditions;

/* renamed from: X.Nci, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48886Nci implements Observer {

    /* renamed from: $t */
    public final int f2860$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C48886Nci(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2860$t = i;
        this.A00 = obj4;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = obj3;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        int i;
        InterfaceC44543KyP interfaceC44543KyP;
        C36443HSz c36443HSzA0Y;
        Object objValueOf;
        switch (this.f2860$t) {
            case 0:
                NPO npo = (NPO) obj;
                C24750yX.A0G(npo, 0);
                if (NPO.A07(npo)) {
                    C273418w.A0G((C273418w) this.A00);
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    objValueOf = npo.A01;
                } else if (NPO.A05(npo)) {
                    Throwable th = npo.A02;
                    if (th instanceof OKB) {
                        C24750yX.A0K(th, "null cannot be cast to non-null type com.fbpay.auth.models.AuthVerificationException");
                        i = ((OKB) th).mNumRemainingAttempts;
                    } else {
                        boolean z = th instanceof OKH;
                        i = -1;
                        if (z) {
                            i = -2;
                        }
                    }
                    C273418w.A0G((C273418w) this.A00);
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    objValueOf = Integer.valueOf(i);
                }
                C44871L9k c44871L9kA0a = AbstractC44810L6p.A0a(c36443HSzA0Y, objValueOf, 0);
                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                C18P.A1I(c44871L9kA0a, c36624HaZ);
                AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0a, interfaceC44543KyP);
                break;
            case 1:
                MHY mhy = (MHY) AbstractC93744aC.A0h(MHY.A00, AnonymousClass001.A01(obj));
                if (mhy == null) {
                    mhy = MHY.A03;
                }
                int iOrdinal = mhy.ordinal();
                if (iOrdinal == 1) {
                    C34820Gfu c34820Gfu = ((C48253My5) this.A03).A00;
                    if (c34820Gfu != null) {
                        c34820Gfu.DDQ();
                    }
                    ((C93814aK) this.A02).A05(-1);
                    C46892MUz c46892MUz = (C46892MUz) AbstractC165617oR.A0o(this.A01);
                    Observer observer = c46892MUz.A01;
                    if (observer != null) {
                        c46892MUz.A00.removeObserver(observer);
                    }
                    ((OWU) this.A00).Bdf();
                    break;
                } else if (iOrdinal == 2) {
                    C34820Gfu c34820Gfu2 = ((C48253My5) this.A03).A00;
                    if (c34820Gfu2 != null) {
                        c34820Gfu2.DDQ();
                    }
                    ((C93814aK) this.A02).A05(-1);
                    C46892MUz c46892MUz2 = (C46892MUz) AbstractC165617oR.A0o(this.A01);
                    Observer observer2 = c46892MUz2.A01;
                    if (observer2 != null) {
                        c46892MUz2.A00.removeObserver(observer2);
                    }
                    ((OWU) this.A00).Bde();
                    break;
                }
                break;
            case 2:
                AbstractC44810L6p.A19(this, this.A02);
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                C32958Fg0 c32958Fg0 = (C32958Fg0) AbstractC272018e.A07((Context) this.A01, 100072);
                MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                if (messengerBugReporterMenuBottomSheetDialogFragment.getActivity() != null) {
                    CallerContext callerContext = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                    FbUserSession fbUserSession = messengerBugReporterMenuBottomSheetDialogFragment.A00;
                    AnonymousClass066.A00(fbUserSession);
                    c32958Fg0.A00(messengerBugReporterMenuBottomSheetDialogFragment.getActivity().BH4(), fbUserSession, (ThreadKey) this.A03, threadSummary);
                    break;
                }
                break;
            case 3:
                MVN mvn = (MVN) obj;
                LTW ltw = (LTW) this.A00;
                View viewA07 = AbstractC22352AkD.A07(ltw, R.id._name_removed__res_0x7f0b171c);
                String str = mvn.A06;
                if (viewA07 instanceof LegacyNavigationBar) {
                    ((LegacyNavigationBar) viewA07).D5Z(str);
                }
                PaymentsPinHeaderV2View paymentsPinHeaderV2View = (PaymentsPinHeaderV2View) this.A02;
                paymentsPinHeaderV2View.A00.setText(mvn.A05);
                AnonymousClass066.A00(ltw.A03);
                paymentsPinHeaderV2View.A01.setText(mvn.A01);
                ltw.A08.setText(mvn.A00);
                ((TextView) this.A01).setText(mvn.A04);
                ((TextInputLayout) this.A03).A0Z(mvn.A02);
                ltw.A02.setText(mvn.A03);
                break;
            case 4:
                MTW mtw = (MTW) obj;
                DialogC37024HhJ dialogC37024HhJ = (DialogC37024HhJ) this.A00;
                dialogC37024HhJ.setTitle(mtw.A03);
                dialogC37024HhJ.A04(mtw.A02);
                dialogC37024HhJ.A03(-1, mtw.A00, DialogInterfaceOnClickListenerC48749NQv.A01(this, 50));
                dialogC37024HhJ.A03(-2, mtw.A01, DialogInterfaceOnClickListenerC48749NQv.A01(this, 51));
                dialogC37024HhJ.show();
                AbstractC44810L6p.A19(this, this.A01);
                break;
            case 5:
                NPO npo2 = (NPO) obj;
                LLC llc = (LLC) this.A00;
                llc.A00.setVisibility(AbstractC165627oS.A01(NPO.A06(npo2) ? 1 : 0));
                if (!NPO.A07(npo2)) {
                    if (NPO.A05(npo2)) {
                        AbstractC44810L6p.A19(this, this.A03);
                        llc.AUg((Bundle) this.A02, null, npo2.A02);
                        break;
                    }
                } else {
                    AbstractC44810L6p.A19(this, this.A03);
                    llc.AUg((Bundle) this.A02, (C48643NDz) this.A01, null);
                    break;
                }
                break;
            default:
                MPZ mpz = (MPZ) obj;
                boolean zEqualsIgnoreCase = "LOCKED".equalsIgnoreCase(mpz.A00);
                TextView textView = (TextView) this.A03;
                textView.setText(zEqualsIgnoreCase ? 2132022656 : 2132022653);
                int iA04 = AbstractC36437HSs.A04("DELETED".equalsIgnoreCase(mpz.A00) ? 1 : 0);
                textView.setVisibility(iA04);
                View view = (View) this.A02;
                Preconditions.checkNotNull(view);
                view.setVisibility(iA04);
                View view2 = (View) this.A01;
                Preconditions.checkNotNull(view2);
                view2.setVisibility(iA04);
                break;
        }
    }
}
