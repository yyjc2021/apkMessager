package com.facebook.common.banner;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.C0RG;
import p000X.C1BN;
import p000X.C2KC;
import p000X.C43961wV;
import p000X.C79693n5;
import p000X.C79703n6;
import p000X.InterfaceC93264Ym;
import p000X.ViewOnClickListenerC92674Vk;

/* loaded from: classes3.dex */
public class BasicBannerNotificationView extends CustomLinearLayout {
    public InterfaceC93264Ym A00;
    public C43961wV A01;
    public C43961wV A02;
    public final LinearLayout A03;
    public final TextView A04;
    public final ProgressBar A05;

    public BasicBannerNotificationView(Context context) {
        this(context, null);
    }

    private void A00(C79693n5 c79693n5, BetterTextView betterTextView, int i) {
        betterTextView.setText((CharSequence) c79693n5.A06.get(i));
        betterTextView.setTag(c79693n5.A05.get(i));
        int i2 = c79693n5.A01;
        if (i2 != 0) {
            betterTextView.setTextColor(i2);
        }
        C2KC.A01(betterTextView, C0RG.A01);
        betterTextView.setOnClickListener(new ViewOnClickListenerC92674Vk(this, betterTextView, 0));
    }

    public void A0F(C79693n5 c79693n5) {
        LinearLayout linearLayout;
        int i;
        TextView textView = this.A04;
        textView.setText(c79693n5.A07);
        Drawable drawable = c79693n5.A04;
        if (drawable != null) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(2132344832);
            drawable.setBounds(new Rect(0, 0, dimensionPixelSize, dimensionPixelSize));
            textView.setCompoundDrawablesRelative(drawable, null, null, null);
            textView.setCompoundDrawablePadding(dimensionPixelSize2);
        }
        float f = c79693n5.A00;
        if (f > 0.0f) {
            textView.setTextSize(0, f);
        } else {
            textView.setTextSize(2, 14.0f);
        }
        int i2 = c79693n5.A02;
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        setBackgroundDrawable(c79693n5.A03);
        ImmutableList immutableList = c79693n5.A06;
        if (immutableList == null || immutableList.isEmpty()) {
            this.A02.A03();
            this.A01.A03();
            linearLayout = this.A03;
            if (linearLayout != null) {
                i = 17;
                linearLayout.setGravity(i);
            }
        } else {
            Context context = getContext();
            C1BN.A0G(AbstractC272018e.A07(context, 65552));
            if (immutableList.size() == 1) {
                Preconditions.checkState(immutableList.size() == 1);
                C43961wV c43961wV = this.A02;
                c43961wV.A04();
                A00(c79693n5, (BetterTextView) c43961wV.A01(), 0);
                textView.setGravity(19);
            } else {
                Preconditions.checkState(immutableList.size() <= 3, "No current support for more than 3 buttons in banner view.");
                Preconditions.checkState(immutableList.size() > 1);
                C43961wV c43961wV2 = this.A01;
                c43961wV2.A04();
                ViewGroup viewGroup = (ViewGroup) c43961wV2.A01();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                for (int i3 = 0; i3 < immutableList.size(); i3++) {
                    BetterTextView betterTextView = (BetterTextView) layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0536, viewGroup, false);
                    A00(c79693n5, betterTextView, i3);
                    viewGroup.addView(betterTextView);
                }
                linearLayout = this.A03;
                if (linearLayout != null) {
                    Resources resources2 = getResources();
                    int dimensionPixelSize3 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
                    int dimensionPixelSize4 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                    linearLayout.setPadding(dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3);
                    i = 19;
                    linearLayout.setGravity(i);
                }
            }
        }
        ProgressBar progressBar = this.A05;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof C79703n6) {
            ((C79703n6) layoutParams).A02 = c79693n5.A08 == C0RG.A01;
        }
        requestLayout();
    }

    public BasicBannerNotificationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0E(C01932._name_removed__res_0x7f1e0530);
        this.A04 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f8f);
        this.A05 = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b123a);
        this.A03 = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b0f8d);
        this.A02 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0207));
        this.A01 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0202));
    }

    public BasicBannerNotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
