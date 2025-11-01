package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;
import com.facebook.messaging.montage.composer.cameracore.view.CameraPreviewFlashView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.IiO */
/* loaded from: classes8.dex */
public final class C39193IiO extends CustomFrameLayout {
    public int A00;
    public View A01;
    public JVZ A02;
    public boolean A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final CameraPreviewFlashView A07;
    public final C40282J8c A08;
    public final FbTextView A09;
    public final C43961wV A0A;
    public final C43961wV A0B;
    public final C43961wV A0C;
    public final C43961wV A0D;
    public final C43961wV A0E;
    public final C43961wV A0F;
    public final C43961wV A0G;
    public final ImmutableMap A0H;
    public final String A0I;
    public final String A0J;
    public final boolean A0K;

    public C39193IiO(Context context, ImmutableMap immutableMap, String str, boolean z) {
        C43961wV c43961wV;
        InterfaceC76003eL khw;
        super(context, null, 0);
        this.A0K = z;
        this.A0H = immutableMap;
        this.A0I = str;
        this.A05 = C273518x.A00(68226);
        this.A06 = AbstractC93734aB.A0c();
        this.A04 = C273518x.A00(16709);
        A0T(C01932._name_removed__res_0x7f1e0475);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b03db);
        C40282J8c c40282J8c = new C40282J8c();
        c40282J8c.A01 = viewA02;
        c40282J8c.A04 = C29674DwT.A00(C0RG.A0C, c40282J8c, 7);
        c40282J8c.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c40282J8c;
        this.A07 = (CameraPreviewFlashView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b03ce);
        View viewA022 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b123b);
        C24750yX.A0K(viewA022, "null cannot be cast to non-null type android.view.ViewStub");
        this.A0A = C43961wV.A00((ViewStub) viewA022);
        this.A09 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b07d3);
        this.A0C = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b0bcf);
        this.A0D = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b128e);
        this.A0F = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b12f5);
        this.A0E = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b12f4);
        this.A0B = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b054c);
        this.A0G = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b0efb);
        this.A0J = AbstractC93744aC.A0l(getResources(), AbstractC65092x8.A00(context, (C02P) C273418w.A0D(this.A06), (C45661za) C273418w.A0D(this.A04)), 2132027158);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (this.A0K) {
            c43961wV = this.A0E;
            khw = new KHX(fbUserSessionA08, this, 2);
        } else {
            c43961wV = this.A0F;
            khw = new KHW(this, 7);
        }
        c43961wV.A02 = khw;
    }

    private final void A00() {
        C40282J8c c40282J8c = this.A08;
        c40282J8c.A00 = 1.0f;
        View view = c40282J8c.A01;
        if (view.getClipToOutline()) {
            view.setClipToOutline(false);
        }
        this.A0B.A03();
    }

    private final void A01() {
        (this.A0K ? this.A0E : this.A0F).A03();
    }

    public final void A0U() {
        C43961wV c43961wV = this.A0D;
        if (c43961wV.A05()) {
            ((RawTextInputView) c43961wV.A01()).A07();
        }
    }

    public final void A0V(int i) {
        View view;
        C43961wV c43961wV;
        if (this.A00 != i) {
            this.A00 = i;
            AbstractC36439HSu.A19(this);
            if (i != 0) {
                if (i == 1) {
                    this.A09.setVisibility(8);
                    this.A0C.A03();
                    A0U();
                    A01();
                    this.A0A.A03();
                    C40282J8c c40282J8c = this.A08;
                    c40282J8c.A00 = 0.3f;
                    View view2 = c40282J8c.A01;
                    view2.setOutlineProvider(new C37258Hlz(c40282J8c, 1));
                    view2.setClipToOutline(true);
                    c43961wV = this.A0B;
                } else if (i == 2) {
                    this.A0C.A03();
                    A0U();
                    A01();
                    AbstractC93754aD.A17(this.A01);
                    this.A0A.A03();
                    A00();
                    view = this.A09;
                } else {
                    if (i != 3) {
                        this.A09.setVisibility(8);
                        this.A0C.A03();
                        A0U();
                        A01();
                        View view3 = this.A01;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        this.A0A.A03();
                        A00();
                        return;
                    }
                    this.A0C.A03();
                    A0U();
                    this.A09.setVisibility(8);
                    View view4 = this.A01;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    this.A0A.A03();
                    A00();
                    c43961wV = this.A0K ? this.A0E : this.A0F;
                }
                c43961wV.A04();
                return;
            }
            this.A09.setVisibility(8);
            this.A0C.A03();
            A0U();
            A01();
            this.A0A.A03();
            A00();
            View view5 = this.A01;
            if (view5 == null || view5.getVisibility() == 0) {
                return;
            }
            view = this.A01;
            if (view == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            view.setVisibility(0);
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A08.A01(i, i2, i3, i4);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.A08.A00(i, i2);
    }
}
