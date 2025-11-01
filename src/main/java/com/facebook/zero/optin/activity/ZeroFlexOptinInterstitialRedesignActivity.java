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
import p000X.AbstractC36438HSt;
import p000X.AbstractC76793hO;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C271818c;
import p000X.C39299Ild;
import p000X.C41681s6;
import p000X.C41712JmH;
import p000X.HQV;
import p000X.IJM;
import p000X.IJN;
import p000X.IU4;
import p000X.IVX;
import p000X.InterfaceC44475KxH;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ZeroFlexOptinInterstitialRedesignActivity extends ZeroOptinInterstitialActivityBase implements InterfaceC44475KxH {
    public static final CallerContext A04 = CallerContext.A0B("ZeroFlexOptinInterstitialRedesignActivity");
    public C0M4 A00;
    public FbUserSession A01;
    public final C0M4 A02 = C271818c.A00(115179);
    public final C0M4 A03 = C271818c.A00(101306);

    public static void A1A(ZeroFlexOptinInterstitialRedesignActivity zeroFlexOptinInterstitialRedesignActivity) {
        ((C41712JmH) zeroFlexOptinInterstitialRedesignActivity.A02.get()).A02("optin_reconsider_initiated");
        Intent intentAu8 = ((HQV) zeroFlexOptinInterstitialRedesignActivity.A03.get()).Au8(zeroFlexOptinInterstitialRedesignActivity, AbstractC76793hO.A00(485));
        if (intentAu8 != null) {
            intentAu8.putExtra("location", zeroFlexOptinInterstitialRedesignActivity.A3H());
            AbstractC10200Or.A09(zeroFlexOptinInterstitialRedesignActivity, intentAu8);
            zeroFlexOptinInterstitialRedesignActivity.finish();
        }
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        this.A00 = AbstractC93744aC.A0F();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        IVX ivx = new IVX();
        IJN ijn = new IJN(ivx, c41681s6A0L, 0, 0);
        ijn.A03 = new String[]{"fbUserSession", "listener", "optinStore"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ijn.A02 = bitSetA1D;
        ijn.A01 = ivx;
        ijn.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ivx.A00 = this.A01;
        bitSetA1D.set(0);
        C39299Ild c39299Ild = (C39299Ild) A3G();
        IVX ivx2 = ijn.A01;
        ivx2.A02 = c39299Ild;
        BitSet bitSet = ijn.A02;
        bitSet.set(2);
        ivx2.A01 = this;
        bitSet.set(1);
        AbstractC88894Cm.A03(bitSet, ijn.A03);
        ijn.A0D();
        C1GB c1gb = ijn.A01;
        if (C18N.A1X(C1CO.A08(), 36310632779744194L)) {
            IU4 iu4 = new IU4();
            IJM ijm = new IJM(iu4, c41681s6A0L, 0, 0);
            ijm.A03 = new String[]{"fbUserSession", "listener", "optinStore"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
            ijm.A02 = bitSetA1D2;
            ijm.A01 = iu4;
            ijm.A00 = c41681s6A0L;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iu4.A00 = this.A01;
            bitSetA1D2.set(0);
            C39299Ild c39299Ild2 = (C39299Ild) A3G();
            IU4 iu42 = ijm.A01;
            iu42.A02 = c39299Ild2;
            BitSet bitSet2 = ijm.A02;
            bitSet2.set(2);
            iu42.A01 = this;
            bitSet2.set(1);
            AbstractC88894Cm.A03(bitSet2, ijm.A03);
            ijm.A0D();
            c1gb = ijm.A01;
        }
        setContentView(LithoView.A03(c1gb, c41681s6A0L));
        ((C41712JmH) this.A02.get()).A02("optin_interstitial_rendered");
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase
    public void A3O(FbUserSession fbUserSession, String str) {
        ((C41712JmH) this.A02.get()).A01("optin_initiated");
        super.A3O(fbUserSession, str);
    }

    @Override // p000X.InterfaceC44475KxH
    public void CMO() {
        FbUserSession fbUserSession = this.A01;
        Preconditions.checkNotNull(fbUserSession);
        A3O(fbUserSession, A3H());
    }

    @Override // p000X.InterfaceC44475KxH
    public void CSV() {
        A1A(this);
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        ((C41712JmH) this.A02.get()).A02("optin_back_pressed");
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        setContentView(LithoView.A03(IVX.A05(c41681s6A0L), c41681s6A0L));
        A1A(this);
    }
}
