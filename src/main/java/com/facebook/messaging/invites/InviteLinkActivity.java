package com.facebook.messaging.invites;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import p000X.AbstractC08940Hq;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C15450fI;
import p000X.C16070gR;
import p000X.C1A9;
import p000X.C1E6;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C32903FeQ;
import p000X.C51S;
import p000X.ECH;
import p000X.ED8;
import p000X.EGU;
import p000X.InterfaceC12750aj;

/* loaded from: classes7.dex */
public class InviteLinkActivity extends FbFragmentActivity {
    public C32903FeQ A00;
    public C51S A01;
    public Executor A02;
    public C1A9 A03;
    public InterfaceC12750aj A04;

    public static void A1A(Intent intent, InviteLinkActivity inviteLinkActivity) {
        new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW", 603979776, intent.getExtras())).Bd4(inviteLinkActivity, AbstractC93734aB.A0H("fb-messenger://threads"));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e036d);
        this.A04 = EGU.A00(this, 12);
        this.A00 = (C32903FeQ) AbstractC272018e.A07(this, 99530);
        this.A01 = (C51S) C28231Dh.A01(this, 65901);
        this.A02 = ECH.A17();
        this.A03 = (C1A9) C272118f.A01(66220);
        String stringExtra = getIntent().getStringExtra("invite_token");
        Preconditions.checkArgument(!Platform.stringIsNullOrEmpty(stringExtra));
        Intent intent = getIntent();
        C32903FeQ c32903FeQ = this.A00;
        Preconditions.checkNotNull(c32903FeQ);
        C1E6.A0E(ED8.A00(intent, this, 24), c32903FeQ.A00(A2g(), stringExtra), this.A02);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        overridePendingTransition(0, 0);
        super.finish();
    }
}
