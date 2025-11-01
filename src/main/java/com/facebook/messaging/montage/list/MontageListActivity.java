package com.facebook.messaging.montage.list;

import android.R;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C1289265n;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C48192Aj;
import p000X.C5Vq;
import p000X.EWJ;
import p000X.GmW;
import p000X.L77;
import p000X.RunnableC36020HBo;

/* loaded from: classes7.dex */
public final class MontageListActivity extends FbFragmentActivity {
    public C1289265n A00;
    public final C273418w A01 = C273518x.A00(67856);

    public static final void A1A(MontageListActivity montageListActivity) {
        super.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        EWJ ewj;
        super.A31(bundle);
        this.A00 = (C1289265n) C28231Dh.A01(this, 68269);
        if (bundle == null) {
            ewj = new EWJ();
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0O(ewj, R.id.content);
            c0a7A0F.A06();
        } else {
            Fragment fragmentA0X = BH4().A0X(R.id.content);
            if (fragmentA0X == null) {
                throw AnonymousClass001.A0O();
            }
            ewj = (EWJ) fragmentA0X;
        }
        if (!ewj.A06) {
            ewj.A06 = true;
            if (ewj.A00 != null) {
                EWJ.A01(ewj);
            }
        }
        ewj.A04 = new GmW(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        if (getIntent().getBooleanExtra("from_chathead", false)) {
            C48192Aj c48192Aj = (C48192Aj) C273418w.A0D(this.A01);
            FbUserSession fbUserSessionA2g = A2g();
            C0X0 c0x0BH4 = BH4();
            C24750yX.A0G(fbUserSessionA2g, 0);
            if (((L77) C273418w.A0D(c48192Aj.A07)).A0B()) {
                C5Vq c5Vq = (C5Vq) C273418w.A0D(c48192Aj.A05);
                C5Vq.A01(C5Vq.A00(c5Vq, AnonymousClass000.A00(62)), fbUserSessionA2g, c5Vq);
            } else {
                c48192Aj.A00 = new RunnableC36020HBo(fbUserSessionA2g, c48192Aj);
                C48192Aj.A00(c0x0BH4);
            }
        }
        super.finish();
    }
}
