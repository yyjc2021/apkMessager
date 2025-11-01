package com.facebook.messaging.business.common.activity;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36438HSt;
import p000X.AbstractC37746Hwm;
import p000X.AbstractC41091Jc0;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass448;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C272118f;
import p000X.C35301fk;
import p000X.C37810Hxs;
import p000X.C40191pC;
import p000X.C40261pM;
import p000X.C4KZ;
import p000X.C93774aF;
import p000X.ECG;
import p000X.ECH;
import p000X.GwQ;
import p000X.IY6;
import p000X.IY7;
import p000X.IY8;
import p000X.IY9;
import p000X.InterfaceC44435Kwd;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC872444a;
import p000X.InterfaceC876245z;
import p000X.JVB;
import p000X.K09;

/* loaded from: classes8.dex */
public final class BusinessActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public Toolbar A00;
    public C40191pC A01;
    public C37810Hxs A02;
    public Set A03;
    public AnonymousClass448 A04;
    public C0M4 A05;
    public AbstractC37746Hwm A06;
    public C40261pM A07;
    public final C4KZ A08 = new GwQ(this, 2);

    public static void A1A(Toolbar toolbar, BusinessActivity businessActivity, MigColorScheme migColorScheme) {
        if (AbstractC29281Ij.A0A(businessActivity.A06.A1X(businessActivity))) {
            toolbar.setVisibility(8);
            return;
        }
        toolbar.setVisibility(0);
        toolbar.A0S(businessActivity.A06.A1X(businessActivity));
        toolbar.setBackgroundColor(migColorScheme.BHB());
        toolbar.A0M(migColorScheme.B7S());
        Drawable drawableA0E = toolbar.A0E();
        if (drawableA0E != null) {
            drawableA0E.setColorFilter(migColorScheme.B7P(), PorterDuff.Mode.SRC_ATOP);
            toolbar.A0O(drawableA0E);
        }
        toolbar.A0P(K09.A00(businessActivity, 37));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ((C35301fk) ECG.A0t(this.A05)).A01(this.A08);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        String string = bundleA0B.getString("fragment_name");
        Object parcelable = bundleA0B.getParcelable("fragment_params");
        Preconditions.checkNotNull(string);
        C0X0 c0x0BH4 = BH4();
        AbstractC37746Hwm abstractC37746HwmAKO = (AbstractC37746Hwm) c0x0BH4.A0a(string);
        this.A06 = abstractC37746HwmAKO;
        boolean z = true;
        if (abstractC37746HwmAKO == null) {
            z = false;
            Iterator it = this.A03.iterator();
            while (true) {
                if (!it.hasNext()) {
                    abstractC37746HwmAKO = null;
                    break;
                }
                InterfaceC44435Kwd interfaceC44435Kwd = (InterfaceC44435Kwd) it.next();
                if (interfaceC44435Kwd.Apo().equals(string)) {
                    abstractC37746HwmAKO = interfaceC44435Kwd.AKO();
                    break;
                }
            }
            this.A06 = abstractC37746HwmAKO;
        }
        Preconditions.checkNotNull(abstractC37746HwmAKO);
        if (this.A06 instanceof IY7) {
            setTheme(C01942._name_removed__res_0x7f1f04e3);
        }
        setContentView(C01932._name_removed__res_0x7f1e00e2);
        if (!z) {
            C0A7 c0a7 = new C0A7(c0x0BH4);
            c0a7.A0T(this.A06, string, R.id._name_removed__res_0x7f0b033a);
            c0a7.A06();
        }
        AbstractC37746Hwm abstractC37746Hwm = this.A06;
        JVB jvb = new JVB(this);
        boolean z2 = abstractC37746Hwm instanceof IY8;
        if (z2) {
            ((IY8) abstractC37746Hwm).A0J = jvb;
        } else if (abstractC37746Hwm instanceof IY9) {
            ((IY9) abstractC37746Hwm).A0C = jvb;
        } else if (abstractC37746Hwm instanceof IY6) {
            ((IY6) abstractC37746Hwm).A04 = jvb;
        }
        if (parcelable != null) {
            if (z2) {
                Preconditions.checkState(parcelable instanceof CommerceData);
                CommerceBubbleModel commerceBubbleModel = ((CommerceData) parcelable).A00;
                Preconditions.checkNotNull(commerceBubbleModel);
                Preconditions.checkState(AbstractC41091Jc0.A01(commerceBubbleModel.BLW()));
                ((IY8) abstractC37746Hwm).A0D = commerceBubbleModel;
            } else if (abstractC37746Hwm instanceof IY9) {
                ((IY9) abstractC37746Hwm).A0R = ((BaseBundle) parcelable).getString("receipt_id");
                Preconditions.checkArgument(!TextUtils.isEmpty(r0));
            } else if (abstractC37746Hwm instanceof IY6) {
                ((IY6) abstractC37746Hwm).A06 = ((BaseBundle) parcelable).getString("commerce_id");
            } else {
                IY7 iy7 = (IY7) abstractC37746Hwm;
                Bundle bundle2 = (Bundle) parcelable;
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("bank_list");
                iy7.A04 = parcelableArrayList;
                iy7.A05 = parcelableArrayList;
                iy7.A02 = (PaymentsLoggingSessionData) bundle2.getParcelable(AbstractC44809L6o.A00(516));
                iy7.A03 = (PaymentItemType) bundle2.getSerializable("payments_item_type");
            }
        }
        MigColorScheme migColorSchemeA0V = ECH.A0V(this);
        this.A00 = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        ((C93774aF) AbstractC272018e.A05(49152)).A02(getWindow(), migColorSchemeA0V);
        A1A(this.A00, this, migColorSchemeA0V);
        this.A01.A01 = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b058b);
        overridePendingTransition(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f010070);
        ((C35301fk) ECG.A0t(this.A05)).A00(this.A08);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A01 = (C40191pC) AbstractC272018e.A07(this, 16686);
        this.A07 = (C40261pM) AbstractC272018e.A07(this, 69327);
        this.A02 = (C37810Hxs) AbstractC272018e.A07(this, 115077);
        this.A04 = (AnonymousClass448) C272118f.A01(115084);
        this.A03 = AbstractC272018e.A0A(368);
        this.A05 = AbstractC93734aB.A0L(AbstractC36438HSt.A0Z(this), 68397);
        this.A01.A06(this.A04, ImmutableSet.A03(this.A07, this.A02));
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "BusinessActivity";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        if (this.A06 != null) {
            overridePendingTransition(R.anim._name_removed__res_0x7f010007, R.anim._name_removed__res_0x7f010070);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        InterfaceC872444a interfaceC872444a = this.A06;
        if (interfaceC872444a instanceof InterfaceC876245z) {
            ((InterfaceC876245z) interfaceC872444a).Bqr();
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-2107983825);
        super.onPause();
        C40191pC c40191pC = this.A01;
        A2g();
        c40191pC.A03();
        C0DX.A07(-1537780177, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1028597922);
        super.onResume();
        this.A01.A04();
        C0DX.A07(-1675721625, iA00);
    }
}
