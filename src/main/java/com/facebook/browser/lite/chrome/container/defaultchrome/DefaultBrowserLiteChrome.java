package com.facebook.browser.lite.chrome.container.defaultchrome;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.HashMap;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC45006LJm;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C45005LJk;
import p000X.C48328MzN;
import p000X.ECE;
import p000X.ECF;
import p000X.InterfaceC50550OYb;
import p000X.InterfaceC50561OYr;
import p000X.LVK;
import p000X.NOT;
import p000X.ViewOnClickListenerC48798NbB;
import p000X.ViewOnClickListenerC48816NbT;
import p000X.ViewOnClickListenerC48818NbV;

@Deprecated
/* loaded from: classes9.dex */
public class DefaultBrowserLiteChrome extends AbstractC45006LJm {
    public Context A00;
    public Intent A01;
    public Drawable A02;
    public Bundle A03;
    public View.OnClickListener A04;
    public View A05;
    public ImageView A06;
    public ImageView A07;
    public LinearLayout A08;
    public TextView A09;
    public TextView A0A;
    public TextView A0B;
    public NOT A0C;
    public C45005LJk A0D;
    public InterfaceC50561OYr A0E;
    public InterfaceC50550OYb A0F;
    public C48328MzN A0G;
    public LVK A0H;
    public String A0I;
    public boolean A0J;
    public final HashMap A0K;

    public DefaultBrowserLiteChrome(Context context) {
        this(context, null);
    }

