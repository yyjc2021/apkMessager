package com.facebook.messaging.chatheads.view;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AnonymousClass071;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0NH;
import p000X.C1Dq;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C28301Dr;
import p000X.C28352DVv;
import p000X.C49Y;
import p000X.C4EB;
import p000X.DFY;
import p000X.InterfaceC058803j;
import p000X.TEY;

/* loaded from: classes.dex */
public class ChatHeadForegroundActivity extends Activity implements InterfaceC058803j {
    public View A00;
    public C4EB A01;
    public C49Y A02;
    public final TEY A05 = (TEY) C272118f.A01(131364);
    public final C0NH A03 = (C0NH) C272118f.A01(65727);
    public final AnonymousClass071 A04 = new AnonymousClass071();

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        return this.A04.A00(obj);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        this.A04.A01(obj, obj2);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-1284667164);
        super.onCreate(bundle);
        this.A02 = (C49Y) C28231Dh.A01(this, 65619);
        if (!this.A05.A00()) {
            finish();
            overridePendingTransition(0, 0);
        }
        setContentView(C01932._name_removed__res_0x7f1e04c6);
        View viewFindViewById = findViewById(R.id.content);
        C0CO.A02(viewFindViewById);
        this.A00 = viewFindViewById;
        viewFindViewById.setOnTouchListener(new DFY(this, 2));
        C1Dq c1DqBn0 = this.A02.Bn0();
        c1DqBn0.A05(new C28352DVv(this, 0), "chat_head_collapsed");
        C28301Dr c28301DrA02 = c1DqBn0.A02();
        this.A01 = c28301DrA02;
        c28301DrA02.Cm1();
        C0DX.A07(629625398, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(1956022034);
        super.onDestroy();
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0DX.A07(-701366389, iA00);
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(2122918301);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        C0DX.A07(365275296, iA00);
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
    }
}
