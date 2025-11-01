package com.facebook.base.fragment;

import android.content.Intent;
import android.os.Handler;
import com.facebook.auth.login.p006ui.AuthFragmentBase;
import com.facebook.auth.login.p006ui.FirstPartySsoFragment;
import com.facebook.auth.login.p006ui.PasswordCredentialsFragment;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxCaaLoginSaveCredentialsFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationReactivatingAccountFragment;
import com.google.common.base.Preconditions;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C113475Ty;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C46886MUs;
import p000X.C46960MYe;
import p000X.C47769Mnt;
import p000X.C62082rd;
import p000X.C93814aK;
import p000X.InterfaceC50420ORv;
import p000X.InterfaceC50504OVv;
import p000X.N1W;
import p000X.NFA;
import p000X.NON;
import p000X.OA7;

/* loaded from: classes9.dex */
public class AbstractNavigableFragment extends C62082rd implements NavigableFragment {
    public Intent A00;
    public InterfaceC50504OVv A01;
    public Intent A03;
    public final C0M4 A04 = AbstractC93744aC.A0G();
    public boolean A02 = false;

    private void A0B(Intent intent) {
        this.A03 = null;
        if (this.A02) {
            String strA0Z = AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(this), ": Fragment already finished");
            Intent intent2 = this.A00;
            if (intent2 != null) {
                strA0Z = AnonymousClass001.A0Z(intent2, " with saved intent: ", AnonymousClass001.A0n(strA0Z));
            }
            C18960nH.A02(AbstractNavigableFragment.class, strA0Z);
            C18N.A0I(this.A04).DBI("FRAGMENT_NAVIGATION", strA0Z);
            return;
        }
        InterfaceC50504OVv interfaceC50504OVv = this.A01;
        if (interfaceC50504OVv == null) {
            String strA0Z2 = AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(this), ": No navigation listener set; saving intent.");
            C18960nH.A05(AbstractNavigableFragment.class, strA0Z2, new Throwable());
            C18N.A0I(this.A04).DBI("FRAGMENT_NAVIGATION", strA0Z2);
            this.A00 = intent;
        } else {
            interfaceC50504OVv.C5p(intent, this);
        }
        this.A02 = true;
    }

    public void A1X() {
        if (this instanceof NeueNuxContactImportFragment) {
            NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this;
            if (neueNuxContactImportFragment.A0A) {
                neueNuxContactImportFragment.A09 = false;
                neueNuxContactImportFragment.A0A = false;
                neueNuxContactImportFragment.A1e(null, null);
                C0M4 c0m4 = neueNuxContactImportFragment.A0F;
                if (((C47769Mnt) c0m4.get()).A00) {
                    ((C47769Mnt) c0m4.get()).A00 = false;
                    ((N1W) neueNuxContactImportFragment.A0G.get()).A01(false, false);
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof NeueNuxCaaLoginSaveCredentialsFragment) {
            ((NuxFragment) this).A1e(null, null);
            return;
        }
        if (this instanceof PhoneReconfirmationReactivatingAccountFragment) {
            PhoneReconfirmationReactivatingAccountFragment.A02((PhoneReconfirmationReactivatingAccountFragment) this);
            return;
        }
        if (this instanceof PartialNuxCameraFragment) {
            PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this;
            C113475Ty c113475Ty = partialNuxCameraFragment.A0M;
            AnonymousClass066.A00(c113475Ty);
            if (c113475Ty.A09.A00 == 1.0d) {
                partialNuxCameraFragment.A03.setVisibility(0);
                partialNuxCameraFragment.A0J.setVisibility(4);
                C46886MUs c46886MUs = partialNuxCameraFragment.A0E;
                if (c46886MUs != null && c46886MUs.A03.A00 != null) {
                    PartialNuxCameraFragment.A01(partialNuxCameraFragment);
                }
            } else {
                PartialNuxCameraFragment.A02(partialNuxCameraFragment);
            }
            NON non = partialNuxCameraFragment.A0C;
            AnonymousClass066.A00(non);
            Preconditions.checkState(non.A0D);
            if (non.A0C) {
                partialNuxCameraFragment.A08.setVisibility(4);
            }
            C93814aK c93814aK = partialNuxCameraFragment.A0F;
            AnonymousClass066.A00(c93814aK);
            c93814aK.A02();
            return;
        }
        if (this instanceof ConfirmPhoneFragment) {
            ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) this;
            ConfirmPhoneFragment.A01(confirmPhoneFragment);
            NFA nfa = confirmPhoneFragment.A0R;
            String str = nfa.A01;
            nfa.A01 = null;
            if (str != null) {
                ConfirmPhoneFragment.A02(confirmPhoneFragment, str);
                return;
            }
            InterfaceC50420ORv interfaceC50420ORv = confirmPhoneFragment.A0Q;
            C24750yX.A0G(interfaceC50420ORv, 0);
            nfa.A00 = interfaceC50420ORv;
            return;
        }
        if (!(this instanceof PasswordCredentialsFragment)) {
            if (this instanceof FirstPartySsoFragment) {
                FirstPartySsoFragment firstPartySsoFragment = (FirstPartySsoFragment) this;
                AbstractC44811L6q.A0z(firstPartySsoFragment.A00.A01, "com.facebook.orca.login.AuthStateMachineMonitor.SHOWING_LOGIN_UI");
                FirstPartySsoFragment.A01(firstPartySsoFragment);
                return;
            }
            return;
        }
        PasswordCredentialsFragment passwordCredentialsFragment = (PasswordCredentialsFragment) this;
        if (passwordCredentialsFragment.A08.Ax1() != ViewerContext.A01) {
            C46960MYe c46960MYe = passwordCredentialsFragment.A02;
            AnonymousClass066.A00(passwordCredentialsFragment.A03);
            c46960MYe.A00();
            passwordCredentialsFragment.A1Y(AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.AUTH_COMPLETE"));
        }
    }

    public void A1Y(Intent intent) {
        if (isResumed()) {
            A0B(intent);
        } else {
            this.A03 = intent;
        }
    }

    public boolean A1Z() {
        if (!(this instanceof AuthFragmentBase)) {
            return this.A01.COa();
        }
        AuthFragmentBase authFragmentBase = (AuthFragmentBase) this;
        if (((AbstractNavigableFragment) authFragmentBase).A01.COa()) {
            return true;
        }
        authFragmentBase.A1b();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.fragment.NavigableFragment
    public void D1j(InterfaceC50504OVv interfaceC50504OVv) {
        Intent intent;
        this.A01 = interfaceC50504OVv;
        if (interfaceC50504OVv == null || (intent = this.A00) == null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0Y(this));
        String strA0Z = AnonymousClass001.A0Z(intent, ": Saved intent found: ", sbA0k);
        C18960nH.A05(AbstractNavigableFragment.class, strA0Z, new Throwable());
        C18N.A0I(this.A04).DBI("FRAGMENT_NAVIGATION", strA0Z);
        new Handler().post(new OA7(this, interfaceC50504OVv));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1738238018);
        super.onDestroyView();
        this.A02 = false;
        C0DX.A08(-1407653586, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int iA02 = C0DX.A02(-435070811);
        super.onResume();
        Intent intent = this.A03;
        if (intent != null) {
            A0B(intent);
            this.A03 = null;
        }
        if (!this.A02) {
            A1X();
        }
        C0DX.A08(1636888093, iA02);
    }
}
