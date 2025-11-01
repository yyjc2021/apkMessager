package com.facebook.browser.liteclient.report;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.rapidreporting.model.DialogConfig;
import com.facebook.rapidreporting.model.DialogStateData;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C34003Fzq;
import p000X.C38022I4p;
import p000X.C41670JlT;
import p000X.C48181MvR;
import p000X.C48641NDw;
import p000X.C48c;
import p000X.InterfaceC44460Kx2;
import p000X.NQ3;
import p000X.RunnableC42905KQj;
import p000X.RunnableC50186OFu;

/* loaded from: classes8.dex */
public final class BrowserRapidReportingHostActivity extends FbFragmentActivity implements InterfaceC44460Kx2 {
    public C38022I4p A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public FbUserSession A06;
    public C48641NDw A07;
    public C48181MvR A08;
    public C41670JlT A09;
    public final C273418w A0C = C18N.A0L();
    public final C273418w A0A = C273318u.A00(98656);
    public final C273418w A0B = AbstractC93734aB.A0d();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A06 = AbstractC22361AkM.A0B(this);
        this.A09 = (C41670JlT) AbstractC272018e.A07(this, 115375);
        this.A07 = (C48641NDw) AbstractC272018e.A07(this, 98655);
        C48181MvR c48181MvR = (C48181MvR) C272118f.A01(132517);
        this.A08 = c48181MvR;
        C24750yX.A0F(c48181MvR);
        String str = c48181MvR.A01;
        C48181MvR c48181MvR2 = this.A08;
        C24750yX.A0F(c48181MvR2);
        String strA0c = AnonymousClass001.A0c(str, c48181MvR2.A05);
        C48c c48cA0A = C273418w.A0A(this.A0C);
        C28051Cd c28051Cd = ((C34003Fzq) C273418w.A0D(this.A0A)).A01;
        C24750yX.A0B(c28051Cd);
        c48cA0A.CkB(c28051Cd, C273418w.A00(this.A0B));
        c48cA0A.commit();
        this.A04 = getIntent().getStringExtra("report_id");
        this.A05 = getIntent().getStringExtra(AbstractC44809L6o.A00(541));
        this.A01 = getIntent().getStringExtra(AbstractC44809L6o.A00(433));
        this.A02 = getIntent().getStringExtra("image_urls");
        this.A03 = getIntent().getStringExtra("landing_ent_url_id");
        Intent intent = getIntent();
        C38022I4p c38022I4p = (C38022I4p) (intent == null ? null : NQ3.A02(intent.getExtras(), "reporting_prompt"));
        this.A00 = c38022I4p;
        DialogStateData dialogStateData = new DialogStateData(new DialogConfig(this, "MARK_AS_SUSPICIOUS_BUTTON", "in_app_browser", this.A03, strA0c));
        if (c38022I4p == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        dialogStateData.A03(c38022I4p);
        C41670JlT c41670JlT = this.A09;
        if (c41670JlT == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Activity activity = (Activity) AnonymousClass039.A00(this, Activity.class);
        if (activity != null) {
            boolean zA1N = AnonymousClass001.A1N(activity.isDestroyed() ? 1 : 0);
            if (activity.isFinishing() || zA1N) {
                return;
            }
            DialogConfig dialogConfig = dialogStateData.A0I;
            if ((!C18N.A1X(C1CO.A08(), 36326060295478177L) || dialogConfig.A04 == null) && (!C41670JlT.A00(dialogConfig.A03, dialogConfig.A02) || dialogConfig.A04 == null)) {
                c41670JlT.A01.A05(this, fbUserSession, dialogStateData);
            } else {
                AbstractC272018e.A09(c41670JlT.A00, 115286);
                throw AnonymousClass001.A0q("Forget to import FbBloksHostProvider or another implementation of FbBloksHostFactory into your app?");
            }
        }
    }

    @Override // p000X.InterfaceC44460Kx2
    public void CYB(List list) {
        C24750yX.A0G(list, 0);
        C48641NDw c48641NDw = this.A07;
        if (c48641NDw == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = this.A04;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = this.A05;
        String str3 = this.A01;
        String str4 = this.A02;
        if (C18N.A1X(C1CO.A08(), 36314330739777909L)) {
            ((Executor) c48641NDw.A02.get()).execute(new RunnableC50186OFu(fbUserSession, c48641NDw, str, str2, str3, str4, list));
        }
        AnonymousClass001.A09().postDelayed(new RunnableC42905KQj(this), 400L);
    }

    @Override // p000X.InterfaceC44460Kx2
    public void onCancel() {
        AnonymousClass001.A09().postDelayed(new RunnableC42905KQj(this), 400L);
    }
}
