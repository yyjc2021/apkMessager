package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;

/* renamed from: X.HxP */
/* loaded from: classes8.dex */
public final class C37783HxP extends C62082rd implements CallerContextable {
    public static final C53F A08;
    public LithoView A00;
    public InterfaceC44114KrK A01;
    public PhotoUploadComponent A02;
    public FbRelativeLayout A03;
    public FbRelativeLayout A04;
    public static final String __redex_internal_original_name = "AttachReceiptUploadPhotoFragment";
    public static final CallerContext A07 = CallerContext.A0B(__redex_internal_original_name);
    public final C273418w A06 = C273518x.A00(115091);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0O = true;
        AbstractC165607oQ.A1J(c53gA0E, 8.0f);
        A08 = HTG.A01(InterfaceC84623wX.A05, c53gA0E);
    }

    public static final void A01(C37783HxP c37783HxP, boolean z) {
        FbRelativeLayout fbRelativeLayout = c37783HxP.A04;
        if (fbRelativeLayout != null) {
            fbRelativeLayout.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        }
        FbRelativeLayout fbRelativeLayout2 = c37783HxP.A03;
        if (fbRelativeLayout2 != null) {
            fbRelativeLayout2.setVisibility(z ? 8 : 0);
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            View viewA0M = AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b1132);
            this.A04 = (FbRelativeLayout) view.requireViewById(R.id._name_removed__res_0x7f0b1135);
            this.A00 = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b0a37);
            this.A03 = (FbRelativeLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0a38);
            if (this.A02 != null) {
                TextView textViewA0C = ECI.A0C(view, R.id._name_removed__res_0x7f0b17dd);
                AbstractC22355AkG.A16(textViewA0C, AbstractC165627oS.A0o(this.A05));
                PhotoUploadComponent photoUploadComponent = this.A02;
                C24750yX.A0F(photoUploadComponent);
                textViewA0C.setText(photoUploadComponent.A01);
            }
            if (this.A02 != null) {
                TextView textViewA0C2 = ECI.A0C(view, R.id._name_removed__res_0x7f0b17dc);
                AbstractC36439HSu.A1F(textViewA0C2, this.A05.A00);
                PhotoUploadComponent photoUploadComponent2 = this.A02;
                C24750yX.A0F(photoUploadComponent2);
                textViewA0C2.setText(photoUploadComponent2.A00);
            }
            if (getContext() != null) {
                View viewA0B = AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0686);
                LithoView lithoView = (LithoView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0688);
                K4Z k4zA0b = AbstractC36438HSt.A0b();
                Context context = getContext();
                C24750yX.A0F(context);
                Drawable drawableA03 = k4zA0b.A03(context, SY2.AKU);
                C2GG c2ggA05 = C2GF.A05(lithoView.A0A);
                c2ggA05.A2T(drawableA03);
                c2ggA05.A2R(EnumC41571rt.A1W.lightModeFallBackColorRes);
                lithoView.A10(AbstractC22352AkD.A0E(c2ggA05));
                K07.A01(viewA0B, this, 23);
            }
            FbRelativeLayout fbRelativeLayout = this.A04;
            if (fbRelativeLayout != null) {
                C0M4 c0m4 = this.A05.A00;
                AbstractC165617oR.A11(fbRelativeLayout, AbstractC22354AkF.A0i(c0m4).Ak6());
                Drawable drawableA032 = ((K4Z) C273418w.A0D(this.A06)).A03(AbstractC93734aB.A0B(view), SY2.AFF);
                LithoView lithoViewA0R = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0a33);
                if (lithoViewA0R != null) {
                    C41681s6 c41681s6 = lithoViewA0R.A0A;
                    C26u c26uA00 = C26D.A00(c41681s6);
                    C2GG c2ggA052 = C2GF.A05(c41681s6);
                    c2ggA052.A2T(drawableA032);
                    c2ggA052.A2R(EnumC41571rt.A1A.lightModeFallBackColorRes);
                    c2ggA052.A0x(5.0f);
                    c26uA00.A2P(AbstractC22352AkD.A0E(c2ggA052));
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    c2heA05.A2p(AbstractC22354AkF.A0i(c0m4));
                    c2heA05.A2h(2132018001);
                    c2heA05.A2Z();
                    c2heA05.A2n(C29V.A08);
                    AbstractC165607oQ.A1L(c26uA00, c2heA05);
                    lithoViewA0R.A11(c26uA00.A00);
                }
            }
            K07.A01(viewA0M, this, 24);
            A01(this, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = (InterfaceC44114KrK) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2056302908);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A02 = (PhotoUploadComponent) bundle2.getParcelable("photo_upload_photo_fragment");
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e007f, viewGroup, false);
        C0DX.A08(-1396846884, iA02);
        return viewInflate;
    }
}
