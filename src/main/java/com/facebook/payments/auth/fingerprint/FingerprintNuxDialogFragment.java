package com.facebook.payments.auth.fingerprint;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C1E6;
import p000X.C272118f;
import p000X.C2AH;
import p000X.C37893Hzj;
import p000X.C41804Jnv;
import p000X.C46932MWw;
import p000X.C47307Mfu;
import p000X.C49192Niz;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.ECH;
import p000X.ECJ;
import p000X.LFk;
import p000X.N2D;
import p000X.N2O;
import p000X.NOr;
import p000X.NjG;

/* loaded from: classes9.dex */
public class FingerprintNuxDialogFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public C46932MWw A01;
    public N2D A02;
    public N2O A03;
    public Executor A04;
    public boolean A05;
    public boolean A06;
    public C49192Niz A07;
    public NOr A08;
    public final C0M4 A09 = AbstractC36439HSu.A0Q();
    public final C47307Mfu A0A = (C47307Mfu) C272118f.A01(131448);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(getContext());
        ((C41804Jnv) c37893HzjA0T).A01.A0I = false;
        c37893HzjA0T.A03(2132029417);
        c37893HzjA0T.A02(2132029415);
        DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T, this, 42, 2132029413);
        return DialogInterfaceOnClickListenerC48749NQv.A00(c37893HzjA0T, this, 41, 2132021611);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        if (i2 != -1) {
            A10();
            return;
        }
        String stringExtra = intent.getStringExtra("user_entered_pin");
        AnonymousClass066.A00(stringExtra);
        NjG njGA0i = AbstractC44812L6r.A0i();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        C2AH c2ahA02 = njGA0i.A02(fbUserSession, stringExtra);
        LFk lFkA00 = LFk.A00(this, 30);
        Executor executor = this.A04;
        AnonymousClass066.A00(executor);
        C1E6.A0E(lFkA00, c2ahA02, executor);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(518004311);
        super.onCreate(bundle);
        this.A00 = ECJ.A09(this);
        this.A02 = (N2D) AbstractC165617oR.A0l(this, 131997);
        this.A03 = (N2O) AbstractC165617oR.A0l(this, 132013);
        this.A01 = (C46932MWw) AbstractC165617oR.A0l(this, 132008);
        this.A04 = ECH.A17();
        this.A07 = (C49192Niz) AbstractC272018e.A05(132009);
        this.A08 = AbstractC44814L6t.A0W();
        this.A06 = AbstractC44810L6p.A1S(requireArguments(), "is_pin_present");
        if (bundle != null) {
            this.A05 = bundle.getBoolean("is_hidden");
        }
        C0DX.A08(-360234738, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_hidden", this.A05);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        int iA02 = C0DX.A02(-1125158264);
        super.onStart();
        if (this.A05 && (dialog = this.mDialog) != null) {
            dialog.hide();
            this.A05 = true;
        }
        C0DX.A08(1233724032, iA02);
    }
}