    public DefaultBrowserLiteChrome(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i;
        super(context, attributeSet);
        this.A0K = AnonymousClass001.A0w();
        this.A00 = context;
        Intent intent = ((Activity) context).getIntent();
        this.A01 = intent;
        this.A03 = intent.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
        C48328MzN c48328MzN = C48328MzN.A02;
        if (c48328MzN == null) {
            c48328MzN = new C48328MzN();
            C48328MzN.A02 = c48328MzN;
        }
        this.A0G = c48328MzN;
        this.A0J = this.A01.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FBLITE_IAB_IN_FB4A_MODE", false);
        this.A0I = this.A01.getStringExtra("BrowserLiteIntent.EXTRA_STATIC_TITLE_TEXT");
        Context context2 = getContext();
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e00ce, this);
        this.A0B = ECF.A0D(this, R.id._name_removed__res_0x7f0b16ab);
        this.A0A = ECF.A0D(this, R.id._name_removed__res_0x7f0b16a8);
        this.A04 = ViewOnClickListenerC48818NbV.A00(this, 27);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b0480);
        this.A06 = imageViewA0k;
        imageViewA0k.setClickable(true);
        ImageView imageView = this.A06;
        Drawable drawable = getResources().getDrawable(C01903.clickable_item_bg);
        C24750yX.A0G(imageView, 0);
        imageView.setBackground(drawable);
        this.A06.setOnClickListener(this.A04);
        ImageView imageView2 = this.A06;
        Context context3 = this.A00;
        C24750yX.A0G(context3, 0);
        imageView2.setContentDescription(C18N.A0t(context3, R.string._name_removed__res_0x7f140056));
        this.A09 = ECF.A0D(this, R.id._name_removed__res_0x7f0b02f4);
        this.A07 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b030a);
        this.A05 = findViewById(R.id._name_removed__res_0x7f0b0c5b);
        Drawable drawable2 = context3.getResources().getDrawable(C01892.browser_ssl_lock);
        this.A02 = drawable2;
        if (this.A0J) {
            drawable2.setColorFilter(context3.getResources().getColor(C01872._name_removed__res_0x7f1801dd, null), PorterDuff.Mode.SRC_ATOP);
        } else {
            drawable2.setAlpha(StringTreeSet.OFFSET_BASE_ENCODING);
        }
        this.A08 = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b0c5c);
        if (this.A0J && this.A0I != null) {
            this.A0B.setVisibility(0);
            this.A0B.setText(this.A0I);
        }
        Bundle bundleExtra = this.A01.getBundleExtra("BrowserLiteIntent.EXTRA_ACTION_BUTTON");
        if (bundleExtra != null) {
            String string = bundleExtra.getString("KEY_LABEL");
            String string2 = bundleExtra.getString("action");
            if (!TextUtils.isEmpty(string) && string2 != null) {
                this.A09.setText(string);
                this.A09.setVisibility(0);
                this.A09.setOnClickListener(new ViewOnClickListenerC48798NbB(string2, this, 0));
            }
        }
        ArrayList parcelableArrayListExtra = this.A01.getParcelableArrayListExtra("BrowserLiteIntent.EXTRA_MENU_ITEMS");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            ImageView imageView3 = this.A07;
            C24750yX.A0G(context2, 0);
            imageView3.setContentDescription(C18N.A0t(context2, R.string._name_removed__res_0x7f1400ba));
            int intExtra = this.A01.getIntExtra("extra_menu_button_icon", C01903.iab_ic_dots_3_vertical_24);
            ImageView imageView4 = this.A07;
            Context context4 = this.A00;
            C24750yX.A0G(context4, 0);
            imageView4.setImageDrawable(context4.getResources().getDrawable(intExtra, null));
            ViewOnClickListenerC48816NbT.A00(this.A07, this, parcelableArrayListExtra, 9);
            this.A07.setVisibility(AbstractC165627oS.A01(this.A01.getBooleanExtra(ECE.A00(276), true) ? 1 : 0));
        }
        if (this.A07.getVisibility() == 8 && this.A09.getVisibility() != 8) {
            TextView textView = this.A09;
            textView.setPadding(textView.getPaddingLeft(), this.A09.getPaddingTop(), AbstractC36436HSr.A0A(this.A00.getResources()), this.A09.getPaddingBottom());
        }
        this.A06.setVisibility(AbstractC165627oS.A01(this.A01.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOW_CLOSE_BUTTON", true) ? 1 : 0));
        String stringExtra = this.A01.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_THEME");
        if (ECE.A00(390).equals(stringExtra)) {
            double doubleExtra = this.A01.getDoubleExtra(ECE.A00(100), 1.0d);
            ImageView imageView5 = this.A06;
            Context context5 = this.A00;
            int i2 = doubleExtra == 1.0d ? C01892.fb_ic_arrow_left_filled_24 : C01892.fb_ic_cross_outline_24;
            C24750yX.A0G(context5, 0);
            imageView5.setImageDrawable(context5.getResources().getDrawable(i2, null));
        } else {
            ImageView imageView6 = this.A06;
            Context context6 = this.A00;
            C24750yX.A0G(context6, 0);
            imageView6.setImageDrawable(context6.getResources().getDrawable(C01892.fb_ic_cross_outline_24, null));
            if ("THEME_MESSENGER_FB4A".equals(stringExtra)) {
                i = C01872._name_removed__res_0x7f1801ae;
            } else if ("THEME_WORK_CHAT".equals(stringExtra)) {
                i = C01872._name_removed__res_0x7f180164;
            } else if ("THEME_INSTAGRAM".equals(stringExtra)) {
                this.A0A.getLayoutParams().height = -1;
                this.A0A.setTextSize(0, this.A0B.getTextSize());
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A05);
                marginLayoutParamsA0i.setMargins(context6.getResources().getDimensionPixelOffset(0), marginLayoutParamsA0i.topMargin, 0, marginLayoutParamsA0i.bottomMargin);
            }
            Context context7 = this.A00;
            C24750yX.A0G(context7, 0);
            AbstractC165617oR.A11(this, context7.getResources().getColor(i, null));
            this.A0B.setTextColor(context7.getResources().getColor(C01872._name_removed__res_0x7f180003, null));
            this.A06.setColorFilter(context7.getResources().getColor(C01872._name_removed__res_0x7f180003, null));
        }
        this.A0C = NOT.A00();
    }
}
