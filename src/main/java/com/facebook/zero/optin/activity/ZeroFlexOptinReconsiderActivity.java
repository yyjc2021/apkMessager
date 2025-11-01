package com.facebook.zero.optin.activity;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18M;
import p000X.C271818c;
import p000X.C36881iW;
import p000X.C41681s6;
import p000X.C41712JmH;
import p000X.ECG;
import p000X.HQV;
import p000X.IJO;
import p000X.IVT;
import p000X.InterfaceC44475KxH;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ZeroFlexOptinReconsiderActivity extends ZeroOptinInterstitialActivityBase implements InterfaceC44475KxH {
    public static final CallerContext A05 = CallerContext.A0B("ZeroFlexOptinReconsiderActivity");
    public C0M4 A00;
    public FbUserSession A01;
    public C0M4 A02;
    public final C0M4 A04 = C271818c.A00(101306);
    public final C0M4 A03 = C271818c.A00(115179);

    public static void A1A(ZeroFlexOptinReconsiderActivity zeroFlexOptinReconsiderActivity) {
        ((C41712JmH) zeroFlexOptinReconsiderActivity.A03.get()).A02("optin_interstitial_initiated");
        Intent intentAu8 = ((HQV) zeroFlexOptinReconsiderActivity.A04.get()).Au8(zeroFlexOptinReconsiderActivity, "fbinternal://zero_flex_optin_interstitial_redesign");
        if (intentAu8 != null) {
            intentAu8.putExtra("location", zeroFlexOptinReconsiderActivity.A3H());
            AbstractC10200Or.A09(zeroFlexOptinReconsiderActivity, intentAu8);
            zeroFlexOptinReconsiderActivity.finish();
        }
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        this.A00 = AbstractC93744aC.A0F();
        this.A02 = AbstractC36437HSs.A0g();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        IVT ivt = new IVT();
        IJO ijo = new IJO(ivt, c41681s6A0L, 0, 0);
        ijo.A03 = new String[]{"carrierName", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ijo.A02 = bitSetA1D;
        ijo.A01 = ivt;
        ijo.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ivt.A00 = this.A01;
        bitSetA1D.set(1);
        String strA0G = ((C36881iW) ECG.A0t(this.A02)).A0G(C36881iW.A02(), "");
        IVT ivt2 = ijo.A01;
        ivt2.A02 = strA0G;
        BitSet bitSet = ijo.A02;
        bitSet.set(0);
        ivt2.A01 = this;
        bitSet.set(2);
        AbstractC88894Cm.A03(bitSet, ijo.A03);
        ijo.A0D();
        setContentView(LithoView.A03(ijo.A01, c41681s6A0L));
        ((C41712JmH) this.A03.get()).A02("optin_reconsider_rendered");
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase
    public void A3N(FbUserSession fbUserSession) {
        ((C41712JmH) this.A03.get()).A01("optout_initiated");
        super.A3P(fbUserSession, C18M.A00(86), A3H());
    }

    @Override // p000X.InterfaceC44475KxH
    public void CMO() {
        FbUserSession fbUserSession = this.A01;
        Preconditions.checkNotNull(fbUserSession);
        A3N(fbUserSession);
    }

    @Override // p000X.InterfaceC44475KxH
    public void CSV() {
        A1A(this);
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        ((C41712JmH) this.A03.get()).A02("optin_reconsider_back_pressed");
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        setContentView(LithoView.A03(IVT.A05(c41681s6A0L), c41681s6A0L));
        A1A(this);
    }
}
