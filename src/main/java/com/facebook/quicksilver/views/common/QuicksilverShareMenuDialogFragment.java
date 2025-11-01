package com.facebook.quicksilver.views.common;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.QuicksilverActivity;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AbstractC40275J7u;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C34190GBr;
import p000X.C38984Idi;
import p000X.C47838Mp9;
import p000X.C48215Mw4;
import p000X.EnumC46668MKu;
import p000X.InterfaceC44126KrW;
import p000X.JOQ;
import p000X.K07;
import p000X.K0Y;
import p000X.LT8;
import p000X.MI0;
import p000X.NH0;
import p000X.NP2;
import p000X.ViewOnClickListenerC42238Jzv;

/* loaded from: classes8.dex */
public final class QuicksilverShareMenuDialogFragment extends SlidingSheetDialogFragment implements CallerContextable {
    public JOQ A00;
    public NH0 A01;
    public static final CallerContext A07 = CallerContext.A06(QuicksilverShareMenuDialogFragment.class);
    public static final View.OnTouchListener A06 = new K0Y(1);
    public final C273418w A03 = C27791Ba.A01(this, 132801);
    public final C273418w A02 = C27791Ba.A01(this, 115100);
    public final C273418w A05 = C27791Ba.A01(this, 132782);
    public final C273418w A04 = AbstractC93734aB.A0c();

    private final void A06() {
        JOQ joq = this.A00;
        if (joq != null) {
            QuicksilverActivity quicksilverActivity = joq.A00;
            LT8 lt8 = quicksilverActivity.A0C;
            if (lt8 != null) {
                lt8.A1a(MI0.A04);
            }
            ((NP2) quicksilverActivity.A07.get()).A0A(EnumC46668MKu.A0t);
        }
    }

    @Override // p000X.C09Z
    public void A0z() {
        super.A0z();
        A06();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        Activity activityA1J = A1J();
        if (activityA1J instanceof InterfaceC44126KrW) {
            this.A01 = ((C47838Mp9) C273418w.A0D(this.A03)).A00;
            super.onAttach(context);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(activityA1J);
            throw new ClassCastException(AnonymousClass001.A0e(" must implement ShareMenuHostingActivity", sbA0k));
        }
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        A06();
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2113996113);
        super.onCreate(bundle);
        C0DX.A08(829763695, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-789265123);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06a7, viewGroup, false);
        C0DX.A08(-1255737498, iA02);
        return viewInflate;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C48215Mw4 c48215Mw4;
        View viewA02;
        String str;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            A0z();
            return;
        }
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        }
        TextView textViewA0l = AbstractC36435HSq.A0l(view, R.id._name_removed__res_0x7f0b1468);
        FbDraweeView fbDraweeView = (FbDraweeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1464);
        TextView textViewA0l2 = AbstractC36435HSq.A0l(view, R.id._name_removed__res_0x7f0b1465);
        View viewA022 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1466);
        K07.A01(AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0927), this, 41);
        NH0 nh0 = this.A01;
        if (nh0 != null && (c48215Mw4 = nh0.A09) != null) {
            int i = 0;
            textViewA0l.setText(AbstractC22356AkH.A0q(this, c48215Mw4.A0g, 2132031335));
            String str2 = c48215Mw4.A0i;
            if (str2 != null) {
                fbDraweeView.A08(C0C4.A04(str2), A07);
            }
            NH0 nh02 = this.A01;
            if (nh02 == null || (((str = nh02.A0F) == null && (str = nh02.A0N) == null) || str.length() == 0)) {
                viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1467);
                i = 8;
            } else {
                textViewA0l2.setText(str);
                textViewA0l2.setOnClickListener(new ViewOnClickListenerC42238Jzv(this, viewA022, str, 3));
                viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1467);
            }
            viewA02.setVisibility(i);
            textViewA0l2.setVisibility(i);
            viewA022.setVisibility(i);
        }
        View viewA023 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1280);
        NH0 nh03 = this.A01;
        if (nh03 == null || nh03.A09 == null || !(((C34190GBr) C273418w.A0D(((C38984Idi) ((AbstractC40275J7u) C273418w.A0D(this.A02))).A03)).A01() || C273418w.A0D(this.A04) == C02P.A0H)) {
            viewA023.setVisibility(8);
        } else {
            K07.A01(viewA023, this, 40);
            viewA023.setOnTouchListener(A06);
        }
        View viewA024 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1281);
        NH0 nh04 = this.A01;
        if (nh04 == null || nh04.A09 == null) {
            viewA024.setVisibility(8);
            return;
        }
        C273418w.A0G(this.A02);
        K07.A01(viewA024, this, 42);
        viewA024.setOnTouchListener(A06);
    }
}
