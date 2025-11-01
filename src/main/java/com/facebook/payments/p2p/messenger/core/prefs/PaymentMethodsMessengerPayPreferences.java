package com.facebook.payments.p2p.messenger.core.prefs;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodWithBalance;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC165617oR;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC85763z2;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C180158da;
import p000X.C186188pa;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1Dq;
import p000X.C28251Dj;
import p000X.C2AA;
import p000X.C2AH;
import p000X.C44993LIe;
import p000X.C45670LiB;
import p000X.C46956MYa;
import p000X.C48277MyU;
import p000X.C48388N2b;
import p000X.C48767Nac;
import p000X.C48772Nah;
import p000X.C48773Nai;
import p000X.C4EB;
import p000X.C4GG;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.ECG;
import p000X.ECJ;
import p000X.InterfaceC50557OYl;
import p000X.LAW;
import p000X.LT4;
import p000X.MHE;
import p000X.MWZ;
import p000X.NjN;
import p000X.O46;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentMethodsMessengerPayPreferences extends LT4 implements InterfaceC50557OYl {
    public PreferenceCategory A00;
    public FbUserSession A01;
    public C4EB A02;
    public C28251Dj A03;
    public C186188pa A04;
    public C180158da A05;
    public C48277MyU A06;
    public C48388N2b A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public final NjN A0G = AbstractC44814L6t.A0b();
    public final C0M4 A0F = AbstractC44811L6q.A0E();
    public final C0M4 A0E = AbstractC93744aC.A0G();
    public boolean A0D = true;

    public static C44993LIe A01(Fragment fragment, PaymentMethod paymentMethod) {
        C44993LIe c44993LIe = new C44993LIe(fragment.getContext());
        c44993LIe.A00 = paymentMethod;
        c44993LIe.setLayoutResource(C01932._name_removed__res_0x7f1e05fd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c44993LIe;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02() {
        ImmutableList immutableList;
        PreferenceCategory preferenceCategory = this.A00;
        if (preferenceCategory != null) {
            preferenceCategory.removeAll();
            ImmutableList immutableList2 = this.A0A;
            if (immutableList2 != null) {
                C4GG it = immutableList2.iterator();
                while (it.hasNext()) {
                    this.A00.addPreference(A01(this, (PaymentMethod) it.next()));
                }
            }
            if (this.A09 != null && (immutableList = this.A0B) != null) {
                C4GG it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    PaymentCard paymentCard = (PaymentCard) it2.next();
                    C44993LIe c44993LIeA01 = A01(this, paymentCard);
                    boolean z = true;
                    if (this.A0C.size() == 1) {
                        MHE mhe = MHE.A02;
                        if (paymentCard instanceof PartialPaymentCard) {
                            throw new IllegalAccessError("Cannot access category for locally constructed PaymentCard");
                        }
                        if (!mhe.equals(paymentCard.A03)) {
                            z = false;
                        }
                    }
                    c44993LIeA01.setOnPreferenceClickListener(new C48767Nac(this, paymentCard, z));
                    this.A00.addPreference(c44993LIeA01);
                }
            }
            ImmutableList immutableList3 = this.A08;
            if (immutableList3 != null) {
                C4GG it3 = immutableList3.iterator();
                while (it3.hasNext()) {
                    PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) it3.next();
                    C44993LIe c44993LIeA012 = A01(this, payPalBillingAgreement);
                    C48773Nai.A01(c44993LIeA012, payPalBillingAgreement, this, 5);
                    this.A00.addPreference(c44993LIeA012);
                }
            }
            if (this.A0D) {
                C48772Nah c48772Nah = new C48772Nah(this, 6);
                Context context = getContext();
                if (context != null) {
                    Preference preference = new Preference(context);
                    preference.setLayoutResource(C01932._name_removed__res_0x7f1e060a);
                    preference.setTitle(2132032919);
                    preference.setOnPreferenceClickListener(c48772Nah);
                    this.A00.addPreference(preference);
                }
            }
        }
    }

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = ECJ.A09(this);
        this.A04 = (C186188pa) AbstractC272018e.A05(65545);
        this.A07 = (C48388N2b) AbstractC165617oR.A0l(this, 132049);
        this.A03 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        this.A05 = (C180158da) C1C7.A04(this.A01, 66536);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e0661);
        this.A00.setTitle(2132032939);
        this.A02 = AbstractC93734aB.A0N(new C1Dq(this.A03), new LAW(this, 11), "com.facebook.messaging.payment.ACTION_PAYMENT_CARD_UPDATED");
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return true;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        NjN njN = this.A0G;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) "PAYPAL_BA", (Object) "DEBIT_CARD", (Object) "CREDIT_CARD", (Object) "STORED_VALUE_ACCOUNT");
        if (AbstractC85763z2.A02(njN.A00)) {
            return njN.A00;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A03("should_include_paypal");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45670LiB.class, null, "P2pPaymentMethodQuery", null, "fbandroid", null, 1853804120, 0, 915102274L, 915102274L, false, true));
        c84793wtA0F.A04 = 0L;
        C2AH c2ahA01 = C2AA.A01(new O46(njN, immutableListM414of, 4), ECG.A0A(fbUserSession, c84793wtA0F));
        njN.A00 = c2ahA01;
        return c2ahA01;
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        ImmutableCollection immutableCollectionM410of = (ImmutableCollection) obj;
        if (immutableCollectionM410of == null) {
            immutableCollectionM410of = ImmutableList.m410of();
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
        C4GG it = immutableCollectionM410of.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof PaymentCard) {
                builderA0x.add(next);
            }
            if (next instanceof PayPalBillingAgreement) {
                builderA0x2.add(next);
            }
            if (next instanceof PaymentMethodWithBalance) {
                builderA0x3.add(next);
            }
        }
        this.A0A = builderA0x3.build();
        this.A09 = builderA0x.build();
        this.A08 = builderA0x2.build();
        ImmutableList immutableList = this.A09;
        this.A0B = immutableList;
        ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
        C4GG it2 = immutableList.iterator();
        while (it2.hasNext()) {
            PaymentCard paymentCard = (PaymentCard) it2.next();
            if (paymentCard instanceof PartialPaymentCard) {
                throw new IllegalAccessError("Cannot access category for locally constructed PaymentCard");
            }
            if (paymentCard.A03.equals(MHE.A02)) {
                builderA0x4.add((Object) paymentCard);
            }
        }
        this.A0C = builderA0x4.build();
        A02();
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
        this.A0D = c46956MYa.A00;
        A02();
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A06 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i == 6) {
            if (i2 == -1) {
                PaymentsPreferenceActivity.A05(this.A06.A00);
            }
        } else {
            if (i != 1000 && i != 1001) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            C48388N2b c48388N2b = this.A07;
            FbUserSession fbUserSession = this.A01;
            AnonymousClass066.A00(fbUserSession);
            c48388N2b.A01(intent, fbUserSession, i, i2);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-754651936);
        super.onDestroy();
        C48388N2b c48388N2b = this.A07;
        ListenableFuture listenableFuture = c48388N2b.A0F;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            c48388N2b.A0F = null;
        }
        ListenableFuture listenableFuture2 = c48388N2b.A0G;
        if (listenableFuture2 != null) {
            listenableFuture2.cancel(true);
            c48388N2b.A0G = null;
        }
        ListenableFuture listenableFuture3 = c48388N2b.A0E;
        if (listenableFuture3 != null) {
            listenableFuture3.cancel(true);
            c48388N2b.A0E = null;
        }
        c48388N2b.A0B = null;
        this.A02.DGl();
        C0DX.A08(1731942219, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-723177449);
        super.onResume();
        this.A02.Cm1();
        C0DX.A08(-613066432, iA02);
    }
}
