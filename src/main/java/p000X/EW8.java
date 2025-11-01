package p000X;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public abstract class EW8 extends C62082rd implements InterfaceC36391HQq, HQ5, C4Ib {
    public static final String __redex_internal_original_name = "StoryCardPageFragment";
    public long A00;
    public long A01;
    public MontageViewerFragment A02;
    public FhG A03;
    public boolean A04;
    public boolean A05;
    public final Runnable A06 = new HAW(this);

    public static final void A06(EW8 ew8) {
        Handler handlerA1Y;
        if (ew8.getContext() == null || (handlerA1Y = ew8.A1Y()) == null) {
            return;
        }
        handlerA1Y.removeCallbacks(ew8.A06);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        this.A05 = z;
        if (z) {
            AbstractC22359AkK.A1O(this);
            return;
        }
        this.A00 = 0L;
        this.A01 = 0L;
        A06(this);
        MontageProgressIndicatorView montageProgressIndicatorViewA1d = A1d();
        if (montageProgressIndicatorViewA1d != null) {
            montageProgressIndicatorViewA1d.A02();
        }
    }

    public long A1X() {
        return this instanceof F1Z ? 10000L : 6000L;
    }

    public Handler A1Y() {
        if (this instanceof F1Z) {
            return ((F1Z) this).A0A;
        }
        C0M4 c0m4 = ((F1Y) this).A09;
        if (c0m4 == null) {
            return null;
        }
        if (!(c0m4 instanceof InterfaceC76683fm) || ((InterfaceC76683fm) c0m4).isInitialized()) {
            return AbstractC93734aB.A0I(c0m4);
        }
        return null;
    }

    public View A1Z() {
        return this instanceof F1Z ? ((F1Z) this).A00 : ((F1Y) this).A00;
    }

    public InterfaceC17960lN A1a() {
        return this instanceof F1Z ? ((F1Z) this).A0B : (InterfaceC17960lN) ((F1Y) this).A08.get();
    }

    public HXO A1b() {
        return this instanceof F1Z ? ((F1Z) this).A0D : (HXO) ((F1Y) this).A0C.get();
    }

    public MontageViewerControlsContainer A1c() {
        return this instanceof F1Z ? ((F1Z) this).A04 : ((F1Y) this).A05;
    }

    public MontageProgressIndicatorView A1d() {
        return this instanceof F1Z ? ((F1Z) this).A06 : ((F1Y) this).A06;
    }

    public void A1e() {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        this.A00 += A1a().now() - this.A01;
        A06(this);
        MontageProgressIndicatorView montageProgressIndicatorViewA1d = A1d();
        if (montageProgressIndicatorViewA1d != null) {
            montageProgressIndicatorViewA1d.A04();
        }
    }

    public void A1f(long j) {
        if (j >= 0 && this.A04 && this.A05) {
            this.A01 = A1a().now();
            this.A04 = false;
            A06(this);
            MontageProgressIndicatorView montageProgressIndicatorViewA1d = A1d();
            if (montageProgressIndicatorViewA1d != null) {
                montageProgressIndicatorViewA1d.A07(j);
                Handler handlerA1Y = A1Y();
                if (handlerA1Y != null) {
                    handlerA1Y.postDelayed(this.A06, j);
                }
            }
        }
    }

    public void A1g(View view) {
        if (!(this instanceof F1Z)) {
            F1Y f1y = (F1Y) this;
            f1y.A05 = (MontageViewerControlsContainer) AbstractC22352AkD.A07(f1y, R.id._name_removed__res_0x7f0b1866);
            f1y.A06 = (MontageProgressIndicatorView) AbstractC22352AkD.A07(f1y, R.id._name_removed__res_0x7f0b122e);
            f1y.A03 = AbstractC22357AkI.A0J(f1y, R.id._name_removed__res_0x7f0b1867);
            f1y.A00 = AbstractC22352AkD.A07(f1y, R.id._name_removed__res_0x7f0b0480);
            return;
        }
        F1Z f1z = (F1Z) this;
        f1z.A04 = (MontageViewerControlsContainer) AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b0ea7);
        MontageProgressIndicatorView montageProgressIndicatorView = (MontageProgressIndicatorView) AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b05fd);
        f1z.A06 = montageProgressIndicatorView;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.setPosition(0, 1);
        }
        MontageProgressIndicatorView montageProgressIndicatorView2 = f1z.A06;
        if (montageProgressIndicatorView2 != null) {
            montageProgressIndicatorView2.A06(10000L);
        }
        MontageProgressIndicatorView montageProgressIndicatorView3 = f1z.A06;
        if (montageProgressIndicatorView3 != null) {
            montageProgressIndicatorView3.A02();
        }
        f1z.A01 = AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b05f9);
        f1z.A00 = AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b0480);
    }

    public boolean ADi(MotionEvent motionEvent) {
        return true;
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxx(Throwable th) {
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxy() {
    }

    @Override // p000X.InterfaceC36391HQq
    public void By1() {
        FhG fhG;
        if (!this.A05 || (fhG = this.A03) == null) {
            return;
        }
        fhG.A06(this);
    }

    @Override // p000X.InterfaceC36391HQq
    public void By2() {
        FhG fhG = this.A03;
        if (fhG != null) {
            fhG.A02();
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void By3() {
    }

    @Override // p000X.HQ5
    public void Cxe(int i) {
    }

    @Override // p000X.HQ5
    public void Cxf(Drawable drawable) {
    }

    @Override // p000X.HQ5
    public void DIu(float f) {
        MontageProgressIndicatorView montageProgressIndicatorViewA1d = A1d();
        if (montageProgressIndicatorViewA1d != null) {
            montageProgressIndicatorViewA1d.A05(AbstractC066207a.A01(f, 0.0f, 1.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(954618799);
        super.onPause();
        A1e();
        C0DX.A08(765061400, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1958950124);
        super.onResume();
        this.A00 = 0L;
        this.A04 = true;
        if (this.A05) {
            AbstractC22359AkK.A1O(this);
        }
        C0DX.A08(1751363144, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1g(view);
        MontageProgressIndicatorView montageProgressIndicatorViewA1d = A1d();
        if (montageProgressIndicatorViewA1d != null) {
            montageProgressIndicatorViewA1d.setPosition(0, 1);
            montageProgressIndicatorViewA1d.A06(A1X());
            montageProgressIndicatorViewA1d.A02();
        }
        View viewA1Z = A1Z();
        if (viewA1Z != null) {
            ViewOnClickListenerC34510Gai.A01(viewA1Z, this, 95);
        }
        MontageViewerControlsContainer montageViewerControlsContainerA1c = A1c();
        if (montageViewerControlsContainerA1c != null) {
            montageViewerControlsContainerA1c.A00(new C30360EJs(this, 6));
        }
    }
}
