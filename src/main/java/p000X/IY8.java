package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IY8 extends AbstractC37746Hwm implements CallerContextable {
    public static final CallerContext A0c = CallerContext.A06(IY8.class);
    public static final String __redex_internal_original_name = "ShippingDetailsFragment";
    public View A00;
    public View A01;
    public View A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public LinearLayout A05;
    public LinearLayout A06;
    public ScrollView A07;
    public FbUserSession A08;
    public C0Js A09;
    public FbDraweeView A0A;
    public FbMapViewDelegate A0B;
    public C41174JdO A0C;
    public CommerceBubbleModel A0D;
    public Receipt A0E;
    public Shipment A0F;
    public C40898JXb A0G;
    public C41674JlY A0H;
    public C40890JWt A0I;
    public JVB A0J;
    public C5LB A0K;
    public BetterTextView A0L;
    public BetterTextView A0M;
    public BetterTextView A0N;
    public BetterTextView A0O;
    public BetterTextView A0P;
    public BetterTextView A0Q;
    public BetterTextView A0R;
    public BetterTextView A0S;
    public BetterTextView A0T;
    public BetterTextView A0U;
    public BetterTextView A0V;
    public BetterTextView A0W;
    public BetterTextView A0X;
    public BetterTextView A0Y;
    public ImmutableList A0Z;
    public View A0a;
    public final C0M4 A0b = AbstractC36439HSu.A0Q();

    public static Intent A02(Context context, CommerceData commerceData) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(Boolean.valueOf(AnonymousClass001.A1S(commerceData.A00)));
        Intent intentA0E = C18N.A0E(context, BusinessActivity.class);
        Preconditions.checkNotNull(context);
        intentA0E.putExtra("fragment_name", __redex_internal_original_name);
        intentA0E.putExtra("fragment_params", commerceData);
        return intentA0E;
    }

    public static void A03(IY8 iy8, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        View viewInflate = View.inflate(iy8.getContext(), C01932._name_removed__res_0x7f1e0568, iy8.A06);
        int childCount = iy8.A06.getChildCount();
        ((TextView) iy8.A06.getChildAt(childCount - 2)).setText(str);
        TextView textView = (TextView) iy8.A06.getChildAt(childCount - 1);
        if (TextUtils.isEmpty(str2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str2);
            textView.setVisibility(0);
        }
        int iA0J = AbstractC36435HSq.A0J(AbstractC93744aC.A05(iy8), C01882._name_removed__res_0x7f19001b);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewInflate);
        marginLayoutParamsA0i.setMargins(iA0J, 0, iA0J, 0);
        viewInflate.setLayoutParams(marginLayoutParamsA0i);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A08 = ECJ.A09(this);
        this.A0H = (C41674JlY) AbstractC272018e.A05(115130);
        this.A0K = (C5LB) AbstractC272018e.A05(49277);
        this.A0C = (C41174JdO) AbstractC272018e.A05(115129);
        this.A0G = (C40898JXb) AbstractC272018e.A05(115646);
        this.A09 = (C0Js) C272118f.A01(65750);
        this.A0I = (C40890JWt) AbstractC165617oR.A0l(this, 115521);
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = super.getContext();
        Preconditions.checkNotNull(context);
        return context;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b05cb) {
            return false;
        }
        String str = this.A0X.getText() == null ? new String() : this.A0X.getText().toString();
        ClipboardManager clipboardManager = (ClipboardManager) requireActivity().getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(getContext().getString(2132020294), str));
        }
        C18Q.A0L(getContext(), this.A0X, C01872._name_removed__res_0x7f180225);
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        requireActivity().getMenuInflater().inflate(R.menu._name_removed__res_0x7f0f0007, contextMenu);
        C18Q.A0L(getContext(), this.A0X, C01872._name_removed__res_0x7f1800d4);
        MenuItem menuItemFindItem = contextMenu.findItem(R.id._name_removed__res_0x7f0b05ca);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1096242040);
        if (bundle != null && this.A0D == null) {
            this.A0D = (CommerceBubbleModel) bundle.getParcelable("fragment_state");
        }
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0569);
        C0DX.A08(2089542187, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1820963624);
        C5LB c5lb = this.A0K;
        Preconditions.checkNotNull(c5lb);
        c5lb.A02();
        Preconditions.checkNotNull(this.A0H);
        View view = this.A02;
        FrameLayout frameLayout = this.A03;
        LinearLayout linearLayout = this.A05;
        Preconditions.checkNotNull(view);
        Preconditions.checkNotNull(frameLayout);
        Preconditions.checkNotNull(linearLayout);
        frameLayout.setVisibility(8);
        linearLayout.setVisibility(0);
        view.requestLayout();
        super.onDestroyView();
        C0DX.A08(-478759358, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("fragment_state", this.A0D);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-2073834040);
        super.onStart();
        this.A0B.A03();
        C0DX.A08(1555487613, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(452989251);
        super.onStop();
        InterfaceC55973RtZ interfaceC55973RtZ = this.A0B.A00;
        if (interfaceC55973RtZ != null) {
            interfaceC55973RtZ.onStop();
        }
        C0DX.A08(-2122614851, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Shipment shipment;
        super.onViewCreated(view, bundle);
        Preconditions.checkNotNull(this.A0D);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04f0);
        this.A07 = (ScrollView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b050d);
        FbMapViewDelegate fbMapViewDelegate = (FbMapViewDelegate) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b050b);
        this.A0B = fbMapViewDelegate;
        fbMapViewDelegate.A04(null);
        this.A0a = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b050c);
        this.A03 = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04bd);
        this.A05 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0506);
        this.A0L = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0500);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0501);
        this.A0M = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0502);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0503);
        this.A0Q = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0508);
        this.A0P = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0507);
        this.A0V = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0511);
        this.A0W = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0512);
        this.A0S = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b050e);
        this.A0T = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b050f);
        this.A0U = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0510);
        this.A0O = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0505);
        this.A0R = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b050a);
        this.A04 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0509);
        this.A06 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0515);
        this.A0Y = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0518);
        this.A0X = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b0517);
        this.A0N = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04fe);
        this.A0A = (FbDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04ff);
        K09 k09A00 = K09.A00(this, 36);
        this.A0L.setOnClickListener(k09A00);
        this.A0M.setOnClickListener(k09A00);
        ViewOnTouchListenerC42255K0m.A00(this.A0a, this, 2);
        K0K.A00(view, this, 4);
        this.A0X.setOnCreateContextMenuListener(this);
        CommerceBubbleModel commerceBubbleModel = this.A0D;
        Integer numBLW = commerceBubbleModel.BLW();
        if (numBLW == C0RG.A0N || numBLW == C0RG.A1O) {
            Preconditions.checkState(commerceBubbleModel instanceof Shipment);
            shipment = (Shipment) commerceBubbleModel;
        } else {
            Preconditions.checkState(commerceBubbleModel instanceof ShipmentTrackingEvent);
            shipment = ((ShipmentTrackingEvent) commerceBubbleModel).A02;
            if (shipment == null) {
                return;
            }
        }
        String str = shipment.A0E;
        if (str != null) {
            if (this.A03 != null && this.A05 != null && this.mView != null) {
                Preconditions.checkNotNull(this.A0H);
                View view2 = this.mView;
                FrameLayout frameLayout = this.A03;
                LinearLayout linearLayout = this.A05;
                Preconditions.checkNotNull(view2);
                Preconditions.checkNotNull(frameLayout);
                Preconditions.checkNotNull(linearLayout);
                frameLayout.setVisibility(0);
                linearLayout.setVisibility(8);
                view2.requestLayout();
            }
            C40898JXb c40898JXb = this.A0G;
            Preconditions.checkNotNull(c40898JXb);
            C0Js c0Js = this.A09;
            Preconditions.checkNotNull(c0Js);
            long jNow = c0Js.now();
            C5LB c5lb = this.A0K;
            Preconditions.checkNotNull(c5lb);
            c5lb.A08(new C188778v3(new KJK(1, jNow, c40898JXb, this), 0), EnumC39718Itn.A01, new CallableC43210Kas(str, this, 4));
        }
    }
}
