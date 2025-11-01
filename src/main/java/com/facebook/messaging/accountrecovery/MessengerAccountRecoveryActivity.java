package com.facebook.messaging.accountrecovery;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.C0A7;
import p000X.C18N;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC44265Ktm;
import p000X.InterfaceC50410ORl;
import p000X.InterfaceC50411ORm;
import p000X.InterfaceC50412ORn;
import p000X.InterfaceC50413ORo;
import p000X.InterfaceC50414ORp;
import p000X.LTQ;
import p000X.LTR;

/* loaded from: classes9.dex */
public class MessengerAccountRecoveryActivity extends FbFragmentActivity implements InterfaceC44265Ktm, InterfaceC33671cR, InterfaceC50410ORl, InterfaceC50411ORm, InterfaceC50412ORn, InterfaceC50413ORo, InterfaceC50414ORp {
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String stringExtra;
        super.A31(bundle);
        this.A00 = "";
        this.A01 = "";
        Intent intent = getIntent();
        if (intent != null) {
            this.A02 = AbstractC44811L6q.A1Z("extra_from_switch_account", intent);
            stringExtra = intent.getStringExtra("account_user_id");
        } else {
            stringExtra = null;
        }
        setContentView(C01932._name_removed__res_0x7f1e041d);
        LTR ltr = new LTR();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("user_identifier", stringExtra);
        ltr.setArguments(bundleA0G);
        ltr.A06 = this;
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0O(ltr, R.id._name_removed__res_0x7f0b0042);
        c0a7A0F.A06();
    }

    @Override // p000X.InterfaceC44265Ktm
    public void BnN(AccountCandidateModel accountCandidateModel) {
        LTQ ltq = (LTQ) BH4().A0X(R.id._name_removed__res_0x7f0b0e36);
        if (ltq != null) {
            ltq.A09 = this.A03;
            ltq.A02 = accountCandidateModel;
            accountCandidateModel.A03();
            LTQ.A02(ltq);
            return;
        }
        LTQ ltq2 = new LTQ();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("selected_account", accountCandidateModel);
        bundleA0G.putBoolean("extra_from_switch_account", this.A02);
        ltq2.setArguments(bundleA0G);
        ltq2.A06 = this;
        AbstractC44812L6r.A1M(AbstractC22357AkI.A0F(this), ltq2, R.id._name_removed__res_0x7f0b0042);
    }
}
