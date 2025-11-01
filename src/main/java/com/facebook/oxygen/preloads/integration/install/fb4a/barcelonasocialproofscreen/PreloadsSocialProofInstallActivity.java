package com.facebook.oxygen.preloads.integration.install.fb4a.barcelonasocialproofscreen;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$drawable.C01892;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.B3a;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C19p;
import p000X.C1CO;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C34415GQg;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.DFH;
import p000X.EnumC41571rt;
import p000X.MZH;

/* loaded from: classes6.dex */
public final class PreloadsSocialProofInstallActivity extends FbFragmentActivity {
    public static final long A01 = System.currentTimeMillis();
    public static final int A02 = View.generateViewId();
    public final C273418w A00 = AbstractC22354AkF.A0C();

    public static final void A1A(PreloadsSocialProofInstallActivity preloadsSocialProofInstallActivity, C34415GQg c34415GQg) {
        double dCurrentTimeMillis = System.currentTimeMillis() - A01;
        MZH mzh = (MZH) C28231Dh.A01(preloadsSocialProofInstallActivity, 132487);
        preloadsSocialProofInstallActivity.A2g();
        String strA0Z = AbstractC10760Rg.A0Z(c34415GQg.A03, "_dismiss");
        if (dCurrentTimeMillis < 0.0d) {
            dCurrentTimeMillis = 0.0d;
        }
        mzh.A00(Double.valueOf(dCurrentTimeMillis), strA0Z, -1L);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2p() {
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        A1A(this, C34415GQg.A00(bundleA0B != null ? bundleA0B.getBundle("utm") : null));
        super.A2p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            C34415GQg c34415GQgA00 = C34415GQg.A00(bundleA0B.getBundle("utm"));
            B3a b3a = new B3a();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBundle("utm", c34415GQgA00.A02());
            b3a.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(b3a, A02);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(1658608761);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(this);
        frameLayoutA08.setId(A02);
        C41611rx c41611rx = C41601rw.A02;
        AbstractC165617oR.A11(frameLayoutA08, c41611rx.A00(this));
        ((C19p) C273418w.A0D(this.A00)).A03(this);
        if (C18N.A1X(C1CO.A03(), 2378182932928663139L)) {
            Toolbar toolbar = new Toolbar(this);
            Context context = toolbar.getContext();
            Drawable drawable = context.getDrawable(C01892.fb_ic_arrow_left_filled_24);
            if (drawable != null) {
                drawable.setTint(c41611rx.A03(context, EnumC41571rt.A1U));
            }
            toolbar.setLayoutParams(new Toolbar.LayoutParams(-1, -2));
            AbstractC165617oR.A11(toolbar, c41611rx.A00(context));
            toolbar.setNavigationIcon(drawable);
            toolbar.setTranslationZ(1.0f);
            toolbar.setNavigationOnClickListener(DFH.A01(this, 162));
            frameLayoutA08.addView(toolbar);
        }
        setContentView(frameLayoutA08);
        super.onCreate(bundle);
        C0DX.A07(-1504088149, iA00);
    }
}
