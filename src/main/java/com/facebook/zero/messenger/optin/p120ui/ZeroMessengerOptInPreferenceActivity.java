package com.facebook.zero.messenger.optin.p120ui;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41985JtG;
import p000X.AbstractC43401vU;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28991He;
import p000X.C2O6;
import p000X.C36881iW;
import p000X.C40691qE;
import p000X.C43411vV;
import p000X.ECG;
import p000X.K07;
import p000X.K1O;
import p000X.ViewOnClickListenerC42235Jzs;

/* loaded from: classes8.dex */
public final class ZeroMessengerOptInPreferenceActivity extends MessengerSettingActivity {
    public final C36881iW A07 = (C36881iW) AbstractC272018e.A05(65997);
    public final C273418w A03 = AbstractC22354AkF.A0U(this);
    public final C273418w A01 = C273518x.A00(16691);
    public final C273418w A00 = C18N.A0L();
    public final C273418w A02 = C273518x.A00(32773);
    public final C273418w A05 = C273518x.A00(16758);
    public final C273418w A04 = AbstractC165607oQ.A0L();
    public final AtomicInteger A06 = AbstractC36437HSs.A16();

    private final boolean A1A() {
        C0M4 c0m4 = this.A01.A00;
        return ((C40691qE) c0m4.get()).A06("semi_auto_messenger_setting") || ((C40691qE) c0m4.get()).A06("auto_messenger_setting");
    }

    public static final boolean A1B(ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity) {
        return ((C40691qE) C273418w.A0D(zeroMessengerOptInPreferenceActivity.A01)).A06(C18M.A00(91));
    }

