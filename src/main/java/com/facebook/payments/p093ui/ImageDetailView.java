package com.facebook.payments.p093ui;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1286864n;
import p000X.AbstractC165627oS;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C48719NNc;
import p000X.C53F;
import p000X.C53G;
import p000X.C53V;
import p000X.ECG;
import p000X.HTF;
import p000X.HTL;
import p000X.InterfaceC84623wX;

/* loaded from: classes9.dex */
public class ImageDetailView extends PaymentsComponentViewGroup implements CallerContextable {
    public ImageView A00;
    public C0M4 A01;
    public BetterTextView A02;
    public BetterTextView A03;
    public BetterTextView A04;
    public BetterTextView A05;

    public ImageDetailView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A01 = AbstractC44814L6t.A0H();
        setContentView(C01932._name_removed__res_0x7f1e0294);
        this.A00 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a1d);
        this.A03 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A05 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15d0);
        this.A04 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15cd);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b01ba);
        C48719NNc.A01(getContext(), this, (HTL) ECG.A0t(this.A01));
    }

    public void A01(Uri uri) {
        ImageView imageView;
        int i;
        if (uri == null) {
            imageView = this.A00;
            i = 8;
        } else {
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            c53gA0Q.A09(InterfaceC84623wX.A01, C01872._name_removed__res_0x7f180138);
            ((HTF) c53gA0Q).A05 = C53V.A05;
            AbstractC1286864n.A01(uri, this.A00, new C53F(c53gA0Q), CallerContext.A06(ImageDetailView.class));
            imageView = this.A00;
            i = 0;
        }
        imageView.setVisibility(i);
    }

    public void A02(CharSequence charSequence) {
        BetterTextView betterTextView;
        int i;
        if (charSequence == null || charSequence.toString().isEmpty()) {
            betterTextView = this.A05;
            i = 8;
        } else {
            this.A05.setText(charSequence);
            this.A05.setTextColor(AbstractC44815L6u.A0P(this, this.A01).A09());
            betterTextView = this.A05;
            i = 0;
        }
        betterTextView.setVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(CharSequence charSequence) {
        int i;
        this.A03.setText(charSequence);
        C48719NNc.A02(this.A03, AbstractC44815L6u.A0P(this, this.A01));
        BetterTextView betterTextView = this.A03;
        if (charSequence != null) {
            i = charSequence.toString().isEmpty() ? 8 : 0;
        }
        betterTextView.setVisibility(i);
    }

    public ImageDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public ImageDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
