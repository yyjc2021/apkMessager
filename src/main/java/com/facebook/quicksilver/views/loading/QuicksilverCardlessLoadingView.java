package com.facebook.quicksilver.views.loading;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbCheckBox;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36439HSu;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C27804D5e;
import p000X.C46713MMt;
import p000X.C48846Nby;
import p000X.DFF;
import p000X.ECG;
import p000X.InterfaceC50477OUo;
import p000X.InterfaceC50540OXo;

/* loaded from: classes9.dex */
public class QuicksilverCardlessLoadingView extends LinearLayout implements InterfaceC50477OUo, CallerContextable {
    public View A00;
    public View A01;
    public View A02;
    public LinearLayout A03;
    public TextView A04;
    public TextView A05;
    public TextView A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC50540OXo A09;
    public C46713MMt A0A;
    public C27804D5e A0B;
    public FbCheckBox A0C;
    public final C0M4 A0D;

    public QuicksilverCardlessLoadingView(Context context) {
        this(context, null, 0);
    }

    @Override // p000X.InterfaceC50477OUo
    public void setProgress(int i) {
        this.A0B.A02(i);
    }

    public QuicksilverCardlessLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0D = AbstractC36439HSu.A0Q();
        Context context2 = getContext();
        this.A07 = AbstractC22352AkD.A0J(context2, 114841);
        this.A08 = C271818c.A00(65750);
        View.inflate(context2, C01932._name_removed__res_0x7f1e025b, this);
        this.A0B = new C27804D5e(this);
        this.A06 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cc0);
        this.A04 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cb6);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cb7);
        FbCheckBox fbCheckBox = (FbCheckBox) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cbb);
        this.A0C = fbCheckBox;
        fbCheckBox.setOnCheckedChangeListener(new C48846Nby(this, 3));
        TextView textView = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cbe);
        this.A05 = textView;
        textView.setOnClickListener(new DFF((C0Js) ECG.A0t(this.A08), this));
        this.A03 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0406);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cbf);
        this.A02 = viewA02;
        this.A00 = viewA02;
    }

    public QuicksilverCardlessLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
