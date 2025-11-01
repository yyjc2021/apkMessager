package com.facebook.zero.zerobalance.p122ui;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.BitSet;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C41681s6;
import p000X.C41704Jm7;
import p000X.IJQ;
import p000X.IU2;
import p000X.InterfaceC44145Krp;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AutoflexDataAvailableScreen extends FbFragmentActivity implements InterfaceC44145Krp {
    public final C0M4 A00 = C271818c.A00(115158);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41704Jm7.A00(this.A00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this);
        IU2 iu2 = new IU2();
        IJQ ijq = new IJQ(iu2, c41681s6A0L, 0, 0);
        String[] strArr = {"fbUserSession", "listener"};
        ijq.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ijq.A02 = bitSetA1D;
        ijq.A01 = iu2;
        ijq.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iu2.A00 = fbUserSessionA0N;
        bitSetA1D.set(0);
        iu2.A01 = this;
        AbstractC93744aC.A1G(ijq, bitSetA1D, strArr, 1, 2);
        setContentView(AbstractC36438HSt.A0h(ijq.A01, c41681s6A0L));
        ((C41704Jm7) this.A00.get()).A0C.set(true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
