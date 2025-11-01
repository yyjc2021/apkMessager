package com.facebook.browser.lite.chrome.container;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import java.util.HashSet;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47077Mbv;
import p000X.AbstractC48728NNx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass154;
import p000X.C0C4;
import p000X.C0ID;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.DBF;
import p000X.ECG;
import p000X.InterfaceC50550OYb;
import p000X.InterfaceC50561OYr;
import p000X.LLK;
import p000X.LVK;

/* loaded from: classes9.dex */
public class ChromeUrlBar extends RelativeLayout {
    public Context A00;
    public ImageView A01;
    public ImageView A02;
    public LinearLayout A03;
    public LinearLayout A04;
    public LinearLayout A05;
    public PopupWindow A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public TextView A0B;
    public InterfaceC50561OYr A0C;
    public InterfaceC50550OYb A0D;
    public String A0E;
    public AnimatorSet A0F;
    public HashSet A0G;

    public ChromeUrlBar(Context context) {
        this(context, null);
    }

    private LinearLayout A00() {
        int iIntValue = A01(this).intValue();
        return iIntValue != 0 ? (iIntValue == 6 || iIntValue == 2 || iIntValue == 4) ? this.A05 : this.A03 : this.A04;
    }

    public static Integer A01(ChromeUrlBar chromeUrlBar) {
        InterfaceC50550OYb interfaceC50550OYb = chromeUrlBar.A0D;
        return (interfaceC50550OYb == null || interfaceC50550OYb.BKL() == null) ? C0RG.A00 : chromeUrlBar.A0D.BKL().A0N;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(LinearLayout linearLayout, LinearLayout linearLayout2, Integer num, Integer num2) {
        float f;
        if (num != num2) {
            if (num == C0RG.A00) {
                f = num2 != C0RG.A01 ? 0.0f : 300.0f;
            }
            if (f == 0.0f) {
                linearLayout.setVisibility(8);
                linearLayout2.setVisibility(0);
                linearLayout2.setAlpha(1.0f);
                return;
            }
            AnimatorSet animatorSet = this.A0F;
            ObjectAnimator duration = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f).setDuration(300L);
            duration.addListener(new DBF(linearLayout, this, 0));
            linearLayout2.setAlpha(0.0f);
            linearLayout2.setVisibility(0);
            animatorSet.playSequentially(duration, ObjectAnimator.ofFloat(linearLayout2, "alpha", 1.0f).setDuration(300L));
            C0ID.A00(animatorSet);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(String str, Integer num) {
        int i;
        int i2;
        int i3;
        int i4;
        LinearLayout linearLayoutA00;
        LinearLayout linearLayout;
        Uri uriA02;
        String host;
        int i5;
        int i6;
        int i7;
        int i8;
        InterfaceC50550OYb interfaceC50550OYb;
        if (str != null) {
            if ((num == C0RG.A01 || num == C0RG.A0N) && this.A0G.contains(str)) {
                num = C0RG.A0j;
            }
            Context context = this.A00;
            AbstractC44812L6r.A1F(context);
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 0:
                    this.A08.setText(str);
                    TextView textView = this.A08;
                    Pattern pattern = AbstractC48728NNx.A01;
                    textView.setTextAppearance(C01942._name_removed__res_0x7f1f0456);
                    if (AbstractC47077Mbv.A00(context)) {
                        TextView textView2 = this.A08;
                        C24750yX.A0G(context, 0);
                        AbstractC44815L6u.A0s(context, textView2);
                    }
                    A02(A00(), this.A04, A01(this), C0RG.A00);
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null && interfaceC50550OYb.BKL() != null) {
                        this.A0D.BKL().A0N = num;
                        break;
                    }
                    break;
                case 1:
                    Integer numA01 = A01(this);
                    if (str.equals(this.A0E) && numA01 != C0RG.A00 && numA01 != C0RG.A0C) {
                    }
                    uriA02 = C0C4.A02(new AnonymousClass154(), str);
                    if (uriA02 != null && (host = uriA02.getHost()) != null) {
                        if (host.startsWith("www.")) {
                            String strSubstring = host.substring(4);
                            host = AbstractC10760Rg.A0Z(strSubstring.substring(0, 1).toUpperCase(), strSubstring.substring(1));
                        }
                        this.A07.setText(host);
                        if (iIntValue != 5) {
                            i5 = C01892.fb_ic_caution_triangle_filled_12;
                            i6 = C01942._name_removed__res_0x7f1f0441;
                            i7 = C01872._name_removed__res_0x7f18020b;
                            i8 = R.string._name_removed__res_0x7f14018b;
                        } else if (iIntValue != 3) {
                            if (iIntValue == 1) {
                                i5 = C01892.fb_ic_privacy_filled_12;
                                i6 = C01942._name_removed__res_0x7f1f0442;
                                i7 = C01872._name_removed__res_0x7f18022e;
                                i8 = R.string._name_removed__res_0x7f14018c;
                            }
                            linearLayoutA00 = A00();
                            linearLayout = this.A03;
                            A02(linearLayoutA00, linearLayout, A01(this), num);
                        } else {
                            i5 = C01892.fb_ic_info_circle_filled_12;
                            i6 = C01942._name_removed__res_0x7f1f0443;
                            i7 = C01872._name_removed__res_0x7f180230;
                            i8 = R.string._name_removed__res_0x7f14018a;
                        }
                        TextView textView3 = this.A07;
                        Pattern pattern2 = AbstractC48728NNx.A01;
                        textView3.setTextAppearance(i6);
                        this.A01.setImageResource(i5);
                        AbstractC44811L6q.A0s(context, this.A01, i7);
                        this.A01.setContentDescription(ECG.A0v(context, i8));
                        linearLayoutA00 = A00();
                        linearLayout = this.A03;
                        A02(linearLayoutA00, linearLayout, A01(this), num);
                    }
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null) {
                        break;
                    }
                    break;
                case 2:
                case 4:
                case 6:
                    Uri uriA0D = AbstractC44812L6r.A0D(str);
                    if (uriA0D != null) {
                        this.A09.setText(uriA0D.getScheme());
                        String host2 = ((LLK) this.A0D).A0k;
                        if (TextUtils.isEmpty(host2)) {
                            host2 = uriA0D.getHost();
                            if (TextUtils.isEmpty(host2)) {
                                host2 = "Untitled";
                            }
                        }
                        this.A0A.setText(host2);
                        this.A0B.setText(AbstractC10760Rg.A0k("://", uriA0D.getHost(), uriA0D.getPath()));
                        TextView textView4 = this.A09;
                        textView4.setPaintFlags(textView4.getPaintFlags() & (-17));
                        if (iIntValue == 6) {
                            i = C01892.fb_ic_caution_triangle_filled_12;
                            i2 = C01872._name_removed__res_0x7f18020b;
                            i3 = C01942._name_removed__res_0x7f1f044e;
                            i4 = C01942._name_removed__res_0x7f1f041b;
                            TextView textView5 = this.A09;
                            textView5.setPaintFlags(textView5.getPaintFlags() | 16);
                        } else if (iIntValue != 2) {
                            if (iIntValue == 4) {
                                i = C01892.fb_ic_info_circle_filled_12;
                                i2 = C01872._name_removed__res_0x7f180230;
                                i3 = C01942._name_removed__res_0x7f1f0450;
                                i4 = C01942._name_removed__res_0x7f1f041e;
                            }
                            if (AbstractC47077Mbv.A00(context)) {
                                TextView textView6 = this.A0B;
                                C24750yX.A0G(context, 0);
                                AbstractC44815L6u.A0s(context, textView6);
                            }
                            linearLayoutA00 = A00();
                            linearLayout = this.A05;
                            A02(linearLayoutA00, linearLayout, A01(this), num);
                        } else {
                            i = C01892.fb_ic_privacy_filled_12;
                            i2 = C01872._name_removed__res_0x7f18022e;
                            i3 = C01942._name_removed__res_0x7f1f044f;
                            i4 = C01942._name_removed__res_0x7f1f041d;
                        }
                        TextView textView7 = this.A0A;
                        Pattern pattern3 = AbstractC48728NNx.A01;
                        textView7.setTextAppearance(i3);
                        this.A09.setTextAppearance(i4);
                        this.A0B.setTextAppearance(C01942._name_removed__res_0x7f1f041e);
                        this.A02.setImageResource(i);
                        AbstractC44811L6q.A0s(context, this.A02, i2);
                        if (AbstractC47077Mbv.A00(context)) {
                        }
                        linearLayoutA00 = A00();
                        linearLayout = this.A05;
                        A02(linearLayoutA00, linearLayout, A01(this), num);
                    }
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null) {
                    }
                    break;
                case 3:
                    uriA02 = C0C4.A02(new AnonymousClass154(), str);
                    if (uriA02 != null) {
                        if (host.startsWith("www.")) {
                        }
                        this.A07.setText(host);
                        if (iIntValue != 5) {
                        }
                        TextView textView32 = this.A07;
                        Pattern pattern22 = AbstractC48728NNx.A01;
                        textView32.setTextAppearance(i6);
                        this.A01.setImageResource(i5);
                        AbstractC44811L6q.A0s(context, this.A01, i7);
                        this.A01.setContentDescription(ECG.A0v(context, i8));
                        linearLayoutA00 = A00();
                        linearLayout = this.A03;
                        A02(linearLayoutA00, linearLayout, A01(this), num);
                        break;
                    }
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null) {
                    }
                    break;
                case 5:
                    this.A0G.add(str);
                    uriA02 = C0C4.A02(new AnonymousClass154(), str);
                    if (uriA02 != null) {
                    }
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null) {
                    }
                    break;
                default:
                    this.A0E = str;
                    interfaceC50550OYb = this.A0D;
                    if (interfaceC50550OYb == null) {
                    }
                    break;
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PopupWindow popupWindow = this.A06;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.A06.dismiss();
    }

    public ChromeUrlBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = context;
        this.A0F = new AnimatorSet();
        this.A0G = AnonymousClass001.A0x();
        Integer num = C0RG.A00;
        InterfaceC50550OYb interfaceC50550OYb = this.A0D;
        if (interfaceC50550OYb != null && interfaceC50550OYb.BKL() != null) {
            LVK lvkBKL = this.A0D.BKL();
            C24750yX.A0G(num, 0);
            lvkBKL.A0N = num;
        }
    }
}
