package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.base.Preconditions;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LWD extends AbstractC56630SMn {
    public C07S A00;
    public Parcelable A01;
    public C1A9 A02;
    public C0M4 A03;
    public boolean A04;
    public final AbstractC12040Wu A05;
    public final C0M4 A06;

    public LWD(Context context) {
        super(context);
        ((AbstractC56630SMn) this).A00 = (C80963pR) C272118f.A01(114688);
        setCornerRadius(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
        Paint paint = ((RoundedCornersFrameLayout) this).A01;
        if (paint != null) {
            paint.setColor(-1442840576);
        }
        this.A06 = C271818c.A00(131189);
        this.A05 = new C23073Awe(this, 2);
        this.A02 = (C1A9) C272118f.A01(66220);
        this.A03 = AbstractC22352AkD.A0J(context, 65765);
        hashCode();
        A0T(C01932._name_removed__res_0x7f1e0581);
    }

    private void A07() throws IOException {
        if (this.A00 == null) {
            C44886LAe c44886LAe = new C44886LAe(getContext());
            c44886LAe.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C07S c07s = new C07S(c44886LAe);
            this.A00 = c07s;
            C0X0 c0x0 = c07s.A00.A03;
            c0x0.A04 = (AbstractC11970Wn) this.A03.get();
            c0x0.A1I(this.A05, false);
            this.A00.A01();
            C07S c07s2 = this.A00;
            Parcelable parcelable = this.A01;
            C0X0 c0x02 = c07s2.A00.A03;
            if (c0x02.A05 instanceof ViewModelStoreOwner) {
                C0X0.A0J(c0x02, AnonymousClass001.A0P("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
                throw C0RU.createAndThrow();
            }
            C08M c08m = c0x02.A06;
            c08m.A03.clear();
            c08m.A02.clear();
            c08m.A04.clear();
            c0x02.A10(parcelable);
            A0X();
            this.A00.A00.A03.A0j();
        }
    }

    public static void A08(LWD lwd) {
        Preconditions.checkNotNull(lwd.A00, "Caller of this method should ensure that mFragments is not null.");
        lwd.A00.A00.A03.A0m();
        lwd.A00.A00.A03.A1H(lwd.A05);
        lwd.A0W();
        lwd.A00 = null;
    }

    public C0X0 A0V() throws IOException {
        if (this.A00 == null) {
            AbstractC93744aC.A17(getContext());
            A07();
        }
        Preconditions.checkNotNull(this.A00, "mFragments is not null after ensureFragmentHost");
        return this.A00.A00.A03;
    }

    public void A0W() {
    }

    public abstract void A0X();

    public abstract void A0Y(Fragment fragment);

    public String AYy() {
        return XplatRemoteAsset.UNKNOWN;
    }

    public boolean Bqr() {
        return !A0V().A1S() && A0V().A1T();
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void BrQ() throws IOException {
        super.BrQ();
        Context context = getContext();
        AbstractC93744aC.A17(context);
        if (this.A00 == null) {
            A07();
        }
        Preconditions.checkNotNull(this.A00, "mFragments is null in onBeforeContentShown.  Ensure FragmentBubbleContentView is attached to window.");
        this.A00.A00.A03.A0p();
        if (this.A02.A06(9, false)) {
            C466523m c466523m = (C466523m) this.A06.get();
            C0X0 c0x0A0V = A0V();
            C18960nH.A0O("RageShakeDetector", "setCustomContext, %s", context);
            ECH.A1I(c466523m.A05);
            c466523m.A02 = AbstractC93734aB.A1C(context);
            c466523m.A00 = c0x0A0V;
            C466523m.A01(AbstractC44810L6p.A0A(AbstractC272018e.A07(context, 65552)), c466523m);
            this.A04 = true;
        }
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void Bxw() {
        super.Bxw();
        C07S c07s = this.A00;
        if (c07s != null) {
            c07s.A00.A03.A0r();
        }
        if (this.A04) {
            C466523m c466523m = (C466523m) this.A06.get();
            C18960nH.A0F("RageShakeDetector", "clearCustomContext");
            ECH.A1I(c466523m.A05);
            c466523m.A02 = null;
            c466523m.A00 = null;
            C466523m.A02(c466523m);
            this.A04 = false;
        }
    }

    @Override // p000X.AbstractC56630SMn, com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IOException {
        int iA06 = C0DX.A06(969324799);
        super.onAttachedToWindow();
        AbstractC93744aC.A17(getContext());
        A07();
        C0DX.A0C(1644161045, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2051438657);
        C07S c07s = this.A00;
        if (c07s != null) {
            this.A01 = c07s.A00();
            A08(this);
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-1765059426, iA06);
    }
}
