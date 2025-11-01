package com.facebook.zero.zerobalance.p122ui;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.BitSet;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36438HSt;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C38695IVk;
import p000X.C39300Ile;
import p000X.C40943JYy;
import p000X.C41681s6;
import p000X.C41704Jm7;
import p000X.C48c;
import p000X.ECH;
import p000X.IJR;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC44361KvP;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AutoflexOptinInterstitial extends FbFragmentActivity implements InterfaceC44361KvP {
    public final C0M4 A01 = C271818c.A00(115178);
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
        C39300Ile c39300IleA00 = C39300Ile.A00(this, ECH.A0W());
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this);
        C38695IVk c38695IVk = new C38695IVk();
        IJR ijr = new IJR(c38695IVk, c41681s6A0L, 0, 0);
        ijr.A03 = new String[]{"dismissListener", "fbUserSession", "optinQplInstanceKey", "optinStore", "orientation"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        ijr.A02 = bitSetA1D;
        ijr.A01 = c38695IVk;
        ijr.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38695IVk.A02 = fbUserSessionA0N;
        bitSetA1D.set(1);
        c38695IVk.A04 = this;
        bitSetA1D.set(0);
        c38695IVk.A03 = c39300IleA00;
        bitSetA1D.set(3);
        ijr.A01.A01 = AbstractC22358AkJ.A04(this);
        ijr.A02.set(4);
        ijr.A01.A00 = getIntent().getIntExtra("optin_qpl_instance_key", 0);
        BitSet bitSet = ijr.A02;
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, ijr.A03, 5);
        ijr.A0D();
        setContentView(AbstractC36438HSt.A0h(ijr.A01, c41681s6A0L));
        C40943JYy c40943JYy = (C40943JYy) this.A01.get();
        A2g();
        c40943JYy.A02("optin_dialog_rendered");
        ((C41704Jm7) this.A00.get()).A0C.set(true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }

    @Override // p000X.InterfaceC44361KvP
    public void onDismiss() {
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkB(C18N.A0T(C18O.A0N().A04), interfaceC17960lNA09.now());
        c48cEdit.commit();
        C40943JYy c40943JYy = (C40943JYy) this.A01.get();
        A2g();
        c40943JYy.A02("optin_dialog_dismissed");
        C41704Jm7.A00(this.A00);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1041553479);
        super.onResume();
        ((QuickPerformanceLogger) C272118f.A01(16494)).markerPoint(238954909, getIntent().getIntExtra("optin_qpl_instance_key", 0), "optin_screen_is_interactable");
        C0DX.A07(1634414095, iA00);
    }
}