    public static final boolean A1C(ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity) {
        return ((C40691qE) C273418w.A0D(zeroMessengerOptInPreferenceActivity.A01)).A06(C18M.A00(243));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A04);
        int i = this.A06.get();
        C24750yX.A0G(quickPerformanceLoggerA0C, 0);
        quickPerformanceLoggerA0C.markerEnd(238956477, i, (short) 2);
        super.A2n();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030a  */
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String strA14;
        int i;
        Object[] objArr;
        int i2;
        CharSequence text;
        View viewA2e;
        ViewGroup.LayoutParams layoutParams;
        View viewA2e2;
        String strA00;
        int i3;
        View.OnClickListener k07;
        RelativeLayout.LayoutParams layoutParams2;
        int id;
        super.A31(bundle);
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e082b);
        A3F();
        String strA002 = AbstractC41985JtG.A00(this.A07);
        A2e(R.id._name_removed__res_0x7f0b145b).setBackgroundColor(AbstractC165627oS.A0o(this.A03).BHB());
        Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b18d6);
        toolbar.A0S(C18O.A0f(this, strA002, 2132032961));
        toolbar.A0M(AbstractC165627oS.A0o(this.A03).B7S());
        Drawable drawable = getDrawable(R.drawable.arrow_back);
        if (drawable != null) {
            drawable.setTint(AbstractC165627oS.A0o(this.A03).B7S());
        }
        toolbar.A0O(drawable);
        K07.A02(toolbar, this, 74);
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18e7);
        textViewA0m.setText(A1A() ? getString(2132018893) : C18O.A0f(this, strA002, 2132035703));
        AbstractC22355AkG.A16(textViewA0m, AbstractC165627oS.A0o(this.A03));
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18e3);
        ECG.A1B(textViewA0m2, AbstractC165627oS.A0o(this.A03));
        C0M4 c0m4 = this.A01.A00;
        if (((C40691qE) c0m4.get()).A06("auto_messenger_setting")) {
            objArr = new Object[3];
            objArr[0] = C18O.A0f(this, strA002, 2132018890);
            i2 = 2132018891;
        } else if (((C40691qE) c0m4.get()).A06("semi_auto_messenger_setting") && ((C40691qE) c0m4.get()).A06("free_messenger_paid_photo")) {
            objArr = new Object[3];
            objArr[0] = C18O.A0f(this, strA002, 2132018890);
            i2 = 2132032838;
        } else {
            if (!((C40691qE) c0m4.get()).A06("semi_auto_messenger_setting")) {
                if (A1B(this)) {
                    i = 2132035692;
                } else {
                    if (!A1C(this)) {
                        strA14 = "";
                        textViewA0m2.setText(strA14);
                        text = textViewA0m2.getText();
                        if (text == null || text.length() == 0) {
                            finish();
                        }
                        ECG.A1B(textViewA0m2, AbstractC165627oS.A0o(this.A03));
                        viewA2e = A2e(R.id._name_removed__res_0x7f0b01b2);
                        if (A1B(this) || (!((C40691qE) c0m4.get()).A03()) || A1A()) {
                            viewA2e.setVisibility(8);
                        } else if (A1C(this)) {
                            viewA2e.setVisibility(0);
                            AbstractC22355AkG.A16(AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01b3), AbstractC165627oS.A0o(this.A03));
                            ECG.A1B(AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01b1), AbstractC165627oS.A0o(this.A03));
                            SwitchCompat switchCompat = (SwitchCompat) A2e(R.id._name_removed__res_0x7f0b0199);
                            switchCompat.setChecked(!C273418w.A0B(this.A00).Ac7(((C28991He) AbstractC272018e.A05(69206)).A01("semi_free_messenger_placeholder"), true));
                            int[][] iArr = {AbstractC36435HSq.A1a(android.R.attr.state_checked), new int[0]};
                            switchCompat.A0E.setTintList(new ColorStateList(iArr, new int[]{getColor(C01872._name_removed__res_0x7f1803b6), AbstractC165627oS.A0o(this.A03).CsG(new C2O6(-3419431, -12166551))}));
                            switchCompat.A0D.setTintList(new ColorStateList(iArr, new int[]{AbstractC165627oS.A0o(this.A03).B7L(), AbstractC165627oS.A0o(this.A03).BCL()}));
                            switchCompat.setOnCheckedChangeListener(new K1O(this, 6));
                        }
                        View viewA2e3 = A2e(R.id._name_removed__res_0x7f0b145c);
                        View viewA2e4 = A2e(R.id._name_removed__res_0x7f0b01b2);
                        View viewA2e5 = A2e(R.id._name_removed__res_0x7f0b18e3);
                        layoutParams = viewA2e3.getLayoutParams();
                        if ((layoutParams instanceof RelativeLayout.LayoutParams) && layoutParams != null) {
                            if (A1A()) {
                                viewA2e3.setVisibility(8);
                            } else if (A1C(this)) {
                                ViewGroup.LayoutParams layoutParams3 = viewA2e3.getLayoutParams();
                                if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                                    id = viewA2e4.getId();
                                    layoutParams2.addRule(3, id);
                                }
                            } else if (A1B(this)) {
                                ViewGroup.LayoutParams layoutParams4 = viewA2e3.getLayoutParams();
                                if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                                    id = viewA2e5.getId();
                                    layoutParams2.addRule(3, id);
                                }
                            }
                        }
                        View viewA2e6 = A2e(R.id._name_removed__res_0x7f0b17a1);
                        TextView textViewA0m3 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b17a2);
                        AbstractC22355AkG.A16(textViewA0m3, AbstractC165627oS.A0o(this.A03));
                        if (A1A()) {
                            viewA2e6.setVisibility(8);
                        } else {
                            if (((C40691qE) c0m4.get()).A03()) {
                                AbstractC36438HSt.A13(this, textViewA0m3, strA002, 2132032967);
                                k07 = new ViewOnClickListenerC42235Jzs(strA002, this, 3);
                            } else {
                                if (!A1A()) {
                                    AbstractC36438HSt.A13(this, textViewA0m3, strA002, 2132032968);
                                    k07 = new K07(this, 75);
                                }
                                viewA2e6.setVisibility(8);
                            }
                            viewA2e6.setOnClickListener(k07);
                        }
                        viewA2e2 = A2e(R.id._name_removed__res_0x7f0b067a);
                        if ((!((C40691qE) c0m4.get()).A03()) || A1A()) {
                            viewA2e2.setVisibility(8);
                        } else {
                            TextView textViewA0m4 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b067c);
                            TextView textViewA0m5 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b067b);
                            AbstractC36438HSt.A13(this, textViewA0m4, strA002, 2132032928);
                            AbstractC22355AkG.A16(textViewA0m4, AbstractC165627oS.A0o(this.A03));
                            AbstractC36438HSt.A13(this, textViewA0m5, strA002, 2132032929);
                            ECG.A1B(textViewA0m5, AbstractC165627oS.A0o(this.A03));
                            viewA2e2.setOnClickListener(new ViewOnClickListenerC42235Jzs(strA002, this, 2));
                        }
                        if (A1C(this)) {
                            i3 = 243;
                        } else {
                            if (!A1B(this)) {
                                strA00 = "";
                                AtomicInteger atomicInteger = this.A06;
                                atomicInteger.set(new Random().nextInt());
                                C0M4 c0m42 = this.A04.A00;
                                C18N.A0W(c0m42).markerStart(238956477, atomicInteger.get());
                                AbstractC41985JtG.A03(C18N.A0W(c0m42), strA002, strA00, 238956477, atomicInteger.get());
                            }
                            i3 = 91;
                        }
                        strA00 = C18M.A00(i3);
                        AtomicInteger atomicInteger2 = this.A06;
                        atomicInteger2.set(new Random().nextInt());
                        C0M4 c0m422 = this.A04.A00;
                        C18N.A0W(c0m422).markerStart(238956477, atomicInteger2.get());
                        AbstractC41985JtG.A03(C18N.A0W(c0m422), strA002, strA00, 238956477, atomicInteger2.get());
                    }
                    i = 2132035702;
                }
                strA14 = AbstractC165627oS.A14(this, strA002, i);
                textViewA0m2.setText(strA14);
                text = textViewA0m2.getText();
                if (text == null) {
                    finish();
                }
                ECG.A1B(textViewA0m2, AbstractC165627oS.A0o(this.A03));
                viewA2e = A2e(R.id._name_removed__res_0x7f0b01b2);
                if (A1B(this)) {
                    viewA2e.setVisibility(8);
                }
                View viewA2e32 = A2e(R.id._name_removed__res_0x7f0b145c);
                View viewA2e42 = A2e(R.id._name_removed__res_0x7f0b01b2);
                View viewA2e52 = A2e(R.id._name_removed__res_0x7f0b18e3);
                layoutParams = viewA2e32.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    if (A1A()) {
                    }
                }
                View viewA2e62 = A2e(R.id._name_removed__res_0x7f0b17a1);
                TextView textViewA0m32 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b17a2);
                AbstractC22355AkG.A16(textViewA0m32, AbstractC165627oS.A0o(this.A03));
                if (A1A()) {
                }
                viewA2e2 = A2e(R.id._name_removed__res_0x7f0b067a);
                if (!((C40691qE) c0m4.get()).A03()) {
                    viewA2e2.setVisibility(8);
                }
                if (A1C(this)) {
                }
                strA00 = C18M.A00(i3);
                AtomicInteger atomicInteger22 = this.A06;
                atomicInteger22.set(new Random().nextInt());
                C0M4 c0m4222 = this.A04.A00;
                C18N.A0W(c0m4222).markerStart(238956477, atomicInteger22.get());
                AbstractC41985JtG.A03(C18N.A0W(c0m4222), strA002, strA00, 238956477, atomicInteger22.get());
            }
            objArr = new Object[3];
            objArr[0] = C18O.A0f(this, strA002, 2132018890);
            i2 = 2132032805;
        }
        objArr[1] = getString(i2);
        objArr[2] = getString(2132018892);
        strA14 = StringLocaleUtil.A00("%s\n%s\n%s", objArr);
        textViewA0m2.setText(strA14);
        text = textViewA0m2.getText();
        if (text == null) {
        }
        ECG.A1B(textViewA0m2, AbstractC165627oS.A0o(this.A03));
        viewA2e = A2e(R.id._name_removed__res_0x7f0b01b2);
        if (A1B(this)) {
        }
        View viewA2e322 = A2e(R.id._name_removed__res_0x7f0b145c);
        View viewA2e422 = A2e(R.id._name_removed__res_0x7f0b01b2);
        View viewA2e522 = A2e(R.id._name_removed__res_0x7f0b18e3);
        layoutParams = viewA2e322.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
        }
        View viewA2e622 = A2e(R.id._name_removed__res_0x7f0b17a1);
        TextView textViewA0m322 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b17a2);
        AbstractC22355AkG.A16(textViewA0m322, AbstractC165627oS.A0o(this.A03));
        if (A1A()) {
        }
        viewA2e2 = A2e(R.id._name_removed__res_0x7f0b067a);
        if (!((C40691qE) c0m4.get()).A03()) {
        }
        if (A1C(this)) {
        }
        strA00 = C18M.A00(i3);
        AtomicInteger atomicInteger222 = this.A06;
        atomicInteger222.set(new Random().nextInt());
        C0M4 c0m42222 = this.A04.A00;
        C18N.A0W(c0m42222).markerStart(238956477, atomicInteger222.get());
        AbstractC41985JtG.A03(C18N.A0W(c0m42222), strA002, strA00, 238956477, atomicInteger222.get());
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        Window window = getWindow();
        if (window != null) {
            AbstractC43401vU.A03(window, AbstractC165627oS.A0o(this.A03).BHB());
            C43411vV.A02(window, AbstractC165627oS.A0o(this.A03).BHB());
        }
    }
}
